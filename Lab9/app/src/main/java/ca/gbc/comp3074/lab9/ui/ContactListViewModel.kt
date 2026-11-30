package ca.gbc.comp3074.lab9.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.gbc.comp3074.lab9.model.User
import ca.gbc.comp3074.lab9.network.RetrofitInstance
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}

class ContactListViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<UsersUiState>(UsersUiState.Loading)
    val uiState: StateFlow<UsersUiState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        _uiState.value = UsersUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                UsersUiState.Success(RetrofitInstance.api.getUsers())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                UsersUiState.Error(e.message ?: "Unable to load contacts.")
            }
        }
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }
}
