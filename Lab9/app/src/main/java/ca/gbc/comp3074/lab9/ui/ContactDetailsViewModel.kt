package ca.gbc.comp3074.lab9.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.gbc.comp3074.lab9.model.User
import ca.gbc.comp3074.lab9.network.RetrofitInstance
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UserDetailsUiState {
    data object Loading : UserDetailsUiState
    data class Success(val user: User) : UserDetailsUiState
    data class Error(val message: String) : UserDetailsUiState
}

class ContactDetailsViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val userId: Int? =
        savedStateHandle.get<String>("userId")?.toIntOrNull()

    private val _uiState =
        MutableStateFlow<UserDetailsUiState>(UserDetailsUiState.Loading)
    val uiState: StateFlow<UserDetailsUiState> = _uiState.asStateFlow()

    init {
        loadUser()
    }

    fun loadUser() {
        val id = userId
        if (id == null) {
            _uiState.value = UserDetailsUiState.Error("Invalid user ID.")
            return
        }
        _uiState.value = UserDetailsUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                UserDetailsUiState.Success(RetrofitInstance.api.getUser(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                UserDetailsUiState.Error(e.message ?: "Unable to load contact.")
            }
        }
    }
}
