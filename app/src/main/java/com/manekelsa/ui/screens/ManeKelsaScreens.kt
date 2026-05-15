package com.manekelsa.ui.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.HomeWork
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.manekelsa.model.SkillCategory
import com.manekelsa.model.UiState
import com.manekelsa.model.Worker
import com.manekelsa.ui.common.EmptyState
import com.manekelsa.ui.common.LoadingState
import com.manekelsa.ui.common.ManeKelsaLogo
import com.manekelsa.ui.common.WorkerAvatar
import com.manekelsa.ui.common.WorkerCard
import com.manekelsa.ui.common.travelTimeKannada
import com.manekelsa.viewmodel.AdminViewModel
import com.manekelsa.viewmodel.AuthViewModel
import com.manekelsa.viewmodel.HomeViewModel
import com.manekelsa.viewmodel.ProfileViewModel
import com.manekelsa.viewmodel.WorkerDetailsViewModel
import com.manekelsa.viewmodel.WorkerFormViewModel
import kotlinx.coroutines.delay
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun SplashScreen(authViewModel: AuthViewModel, onLoggedIn: () -> Unit, onLoggedOut: () -> Unit) {
    val user by authViewModel.authUser.collectAsState()
    LaunchedEffect(user) {
        delay(900)
        if (user == null) onLoggedOut() else onLoggedIn()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.background))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            ManeKelsaLogo()
            Text("ಮನೆ-ಕೆಲಸ", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Text("ನಿಮ್ಮ ಊರಿನ ನಂಬಿಕೆಯ ಕೆಲಸಗಾರರು", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun LoginScreen(viewModel: AuthViewModel, onLoggedIn: () -> Unit) {
    val context = LocalContext.current
    val loginState by viewModel.loginState.collectAsState()
    val user by viewModel.authUser.collectAsState()
    var phone by rememberSaveable { mutableStateOf("+91") }
    var otp by rememberSaveable { mutableStateOf("") }
    var otpSent by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(user) {
        if (user != null) onLoggedIn()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("ಮನೆ-ಕೆಲಸ", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("ಫೋನ್ ಸಂಖ್ಯೆಯಿಂದ ಸುರಕ್ಷಿತ ಲಾಗಿನ್ ಮಾಡಿ")
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("ಫೋನ್ ಸಂಖ್ಯೆ") }, modifier = Modifier.fillMaxWidth())
        if (otpSent) {
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(value = otp, onValueChange = { otp = it }, label = { Text("OTP") }, modifier = Modifier.fillMaxWidth())
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                if (otpSent) viewModel.verifyOtp(otp) else {
                    viewModel.startPhoneLogin(context as Activity, phone)
                    otpSent = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (otpSent) "ಲಾಗಿನ್ ಮಾಡಿ" else "OTP ಕಳುಹಿಸಿ")
        }
        StateMessage(loginState)
        Text("ಪರೀಕ್ಷೆಗೆ Firebase Console ನಲ್ಲಿ test phone number ಸೇರಿಸಿ.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun OnboardingScreen(onFindWorkers: () -> Unit, onRegisterWorker: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("ನಮಸ್ಕಾರ!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("ನಿಮ್ಮ ಹತ್ತಿರದ ಕೆಲಸಗಾರರನ್ನು ಹುಡುಕಿ ಅಥವಾ ನಿಮ್ಮ ಸೇವೆಯನ್ನು ನೋಂದಣಿ ಮಾಡಿ.")
        Spacer(Modifier.height(24.dp))
        Button(onClick = onFindWorkers, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("ಕೆಲಸಗಾರರನ್ನು ಹುಡುಕಿ") }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onRegisterWorker, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("ನಾನು ಕೆಲಸಗಾರ") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onWorkerClick: (String) -> Unit,
    onRegisterWorker: () -> Unit,
    onProfile: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ಕೆಲಸಗಾರರು") },
                actions = { IconButton(onClick = onProfile) { Icon(Icons.Rounded.Person, contentDescription = "ಪ್ರೊಫೈಲ್") } }
            )
        },
        floatingActionButtonPosition = FabPosition.Center,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onRegisterWorker,
                icon = { Icon(Icons.Rounded.Person, contentDescription = null) },
                text = { Text("ಕೆಲಸಗಾರ ಸೇರಿಸಿ") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Rounded.HomeWork, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text("ಇಂದು ಕೆಲಸಕ್ಕೆ ಯಾರು ಲಭ್ಯ?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("2 ಗಂಟೆಯೊಳಗೆ ಬರಬಹುದಾದ ಕೆಲಸಗಾರರನ್ನು ಮೊದಲು ತೋರಿಸಲಾಗಿದೆ.")
                            }
                        }
                        OutlinedTextField(
                            value = state.query,
                            onValueChange = viewModel::updateSearch,
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            label = { Text("ಹೆಸರು, ಸೇವೆ ಅಥವಾ ಪ್ರದೇಶ ಹುಡುಕಿ") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("2 ಗಂಟೆಯೊಳಗಿನವರು ಮಾತ್ರ")
                            Switch(checked = state.nearbyOnly, onCheckedChange = viewModel::setNearbyOnly)
                        }
                    }
                }
            }
            item {
                SkillChips(state.selectedSkill, viewModel::selectSkill)
            }
            if (state.workers.isEmpty()) {
                item { EmptyState("ಈ ಫಿಲ್ಟರ್‌ಗೆ ಕೆಲಸಗಾರರು ಸಿಗಲಿಲ್ಲ. ಹೊಸ ಕೆಲಸಗಾರರನ್ನು ಸೇರಿಸಿ ಅಥವಾ ಫಿಲ್ಟರ್ ಬದಲಿಸಿ.") }
            } else {
                items(state.workers, key = { it.id }) { worker ->
                    WorkerCard(worker = worker, onClick = { onWorkerClick(worker.id) })
                }
            }
        }
    }
}

@Composable
private fun SkillChips(selected: SkillCategory?, onSelect: (SkillCategory?) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            FilterChip(
                selected = selected == null,
                onClick = { onSelect(null) },
                label = { Text("ಎಲ್ಲಾ") },
                colors = tabColors()
            )
        }
        items(SkillCategory.entries) { skill ->
            FilterChip(
                selected = selected == skill,
                onClick = { onSelect(skill) },
                label = { Text(skill.kannadaName) },
                colors = tabColors()
            )
        }
    }
}

@Composable
private fun tabColors() = FilterChipDefaults.filterChipColors(
    containerColor = MaterialTheme.colorScheme.secondaryContainer,
    labelColor = MaterialTheme.colorScheme.onSecondaryContainer,
    selectedContainerColor = MaterialTheme.colorScheme.primary,
    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
)

@Composable
fun WorkerRegistrationScreen(onDone: () -> Unit, viewModel: WorkerFormViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        viewModel.update { copy(photoUri = uri) }
    }

    LaunchedEffect(state.saveState) {
        if (state.saveState is UiState.Success) onDone()
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("ಕೆಲಸಗಾರ ನೋಂದಣಿ", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("ಹೆಸರು ಕನ್ನಡ ಅಥವಾ ಇಂಗ್ಲಿಷ್‌ನಲ್ಲಿ ಹಾಕಬಹುದು. ಫೋನ್ ಸಂಖ್ಯೆ ಬೇರೆ ಕೆಲಸಗಾರರಿಗೆ ಬೇರೆ ಹಾಕಬಹುದು.")
        PhotoPickerPreview(state.photoUri, onPick = { imagePicker.launch("image/*") })
        OutlinedTextField(value = state.fullName, onValueChange = { viewModel.update { copy(fullName = it) } }, label = { Text("ಪೂರ್ಣ ಹೆಸರು") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = state.dailyRate, onValueChange = { viewModel.update { copy(dailyRate = it.filter(Char::isDigit)) } }, label = { Text("ದಿನದ ಕೂಲಿ ₹") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = state.area, onValueChange = { viewModel.update { copy(area = it) } }, label = { Text("ಪ್ರದೇಶ / ಊರು") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = state.distanceKm, onValueChange = { viewModel.update { copy(distanceKm = it.filter(Char::isDigit)) } }, label = { Text("ಗ್ರಾಹಕರಿಂದ ಅಂದಾಜು ದೂರ ಕಿ.ಮೀ") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = state.experienceYears, onValueChange = { viewModel.update { copy(experienceYears = it.filter(Char::isDigit)) } }, label = { Text("ಅನುಭವ ವರ್ಷಗಳು") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = state.phoneNumber, onValueChange = { viewModel.update { copy(phoneNumber = it) } }, label = { Text("ಫೋನ್ ಸಂಖ್ಯೆ") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = state.descriptionKannada,
            onValueChange = { viewModel.update { copy(descriptionKannada = it) } },
            label = { Text("ಸೇವೆಯ ವಿವರ ಕನ್ನಡದಲ್ಲಿ") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.extraSkillsKannada,
            onValueChange = { viewModel.update { copy(extraSkillsKannada = it) } },
            label = { Text("ಹೆಚ್ಚುವರಿ ಕೆಲಸಗಳು") },
            placeholder = { Text("ಉದಾ: ಪ್ಲಂಬರ್, ಎಲೆಕ್ಟ್ರಿಷಿಯನ್, ಮನೆ ಕೆಲಸ") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("ಸೇವೆ ಆಯ್ಕೆಮಾಡಿ", fontWeight = FontWeight.SemiBold)
        SkillChips(state.skill) { skill -> if (skill != null) viewModel.update { copy(skill = skill) } }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("ಇಂದು ಲಭ್ಯ")
            Switch(checked = state.availableToday, onCheckedChange = { viewModel.update { copy(availableToday = it) } })
        }
        Button(onClick = viewModel::save, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("ಸೇವ್ ಮಾಡಿ") }
        StateMessage(state.saveState)
    }
}

@Composable
private fun PhotoPickerPreview(photoUri: Uri?, onPick: () -> Unit) {
    ElevatedCard(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            AsyncImage(
                model = photoUri,
                contentDescription = "ಕೆಲಸಗಾರರ ಫೋಟೋ",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(78.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text("ಕೆಲಸಗಾರರ ಫೋಟೋ", fontWeight = FontWeight.Bold)
                Text("ಇದನ್ನು ಒತ್ತಿ Gallery ಯಿಂದ ಫೋಟೋ ಆಯ್ಕೆಮಾಡಿ.", style = MaterialTheme.typography.bodySmall)
            }
            OutlinedButton(onClick = onPick) {
                Icon(Icons.Rounded.PhotoCamera, contentDescription = null)
                Text(" ಫೋಟೋ ಆಯ್ಕೆ")
            }
        }
    }
}

@Composable
fun WorkerDetailsScreen(
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onDeleted: () -> Unit,
    viewModel: WorkerDetailsViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsState()
    val worker = state.worker
    if (worker == null) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("ಈ ಕೆಲಸಗಾರರ ವಿವರ ಸಿಗಲಿಲ್ಲ", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("ಕೆಲಸಗಾರರನ್ನು ತೆಗೆದುಹಾಕಿದ್ದರೆ ಅಥವಾ ಹಳೆಯ ಪುಟ ತೆರೆದಿದ್ದರೆ, ಮನೆ ಪುಟಕ್ಕೆ ಹಿಂದಿರುಗಿ.")
            Spacer(Modifier.height(20.dp))
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("ಮನೆ ಪುಟಕ್ಕೆ ಹೋಗಿ")
            }
        }
        return
    }
    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Box {
                Box(
                    modifier = Modifier.fillMaxWidth().height(260.dp).background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    if (worker.photoUrl.isBlank()) {
                        WorkerAvatar(worker = worker, modifier = Modifier.size(132.dp))
                    } else {
                        AsyncImage(
                            model = worker.photoUrl,
                            contentDescription = worker.fullName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
                TextButton(onClick = onBack, modifier = Modifier.padding(12.dp)) { Text("ಹಿಂದೆ") }
            }
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(worker.fullName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("${worker.skill.kannadaName} • ₹${worker.dailyRate}/ದಿನ", style = MaterialTheme.typography.titleMedium)
                InfoRow(Icons.Rounded.LocationOn, "${worker.area} • ${worker.distanceKm} ಕಿ.ಮೀ ದೂರ")
                InfoRow(Icons.Rounded.Timer, "ಅಂದಾಜು ಪ್ರಯಾಣ ಸಮಯ: ${worker.travelTimeKannada()}")
                Text(if (state.availableToday || worker.isAvailableToday) "ಇಂದು ಲಭ್ಯ" else "ಲಭ್ಯವಿಲ್ಲ", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                HorizontalDivider()
                Text("ಸೇವೆಯ ವಿವರ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(worker.descriptionKannada.ifBlank { "ಈ ಕೆಲಸಗಾರರ ಸೇವೆಯ ವಿವರ ಇನ್ನೂ ಸೇರಿಸಲಾಗಿಲ್ಲ." })
                if (worker.extraSkillsKannada.isNotBlank()) {
                    Text("ಹೆಚ್ಚುವರಿ ಕೆಲಸಗಳು: ${worker.extraSkillsKannada}")
                }
                Text("ಅನುಭವ: ${worker.experienceYears} ವರ್ಷ")
                Text("ರೇಟಿಂಗ್: %.1f (%d ವಿಮರ್ಶೆಗಳು)".format(worker.ratingAverage, worker.ratingCount))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${worker.phoneNumber}"))) }, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Rounded.Call, contentDescription = null)
                        Text(" ಕರೆ ಮಾಡಿ")
                    }
                    OutlinedButton(onClick = { openWhatsApp(context, worker) }, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Rounded.Chat, contentDescription = null)
                        Text(" ವಾಟ್ಸಾಪ್")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = { onEdit(worker.id) }, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Rounded.Edit, contentDescription = null)
                        Text(" ತಿದ್ದುಪಡಿ")
                    }
                    OutlinedButton(
                        onClick = {
                            viewModel.deleteWorker()
                            onDeleted()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Delete, contentDescription = null)
                        Text(" ತೆಗೆದುಹಾಕಿ")
                    }
                }
                Text("ರೇಟಿಂಗ್ ನೀಡಿ", fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (1..5).forEach { score ->
                        IconButton(onClick = { viewModel.rate(score) }) {
                            Icon(Icons.Rounded.Star, contentDescription = "$score")
                        }
                    }
                }
                if (state.message.isNotBlank()) Text(state.message, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
        Text(text)
    }
}

private fun openWhatsApp(context: android.content.Context, worker: Worker) {
    val message = URLEncoder.encode("ನಮಸ್ಕಾರ ${worker.fullName}, Mane-Kelsa ನಲ್ಲಿ ನಿಮ್ಮ ಸೇವೆ ನೋಡಿದೆ.", StandardCharsets.UTF_8.toString())
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/${worker.phoneNumber.filter(Char::isDigit)}?text=$message")))
}

@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    onAdmin: () -> Unit,
    onRegisterWorker: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val profile by viewModel.profile.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("ಪ್ರೊಫೈಲ್", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("ಹೆಸರು: ${profile?.displayName ?: "ಹೊಸ ಬಳಕೆದಾರ"}")
        Text("ಫೋನ್: ${profile?.phoneNumber ?: "-"}")
        Text("ಪ್ರದೇಶ: ${profile?.area ?: "-"}")
        Button(onClick = onRegisterWorker, modifier = Modifier.fillMaxWidth()) { Text("ಕೆಲಸಗಾರ ಪ್ರೊಫೈಲ್ ಸೇರಿಸಿ / ತಿದ್ದುಪಡಿ") }
        OutlinedButton(onClick = { viewModel.seedCategories() }, modifier = Modifier.fillMaxWidth()) { Text("ಸೇವೆಗಳ ವರ್ಗಗಳನ್ನು Firebase ಗೆ ಸೇರಿಸಿ") }
        OutlinedButton(onClick = onAdmin, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null)
            Text(" ಅಡ್ಮಿನ್ ಪ್ಯಾನೆಲ್")
        }
        Button(onClick = {
            viewModel.logout()
            onLogout()
        }, modifier = Modifier.fillMaxWidth()) { Text("ಲಾಗ್ ಔಟ್") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(onBack: () -> Unit, viewModel: AdminViewModel = hiltViewModel()) {
    val workers by viewModel.workers.collectAsState()
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("ಅಡ್ಮಿನ್") }, navigationIcon = { TextButton(onClick = onBack) { Text("ಹಿಂದೆ") } }) }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { Text("ನಕಲಿ ಪ್ರೊಫೈಲ್ ತೆಗೆದುಹಾಕಿ", fontWeight = FontWeight.Bold) }
            items(workers, key = { it.id }) { worker ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(worker.fullName, fontWeight = FontWeight.SemiBold)
                        Text("${worker.skill.kannadaName} • ${worker.area}")
                    }
                    IconButton(onClick = { viewModel.removeWorker(worker.id) }) {
                        Icon(Icons.Rounded.Delete, contentDescription = "ತೆಗೆದುಹಾಕಿ")
                    }
                }
            }
        }
    }
}

@Composable
private fun StateMessage(state: UiState<*>) {
    when (state) {
        UiState.Loading -> LoadingState("ಸ್ವಲ್ಪ ಕಾಯಿರಿ...")
        is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
        is UiState.Success -> Text("ಯಶಸ್ವಿಯಾಗಿದೆ", color = MaterialTheme.colorScheme.primary)
        UiState.Idle -> Unit
    }
}
