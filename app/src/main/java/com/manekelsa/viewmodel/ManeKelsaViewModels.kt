package com.manekelsa.viewmodel

import android.app.Activity
import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.manekelsa.domain.repository.AuthRepository
import com.manekelsa.domain.repository.UserRepository
import com.manekelsa.domain.repository.WorkerRepository
import com.manekelsa.model.Rating
import com.manekelsa.model.SkillCategory
import com.manekelsa.model.UiState
import com.manekelsa.model.UserProfile
import com.manekelsa.model.UserRole
import com.manekelsa.model.Worker
import com.manekelsa.util.NetworkMonitor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TWO_HOURS_DISTANCE_KM = 30

object LocalWorkerStore {
    private val _workers = MutableStateFlow(demoWorkers())
    val workers: StateFlow<List<Worker>> = _workers

    fun add(worker: Worker) {
        _workers.value = listOf(worker) + _workers.value.filterNot { it.id == worker.id }
    }

    fun delete(workerId: String) {
        _workers.value = _workers.value.filterNot { it.id == workerId }
    }

    fun find(workerId: String): Worker? = _workers.value.firstOrNull { it.id == workerId }
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    val authUser = authRepository.observeAuthState()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), authRepository.currentUser)

    private val _loginState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val loginState: StateFlow<UiState<Unit>> = _loginState

    fun startPhoneLogin(activity: Activity, rawPhone: String) {
        val phone = rawPhone.trim()
        if (!phone.matches(Regex("^\\+[1-9][0-9]{9,14}$"))) {
            _loginState.value = UiState.Error("ದೇಶ ಕೋಡ್ ಜೊತೆಗೆ ಸರಿಯಾದ ಫೋನ್ ಸಂಖ್ಯೆ ನೀಡಿ")
            return
        }
        viewModelScope.launch {
            _loginState.value = UiState.Loading
            runCatching { authRepository.startPhoneLogin(activity, phone) }
                .onSuccess { _loginState.value = UiState.Success(Unit) }
                .onFailure { _loginState.value = UiState.Error(it.message ?: "OTP ಕಳುಹಿಸಲು ಆಗಲಿಲ್ಲ") }
        }
    }

    fun verifyOtp(otp: String) {
        if (otp.length < 6) {
            _loginState.value = UiState.Error("6 ಅಂಕಿಯ OTP ನಮೂದಿಸಿ")
            return
        }
        viewModelScope.launch {
            _loginState.value = UiState.Loading
            authRepository.verifyOtp(otp)
                .onSuccess { _loginState.value = UiState.Success(Unit) }
                .onFailure { _loginState.value = UiState.Error(it.message ?: "OTP ತಪ್ಪಾಗಿದೆ") }
        }
    }

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }
}

data class HomeUiState(
    val workers: List<Worker> = emptyList(),
    val query: String = "",
    val selectedSkill: SkillCategory? = null,
    val nearbyOnly: Boolean = true,
    val isOnline: Boolean = true
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    workerRepository: WorkerRepository,
    @Suppress("UNUSED_PARAMETER") networkMonitor: NetworkMonitor
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")
    private val skillFilter = MutableStateFlow<SkillCategory?>(null)
    private val nearbyOnly = MutableStateFlow(true)
    private val firebaseWorkers = skillFilter.flatMapLatest { workerRepository.observeWorkers(skill = it) }

    val uiState: StateFlow<HomeUiState> = combine(
        firebaseWorkers,
        LocalWorkerStore.workers,
        searchQuery,
        skillFilter,
        nearbyOnly
    ) { firebaseWorkers, localWorkers, query, skill, nearby ->
        val source = if (firebaseWorkers.isEmpty()) localWorkers else firebaseWorkers + localWorkers
        val filteredBySkill = if (skill == null) source else source.filter { it.skillKey == skill.key }
        val filteredByText = if (query.isBlank()) filteredBySkill else filteredBySkill.filter {
            it.fullName.contains(query, ignoreCase = true) ||
                it.area.contains(query, ignoreCase = true) ||
                it.skill.kannadaName.contains(query)
        }
        val finalList = if (nearby) filteredByText.filter { it.distanceKm <= TWO_HOURS_DISTANCE_KM } else filteredByText
        HomeUiState(finalList.sortedBy { it.distanceKm }, query, skill, nearby, true)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun updateSearch(value: String) {
        searchQuery.value = value
    }

    fun selectSkill(skill: SkillCategory?) {
        skillFilter.value = skill
    }

    fun setNearbyOnly(value: Boolean) {
        nearbyOnly.value = value
    }
}

data class WorkerFormState(
    val fullName: String = "",
    val skill: SkillCategory = SkillCategory.Cleaning,
    val dailyRate: String = "",
    val area: String = "",
    val phoneNumber: String = "",
    val distanceKm: String = "",
    val experienceYears: String = "",
    val descriptionKannada: String = "",
    val extraSkillsKannada: String = "",
    val availableToday: Boolean = true,
    val photoUri: Uri? = null,
    val saveState: UiState<String> = UiState.Idle
)

@HiltViewModel
class WorkerFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val workerRepository: WorkerRepository
) : ViewModel() {
    private val editingWorkerId: String? = savedStateHandle["workerId"]
    private val editingWorker = editingWorkerId?.let { LocalWorkerStore.find(it) }
    private val _state = MutableStateFlow(
        editingWorker?.let {
            WorkerFormState(
                fullName = it.fullName,
                skill = it.skill,
                dailyRate = it.dailyRate.toString(),
                area = it.area,
                phoneNumber = it.phoneNumber,
                distanceKm = it.distanceKm.toString(),
                experienceYears = it.experienceYears.toString(),
                descriptionKannada = it.descriptionKannada,
                extraSkillsKannada = it.extraSkillsKannada,
                availableToday = it.isAvailableToday,
                photoUri = it.photoUrl.takeIf(String::isNotBlank)?.let(Uri::parse)
            )
        } ?: WorkerFormState(phoneNumber = authRepository.currentUser?.phoneNumber.orEmpty())
    )
    val state: StateFlow<WorkerFormState> = _state

    fun update(reducer: WorkerFormState.() -> WorkerFormState) {
        _state.value = _state.value.reducer()
    }

    fun save() {
        val current = _state.value
        val rate = current.dailyRate.toIntOrNull()
        val distance = current.distanceKm.toIntOrNull()
        val experience = current.experienceYears.toIntOrNull() ?: 0
        if (current.fullName.isBlank() || current.area.isBlank() || current.phoneNumber.isBlank() || rate == null || distance == null) {
            _state.value = current.copy(saveState = UiState.Error("ಹೆಸರು, ಪ್ರದೇಶ, ಫೋನ್, ಕೂಲಿ ಮತ್ತು ದೂರವನ್ನು ಸರಿಯಾಗಿ ತುಂಬಿ"))
            return
        }
        viewModelScope.launch {
            _state.value = current.copy(saveState = UiState.Loading)
            val worker = Worker(
                id = editingWorkerId ?: "local-${System.currentTimeMillis()}",
                fullName = current.fullName.trim(),
                skillKey = current.skill.key,
                dailyRate = rate,
                area = current.area.trim(),
                phoneNumber = current.phoneNumber.trim(),
                photoUrl = current.photoUri?.toString().orEmpty(),
                distanceKm = distance,
                experienceYears = experience,
                descriptionKannada = current.descriptionKannada.trim(),
                extraSkillsKannada = current.extraSkillsKannada.trim(),
                isAvailableToday = current.availableToday,
                isVerified = true
            )
            LocalWorkerStore.add(worker)
            runCatching {
                userRepository.saveProfile(
                    UserProfile(
                        id = authRepository.currentUser?.uid.orEmpty(),
                        phoneNumber = current.phoneNumber,
                        displayName = current.fullName,
                        role = UserRole.Worker,
                        area = current.area
                    )
                )
            }
            _state.value = _state.value.copy(saveState = UiState.Success(worker.id))
        }
    }
}

data class WorkerDetailsUiState(
    val worker: Worker? = null,
    val availableToday: Boolean = false,
    val message: String = ""
)

@HiltViewModel
class WorkerDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val workerRepository: WorkerRepository
) : ViewModel() {
    private val workerId: String = checkNotNull(savedStateHandle["workerId"])
    private val message = MutableStateFlow("")

    val uiState: StateFlow<WorkerDetailsUiState> = combine(
        LocalWorkerStore.workers,
        message
    ) { workers, text ->
        val worker = workers.firstOrNull { it.id == workerId }
        WorkerDetailsUiState(worker, worker?.isAvailableToday == true, text)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WorkerDetailsUiState(worker = LocalWorkerStore.find(workerId)))

    fun rate(score: Int) {
        viewModelScope.launch {
            workerRepository.addRating(Rating(workerId = workerId, score = score))
                .onSuccess { message.value = "ಧನ್ಯವಾದಗಳು, ನಿಮ್ಮ ರೇಟಿಂಗ್ ಸೇರಿಸಲಾಗಿದೆ" }
                .onFailure { message.value = it.message ?: "ರೇಟಿಂಗ್ ಸೇರಿಸಲಿಲ್ಲ" }
        }
    }

    fun deleteWorker() {
        LocalWorkerStore.delete(workerId)
    }
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    userRepository: UserRepository,
    private val workerRepository: WorkerRepository
) : ViewModel() {
    val profile = userRepository.observeCurrentProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }

    fun seedCategories() {
        viewModelScope.launch { workerRepository.seedCategories() }
    }
}

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val workerRepository: WorkerRepository
) : ViewModel() {
    val workers: StateFlow<List<Worker>> = workerRepository.observeWorkers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun removeWorker(workerId: String) {
        viewModelScope.launch { workerRepository.removeWorker(workerId) }
    }
}

private fun demoWorkers() = listOf(
    Worker(
        id = "demo-1",
        fullName = "ಸೀತಾ",
        skillKey = SkillCategory.Cleaning.key,
        dailyRate = 600,
        area = "ಶಿವಮೊಗ್ಗ - ಗೋಪಾಳ",
        phoneNumber = "+919999999999",
        photoUrl = "",
        distanceKm = 4,
        experienceYears = 5,
        descriptionKannada = "ಮನೆ ಸ್ವಚ್ಛತೆ, ಪಾತ್ರೆ ತೊಳೆಯುವುದು ಮತ್ತು ನೆಲ ಒರೆಸುವ ಕೆಲಸವನ್ನು ಸರಿಯಾಗಿ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಮನೆ ಕೆಲಸ",
        isAvailableToday = true,
        ratingAverage = 4.8,
        ratingCount = 23,
        isVerified = true
    ),
    Worker(
        id = "demo-2",
        fullName = "ರವಿ",
        skillKey = SkillCategory.Plumbing.key,
        dailyRate = 900,
        area = "ಶಿವಮೊಗ್ಗ - ವಿನೋಬ ನಗರ",
        phoneNumber = "+919888888888",
        photoUrl = "",
        distanceKm = 12,
        experienceYears = 7,
        descriptionKannada = "ಟ್ಯಾಪ್, ಪೈಪ್ ಲೀಕ್, ಬಾತ್ ರೂಂ ಫಿಟ್ಟಿಂಗ್ ಮತ್ತು ನೀರಿನ ಮೋಟಾರ್ ಕೆಲಸ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಎಲೆಕ್ಟ್ರಿಷಿಯನ್ ಸಣ್ಣ ಕೆಲಸ",
        isAvailableToday = true,
        ratingAverage = 4.6,
        ratingCount = 17,
        isVerified = true
    ),
    Worker(
        id = "demo-3",
        fullName = "ರಾಜು",
        skillKey = SkillCategory.Electrician.key,
        dailyRate = 1000,
        area = "ಶಿವಮೊಗ್ಗ - ದುರ್ಗಿಗುಡಿ",
        phoneNumber = "+919777777777",
        photoUrl = "",
        distanceKm = 8,
        experienceYears = 6,
        descriptionKannada = "ಲೈಟ್, ಫ್ಯಾನ್, ಸ್ವಿಚ್ ಬೋರ್ಡ್ ಮತ್ತು ಸಣ್ಣ ವೈರಿಂಗ್ ಕೆಲಸಗಳನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಪ್ಲಂಬರ್ ಸಣ್ಣ ಕೆಲಸ",
        isAvailableToday = true,
        ratingAverage = 4.7,
        ratingCount = 19,
        isVerified = true
    ),
    Worker(
        id = "demo-4",
        fullName = "ಗೀತಾ",
        skillKey = SkillCategory.HouseHelp.key,
        dailyRate = 650,
        area = "ಶಿವಮೊಗ್ಗ - ವಿದ್ಯಾನಗರ",
        phoneNumber = "+919666666666",
        photoUrl = "",
        distanceKm = 6,
        experienceYears = 4,
        descriptionKannada = "ಮನೆ ಕೆಲಸ, ಬಟ್ಟೆ ಮಡಿಸುವುದು, ಸಣ್ಣ ಸಹಾಯ ಮತ್ತು ದಿನನಿತ್ಯದ ಮನೆ ಸಹಾಯ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಸ್ವಚ್ಛತೆ",
        isAvailableToday = true,
        ratingAverage = 4.5,
        ratingCount = 14,
        isVerified = true
    ),
    Worker(
        id = "demo-5",
        fullName = "ಅನಿಲ್",
        skillKey = SkillCategory.Gardening.key,
        dailyRate = 750,
        area = "ಶಿವಮೊಗ್ಗ - ಸಾಗರ ರಸ್ತೆ",
        phoneNumber = "+919555555555",
        photoUrl = "",
        distanceKm = 20,
        experienceYears = 3,
        descriptionKannada = "ತೋಟ ಸ್ವಚ್ಛತೆ, ಗಿಡ ನೆಡುವುದು, ಹುಲ್ಲು ಕತ್ತರಿಸುವುದು ಮತ್ತು ನೀರು ಹಾಕುವ ಕೆಲಸ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಸ್ವಚ್ಛತೆ",
        isAvailableToday = true,
        ratingAverage = 4.4,
        ratingCount = 10,
        isVerified = true
    ),
    Worker(
        id = "demo-6",
        fullName = "ಸುಮಾ",
        skillKey = SkillCategory.Cooking.key,
        dailyRate = 700,
        area = "ಶಿವಮೊಗ್ಗ - ಕೋಟೆ ರಸ್ತೆ",
        phoneNumber = "+919444444444",
        photoUrl = "",
        distanceKm = 10,
        experienceYears = 5,
        descriptionKannada = "ದೈನಂದಿನ ಅಡುಗೆ, ಚಪಾತಿ, ಊಟ ಮತ್ತು ಸಣ್ಣ ಸಮಾರಂಭಗಳ ಅಡುಗೆ ಮಾಡುತ್ತೇನೆ.",
        extraSkillsKannada = "ಮನೆ ಕೆಲಸ",
        isAvailableToday = true,
        ratingAverage = 4.9,
        ratingCount = 31,
        isVerified = true
    )
)
