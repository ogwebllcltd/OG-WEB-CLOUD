package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.OgWebCloudDatabase
import com.example.data.model.*
import com.example.data.repository.OgWebCloudRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.random.Random

enum class NavSection {
    HOME,
    COURSES,
    ADMISSIONS,
    AI_COPILOT,
    ANALYTICS
}

data class AnalyticsChartPoint(val label: String, val value: Float, val secondaryValue: Float = 0f)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: OgWebCloudRepository

    // Navigation State
    private val _currentSection = MutableStateFlow(NavSection.HOME)
    val currentSection: StateFlow<NavSection> = _currentSection.asStateFlow()

    // Auth State
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _showAuthDialog = MutableStateFlow(false)
    val showAuthDialog: StateFlow<Boolean> = _showAuthDialog.asStateFlow()

    private val _authMode = MutableStateFlow<String>("LOGIN") // "LOGIN", "REGISTER"
    val authMode: StateFlow<String> = _authMode.asStateFlow()

    // Selected Course for Detail Modal
    private val _selectedCourse = MutableStateFlow<Course?>(null)
    val selectedCourse: StateFlow<Course?> = _selectedCourse.asStateFlow()

    // AI Copilot State
    private val _copilotInput = MutableStateFlow("Generate a personalized 2026 full-stack software development roadmap for a beginner student...")
    val copilotInput: StateFlow<String> = _copilotInput.asStateFlow()

    private val _copilotRoadmap = MutableStateFlow<CopilotRoadmap?>(null)
    val copilotRoadmap: StateFlow<CopilotRoadmap?> = _copilotRoadmap.asStateFlow()

    private val _isCopilotLoading = MutableStateFlow(false)
    val isCopilotLoading: StateFlow<Boolean> = _isCopilotLoading.asStateFlow()

    // Analytics Real-Time State
    private val _realtimeMetric = MutableStateFlow(
        RealtimeMetric(
            activeLearners = 3482,
            peakToday = 4910,
            totalEnrollments = 42850,
            admissionRate = 68.4,
            satisfactionRate = 98.6,
            averageCompletion = 84.2,
            serverLatencyMs = 24,
            uptimePercent = 99.99
        )
    )
    val realtimeMetric: StateFlow<RealtimeMetric> = _realtimeMetric.asStateFlow()

    private val _selectedAnalyticsTimeframe = MutableStateFlow("Real-Time") // "Real-Time", "Today", "7 Days", "30 Days", "1 Year"
    val selectedAnalyticsTimeframe: StateFlow<String> = _selectedAnalyticsTimeframe.asStateFlow()

    // Course Filter
    private val _selectedCourseCategory = MutableStateFlow("All")
    val selectedCourseCategory: StateFlow<String> = _selectedCourseCategory.asStateFlow()

    private val _searchCourseQuery = MutableStateFlow("")
    val searchCourseQuery: StateFlow<String> = _searchCourseQuery.asStateFlow()

    // Snackbar / Feedback
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    // Admission Form Data
    var admissionApplicantName = MutableStateFlow("")
    var admissionEmail = MutableStateFlow("")
    var admissionPhone = MutableStateFlow("+234 ")
    var admissionProgram = MutableStateFlow("Advanced Diploma in Software Engineering")
    var admissionStudyMode = MutableStateFlow("Full Immersion (1 Year)")
    var admissionEducationLevel = MutableStateFlow("Undergraduate Degree")
    var admissionMotivation = MutableStateFlow("")
    var isAdmissionSubmitting = MutableStateFlow(false)

    // Data streams from repository
    val courses: StateFlow<List<Course>>
    val recentAnalytics: StateFlow<List<AnalyticsEvent>>
    val admissions: StateFlow<List<AdmissionApplication>>

    init {
        val db = OgWebCloudDatabase.getDatabase(application)
        repository = OgWebCloudRepository(db)

        courses = repository.courses.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

        recentAnalytics = repository.recentAnalytics.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

        admissions = repository.admissions.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
            // Set default logged in demo user (Student)
            _currentUser.value = repository.getUser("usr_student_1")
            // Generate default copilot roadmap
            _copilotRoadmap.value = repository.generateCopilotRoadmap(_copilotInput.value)
        }

        startRealtimeTelemetryEngine()
    }

    private fun startRealtimeTelemetryEngine() {
        viewModelScope.launch {
            val cities = listOf(
                "Lagos, Nigeria", "Abuja, Nigeria", "London, UK", "Nairobi, Kenya",
                "Accra, Ghana", "Kigali, Rwanda", "Toronto, Canada", "Berlin, Germany",
                "Port Harcourt, Nigeria", "Johannesburg, SA"
            )
            val events = listOf(
                "New Student Enrolled in Cloud DevOps" to "#00E5FF",
                "Advanced Python Capstone Submitted" to "#00E676",
                "AI Copilot Syllabus Query" to "#7C4DFF",
                "Software Engineering Code Test Passed" to "#FFAB00",
                "Admissions Interview Scheduled" to "#0070F3"
            )

            while (true) {
                delay(4000)
                // Fluctuate active metrics realistically
                val delta = Random.nextInt(-18, 25)
                val currentActive = (_realtimeMetric.value.activeLearners + delta).coerceIn(3100, 5200)
                val newPeak = maxOf(_realtimeMetric.value.peakToday, currentActive)
                val latency = Random.nextInt(19, 32)

                _realtimeMetric.value = _realtimeMetric.value.copy(
                    activeLearners = currentActive,
                    peakToday = newPeak,
                    serverLatencyMs = latency
                )

                // Occasionally emit live event
                if (Random.nextBoolean()) {
                    val city = cities.random()
                    val (evtTitle, colorHex) = events.random()
                    repository.logEvent(
                        eventType = "LIVE_TELEMETRY",
                        title = evtTitle,
                        userLocation = city,
                        detail = "Active learner session telemetry verified at ${System.currentTimeMillis() % 100000}",
                        tagColorHex = colorHex
                    )
                }
            }
        }
    }

    fun navigateTo(section: NavSection) {
        _currentSection.value = section
        viewModelScope.launch {
            repository.logEvent(
                eventType = "NAV_EVENT",
                title = "User Navigated to ${section.name}",
                userLocation = "App Client",
                detail = "Accessed section ${section.name}"
            )
        }
    }

    fun openAuthDialog(mode: String = "LOGIN") {
        _authMode.value = mode
        _showAuthDialog.value = true
    }

    fun closeAuthDialog() {
        _showAuthDialog.value = false
    }

    fun switchDemoUser(role: UserRole) {
        viewModelScope.launch {
            val user = when (role) {
                UserRole.STUDENT -> repository.getUser("usr_student_1")
                UserRole.INSTRUCTOR -> repository.getUser("usr_instructor_1")
                UserRole.ADMIN -> repository.getUser("usr_admin_1")
            }
            _currentUser.value = user
            _showAuthDialog.value = false
            _snackbarMessage.value = "Switched to ${role.name.lowercase().replaceFirstChar { it.uppercase() }} profile: ${user?.fullName}"
            repository.logEvent(
                eventType = "AUTH_SWITCH",
                title = "Switched Role to ${role.name}",
                userLocation = "Portal Session",
                detail = "Active user is now ${user?.fullName} (${user?.email})"
            )
        }
    }

    fun login(email: String, name: String, role: UserRole = UserRole.STUDENT) {
        viewModelScope.launch {
            val newUser = User(
                id = "usr_" + UUID.randomUUID().toString().take(8),
                email = email.ifBlank { "learner@ogcloud.com" },
                fullName = name.ifBlank { "Tech Learner" },
                role = role,
                titleOrMajor = if (role == UserRole.ADMIN) "Operations Director" else "Enrolled Student",
                avatarInitials = name.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("").ifBlank { "OG" }
            )
            repository.saveUser(newUser)
            _currentUser.value = newUser
            _showAuthDialog.value = false
            _snackbarMessage.value = "Welcome back, ${newUser.fullName}!"
            repository.logEvent(
                eventType = "USER_LOGIN",
                title = "User Logged In",
                userLocation = "Web Cloud Client",
                detail = "${newUser.fullName} authenticated as ${newUser.role}"
            )
        }
    }

    fun logout() {
        _currentUser.value = null
        _snackbarMessage.value = "You have been logged out."
    }

    fun setCopilotInput(prompt: String) {
        _copilotInput.value = prompt
    }

    fun generateCopilotRoadmap() {
        viewModelScope.launch {
            _isCopilotLoading.value = true
            delay(900) // Brief simulation of AI reasoning
            _copilotRoadmap.value = repository.generateCopilotRoadmap(_copilotInput.value)
            _isCopilotLoading.value = false
            repository.logEvent(
                eventType = "COPILOT_QUERY",
                title = "Copilot Roadmap Generated",
                userLocation = "AI Studio Client",
                detail = "Prompt: ${_copilotInput.value.take(45)}...",
                tagColorHex = "#00E5FF"
            )
        }
    }

    fun setAnalyticsTimeframe(timeframe: String) {
        _selectedAnalyticsTimeframe.value = timeframe
    }

    fun setCourseCategory(category: String) {
        _selectedCourseCategory.value = category
    }

    fun setSearchCourseQuery(query: String) {
        _searchCourseQuery.value = query
    }

    fun selectCourse(course: Course?) {
        _selectedCourse.value = course
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun submitAdmissionForm(onSuccess: () -> Unit) {
        val name = admissionApplicantName.value.trim()
        val email = admissionEmail.value.trim()
        val phone = admissionPhone.value.trim()

        if (name.isBlank() || email.isBlank()) {
            _snackbarMessage.value = "Please enter your full name and email address."
            return
        }

        viewModelScope.launch {
            isAdmissionSubmitting.value = true
            delay(1000)
            val app = AdmissionApplication(
                id = "adm_" + UUID.randomUUID().toString().take(8),
                applicantName = name,
                email = email,
                phone = phone,
                program = admissionProgram.value,
                educationLevel = admissionEducationLevel.value,
                studyMode = admissionStudyMode.value,
                motivation = admissionMotivation.value.ifBlank { "Passionate about transforming my career through OG Web Cloud immersion." }
            )
            repository.submitAdmission(app)
            isAdmissionSubmitting.value = false
            _snackbarMessage.value = "Application submitted successfully! Application ID: ${app.id}"
            // Reset form
            admissionApplicantName.value = ""
            admissionEmail.value = ""
            admissionMotivation.value = ""
            onSuccess()
        }
    }
}
