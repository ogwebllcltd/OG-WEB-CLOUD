package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole {
    STUDENT,
    INSTRUCTOR,
    ADMIN
}

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val email: String,
    val fullName: String,
    val role: UserRole,
    val titleOrMajor: String,
    val avatarInitials: String,
    val enrolledCoursesCount: Int = 1,
    val certificatesCount: Int = 0,
    val joinedDate: String = "2026-01-15"
)

@Entity(tableName = "courses")
data class Course(
    @PrimaryKey val id: String,
    val title: String,
    val category: String, // Software Engineering, Cloud & DevOps, AI & Data, Cybersecurity, Mobile
    val duration: String,
    val level: String, // Beginner, Intermediate, Advanced
    val projectsCount: Int,
    val rating: Double,
    val studentsEnrolled: Int,
    val description: String,
    val tags: List<String>,
    val isFlagship: Boolean = false,
    val modules: List<String> = emptyList()
)

@Entity(tableName = "analytics_events")
data class AnalyticsEvent(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long,
    val eventType: String, // "ENROLLMENT", "ADMISSION_SUBMIT", "COPILOT_QUERY", "MODULE_COMPLETED", "LIVE_ACTIVE"
    val title: String,
    val userLocation: String,
    val detail: String,
    val tagColorHex: String = "#00E5FF"
)

@Entity(tableName = "admissions")
data class AdmissionApplication(
    @PrimaryKey val id: String,
    val applicantName: String,
    val email: String,
    val phone: String,
    val program: String,
    val educationLevel: String,
    val studyMode: String, // "Full Immersion (1 Year)", "Hybrid Weekend", "Online Self-Paced"
    val motivation: String,
    val status: String = "Under Review", // "Pending", "Under Review", "Admitted"
    val submittedAt: Long = System.currentTimeMillis()
)

data class CopilotRoadmap(
    val title: String,
    val userGoal: String,
    val targetDuration: String,
    val phases: List<RoadmapPhase>
)

data class RoadmapPhase(
    val phaseNumber: Int,
    val phaseTitle: String,
    val keySkills: List<String>,
    val estimatedWeeks: Int,
    val milestoneProject: String
)

data class RealtimeMetric(
    val activeLearners: Int,
    val peakToday: Int,
    val totalEnrollments: Int,
    val admissionRate: Double,
    val satisfactionRate: Double,
    val averageCompletion: Double,
    val serverLatencyMs: Int,
    val uptimePercent: Double
)
