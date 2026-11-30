package ca.gbc.comp3074.lab9.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.gbc.comp3074.lab9.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(
    onBack: () -> Unit,
    viewModel: ContactDetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contact Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector =
                                Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        when (val state = uiState) {
            UserDetailsUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UserDetailsUiState.Error -> {
                ErrorWithRetry(
                    message = state.message,
                    onRetry = viewModel::loadUser,
                    modifier = Modifier.padding(paddingValues)
                )
            }

            is UserDetailsUiState.Success -> {
                ContactDetails(
                    user = state.user,
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}

@Composable
fun ContactDetails(
    user: User,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val address = user.address
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement =
            Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = user.name,
            style = MaterialTheme.typography.headlineMedium
        )
        DetailRow("ID", user.id.toString())
        DetailRow("Username", user.username)

        ActionRow(
            icon = Icons.Filled.Phone,
            label = "Phone",
            value = user.phone,
            onClick = { dialPhoneNumber(context, user.phone) }
        )
        ActionRow(
            icon = Icons.Filled.Email,
            label = "Email",
            value = user.email,
            onClick = { sendEmail(context, user.email) }
        )
        ActionRow(
            icon = Icons.Filled.Home,
            label = "Website",
            value = user.website,
            onClick = { openWebsite(context, user.website) }
        )

        HorizontalDivider()
        Text(
            "Address",
            style = MaterialTheme.typography.titleMedium
        )
        ActionRow(
            icon = Icons.Filled.LocationOn,
            label = "Open in maps",
            value = "${address.street}, ${address.suite}\n${address.city} ${address.zipcode}",
            onClick = {
                openMap(context, address.geo.lat, address.geo.lng, user.name)
            }
        )
        DetailRow("Street", address.street)
        DetailRow("Suite", address.suite)
        DetailRow("City", address.city)
        DetailRow("Zip code", address.zipcode)
        DetailRow("Latitude", address.geo.lat)
        DetailRow("Longitude", address.geo.lng)

        HorizontalDivider()
        Text(
            "Company",
            style = MaterialTheme.typography.titleMedium
        )
        DetailRow("Name", user.company.name)
        DetailRow(
            "Catch phrase",
            user.company.catchPhrase
        )
        DetailRow("Business", user.company.bs)
    }
}

@Composable
fun DetailRow(
    label: String,
    value: String
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
        Text(text = value)
    }
}

@Composable
fun ActionRow(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(end = 16.dp)
                .size(24.dp)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
