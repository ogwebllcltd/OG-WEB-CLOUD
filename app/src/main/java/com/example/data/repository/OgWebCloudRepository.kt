package com.example.data.repository

import com.example.data.local.OgWebCloudDatabase
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class OgWebCloudRepository(private val database: OgWebCloudDatabase) {

    val courses: Flow<List<Course>> = database.courseDao().getAllCourses()
    val recentAnalytics: Flow<List<AnalyticsEvent>> = database.analyticsDao().getRecentEvents()
    val admissions: Flow<List<AdmissionApplication>> = database.admissionDao().getAllApplications()

    suspend fun seedInitialDataIfEmpty() {
        val count = database.analyticsDao().getEventCount()
        if (count == 0) {
            // Seed Demo Users
            val demoUsers = listOf(
                User(
                    id = "usr_student_1",
                    email = "chidi.okonkwo@ogcloud.com",
                    fullName = "Chidi Okonkwo",
                    role = UserRole.STUDENT,
                    titleOrMajor = "Software Engineering Student",
                    avatarInitials = "CO",
                    enrolledCoursesCount = 2,
                    certificatesCount = 1
                ),
                User(
                    id = "usr_instructor_1",
                    email = "sarah.adebayo@ogcloud.com",
                    fullName = "Engr. Sarah Adebayo",
                    role = UserRole.INSTRUCTOR,
                    titleOrMajor = "Lead Cloud Architect & AI Mentor",
                    avatarInitials = "SA",
                    enrolledCoursesCount = 6,
                    certificatesCount = 12
                ),
                User(
                    id = "usr_admin_1",
                    email = "admin@ogwebcloud.com",
                    fullName = "Director Emeka Vance",
                    role = UserRole.ADMIN,
                    titleOrMajor = "Head of Academic Operations & Telemetry",
                    avatarInitials = "EV",
                    enrolledCoursesCount = 20,
                    certificatesCount = 20
                )
            )
            database.userDao().insertUsers(demoUsers)

            // Seed Courses
            val defaultCourses = listOf(
                Course(
                    id = "crs_flagship_se",
                    title = "Advanced Diploma in Software Engineering",
                    category = "Software Engineering",
                    duration = "1-Year Full Immersion",
                    level = "Comprehensive (Beginner to Pro)",
                    projectsCount = 10,
                    rating = 4.95,
                    studentsEnrolled = 14200,
                    description = "Master programming fundamentals and advanced software engineering concepts using Python, Java, databases, cloud technologies, and Artificial Intelligence while building desktop, web, and mobile applications.",
                    tags = listOf("Programming Principles", "Full Stack Development", "Databases & Architecture", "Artificial Intelligence & Cloud"),
                    isFlagship = true,
                    modules = listOf(
                        "Algorithms, Data Structures & Python Core",
                        "Object-Oriented Design & Java Systems",
                        "Modern Full-Stack React & Node.js Architecture",
                        "Relational & Distributed Databases (PostgreSQL, Redis)",
                        "Cloud Deployment, Docker, CI/CD & AI Agent Integration"
                    )
                ),
                Course(
                    id = "crs_cloud_devops",
                    title = "Cloud Infrastructure & DevOps Mastery",
                    category = "Cloud & DevOps",
                    duration = "6 Months",
                    level = "Intermediate to Advanced",
                    projectsCount = 8,
                    rating = 4.9,
                    studentsEnrolled = 8640,
                    description = "Architect scalable microservices, containerization with Kubernetes, Terraform IaC, and continuous deployment pipelines across AWS, Google Cloud, and Azure.",
                    tags = listOf("AWS & GCP", "Kubernetes & Docker", "Terraform IaC", "CI/CD Pipelines"),
                    isFlagship = false,
                    modules = listOf("Linux Systems Administration", "Containerization with Docker", "Kubernetes Orchestration", "Terraform & Multi-cloud")
                ),
                Course(
                    id = "crs_ai_ml",
                    title = "Applied Artificial Intelligence & Machine Learning",
                    category = "AI & Data",
                    duration = "8 Months",
                    level = "Intermediate",
                    projectsCount = 12,
                    rating = 4.98,
                    studentsEnrolled = 9800,
                    description = "Build intelligent neural systems, Large Language Model pipelines, computer vision systems, and deep predictive models using PyTorch, TensorFlow, and Hugging Face.",
                    tags = listOf("Deep Learning", "LLM Fine-Tuning", "PyTorch & Gemini", "Computer Vision"),
                    isFlagship = false,
                    modules = listOf("Data Engineering & Pandas", "Machine Learning Classical Algorithms", "Deep Neural Networks", "Generative AI & LLM Systems")
                ),
                Course(
                    id = "crs_cyber_sec",
                    title = "Cybersecurity Defense & Ethical Hacking",
                    category = "Cybersecurity",
                    duration = "6 Months",
                    level = "All Levels",
                    projectsCount = 7,
                    rating = 4.88,
                    studentsEnrolled = 5400,
                    description = "Protect modern enterprise networks, conduct penetration testing, vulnerability assessments, and digital forensics in state-of-the-art virtual cyber ranges.",
                    tags = listOf("Network Defense", "Penetration Testing", "Security Operations (SOC)", "Cryptography"),
                    isFlagship = false,
                    modules = listOf("Network Fundamentals & Protocols", "Threat Modeling & Pen Testing", "SOC Analysis & SIEM", "Incident Response")
                ),
                Course(
                    id = "crs_mobile_dev",
                    title = "Native Android & Multiplatform App Engineering",
                    category = "Mobile",
                    duration = "5 Months",
                    level = "Beginner to Intermediate",
                    projectsCount = 6,
                    rating = 4.92,
                    studentsEnrolled = 6120,
                    description = "Design and build production-grade mobile applications with Kotlin, Jetpack Compose, Kotlin Multiplatform, and clean architecture.",
                    tags = listOf("Kotlin", "Jetpack Compose", "Clean Architecture", "REST & Room DB"),
                    isFlagship = false,
                    modules = listOf("Kotlin Programming Syntax", "Modern Compose UI/UX", "State Management & Coroutines", "Store Deployment & Security")
                )
            )
            database.courseDao().insertCourses(defaultCourses)

            // Seed Initial Analytics Telemetry Events
            val now = System.currentTimeMillis()
            val initialEvents = listOf(
                AnalyticsEvent(
                    timestamp = now - 1000 * 25,
                    eventType = "ENROLLMENT",
                    title = "New Enrollment: Flagship Diploma",
                    userLocation = "Lagos, Nigeria",
                    detail = "Applicant enrolled in 1-Year Software Engineering Immersion",
                    tagColorHex = "#00E676"
                ),
                AnalyticsEvent(
                    timestamp = now - 1000 * 60,
                    eventType = "COPILOT_QUERY",
                    title = "AI Career Roadmap Generated",
                    userLocation = "London, United Kingdom",
                    detail = "Generated Full-Stack AI Engineer 2026 Career Milestone",
                    tagColorHex = "#00E5FF"
                ),
                AnalyticsEvent(
                    timestamp = now - 1000 * 140,
                    eventType = "MODULE_COMPLETED",
                    title = "Module Distinction Awarded",
                    userLocation = "Nairobi, Kenya",
                    detail = "Student scored 98% in Cloud Containerization Capstone",
                    tagColorHex = "#7C4DFF"
                ),
                AnalyticsEvent(
                    timestamp = now - 1000 * 220,
                    eventType = "ADMISSION_SUBMIT",
                    title = "Admissions Application Received",
                    userLocation = "Accra, Ghana",
                    detail = "Bachelor graduate applied for Software Engineering with Scholarship inquiry",
                    tagColorHex = "#FF9100"
                )
            )
            initialEvents.forEach { database.analyticsDao().insertEvent(it) }

            // Seed Initial Application
            database.admissionDao().insertApplication(
                AdmissionApplication(
                    id = "adm_sample_1",
                    applicantName = "Tunde Adeleke",
                    email = "tunde.adeleke@gmail.com",
                    phone = "+234 803 123 4567",
                    program = "Advanced Diploma in Software Engineering",
                    educationLevel = "Undergraduate Degree",
                    studyMode = "Full Immersion (1 Year)",
                    motivation = "I want to transition from traditional accounting to becoming a cloud backend and AI systems engineer.",
                    status = "Admitted"
                )
            )
        }
    }

    suspend fun submitAdmission(application: AdmissionApplication) {
        database.admissionDao().insertApplication(application)
        database.analyticsDao().insertEvent(
            AnalyticsEvent(
                timestamp = System.currentTimeMillis(),
                eventType = "ADMISSION_SUBMIT",
                title = "New Admission Application: ${application.program}",
                userLocation = "Verified Applicant Portal",
                detail = "Applicant ${application.applicantName} submitted admission for ${application.studyMode}",
                tagColorHex = "#FF9100"
            )
        )
    }

    suspend fun logEvent(eventType: String, title: String, userLocation: String, detail: String, tagColorHex: String = "#00E5FF") {
        database.analyticsDao().insertEvent(
            AnalyticsEvent(
                timestamp = System.currentTimeMillis(),
                eventType = eventType,
                title = title,
                userLocation = userLocation,
                detail = detail,
                tagColorHex = tagColorHex
            )
        )
    }

    suspend fun getUser(id: String): User? = database.userDao().getUserById(id)
    suspend fun saveUser(user: User) = database.userDao().insertUser(user)

    fun generateCopilotRoadmap(goalPrompt: String): CopilotRoadmap {
        val lower = goalPrompt.lowercase()
        return when {
            lower.contains("cloud") || lower.contains("devops") -> CopilotRoadmap(
                title = "Cloud Infrastructure & SRE Roadmap 2026",
                userGoal = goalPrompt,
                targetDuration = "24 Weeks (6 Months)",
                phases = listOf(
                    RoadmapPhase(1, "Linux & Networking Foundations", listOf("Bash scripting", "TCP/IP & DNS", "Virtualization"), 6, "Automated Linux Server Provisioner"),
                    RoadmapPhase(2, "Containerization & Orchestration", listOf("Docker Multi-stage Builds", "Kubernetes Cluster Architecture", "Helm Charts"), 8, "High-Availability Microservices Mesh"),
                    RoadmapPhase(3, "Infrastructure as Code & CI/CD", listOf("Terraform AWS/GCP", "GitHub Actions", "ArgoCD GitOps"), 6, "Zero-Downtime Multi-Region Pipeline"),
                    RoadmapPhase(4, "Observability & SRE Production Readiness", listOf("Prometheus & Grafana", "Chaos Engineering", "Incident Response"), 4, "Enterprise SRE Monitoring Suite")
                )
            )
            lower.contains("ai") || lower.contains("data") || lower.contains("machine learning") -> CopilotRoadmap(
                title = "Artificial Intelligence & LLM Systems Roadmap 2026",
                userGoal = goalPrompt,
                targetDuration = "32 Weeks (8 Months)",
                phases = listOf(
                    RoadmapPhase(1, "Math & Python for Intelligence", listOf("Vector Calculus & Linear Algebra", "NumPy & Pandas", "Statistics"), 8, "Predictive Financial Risk Engine"),
                    RoadmapPhase(2, "Deep Learning & Neural Architectures", listOf("PyTorch Foundations", "Convolutional & Recurrent Nets", "Transformers"), 10, "Real-Time Object Detection & Audio Classifier"),
                    RoadmapPhase(3, "Generative AI, RAG & LLM Fine-Tuning", listOf("LangChain/LlamaIndex", "Vector DBs (Pinecone, Chroma)", "LoRA Fine-Tuning"), 8, "Enterprise Autonomous Knowledge Assistant"),
                    RoadmapPhase(4, "Production MLOps & Deployment", listOf("Model Serving (vLLM, Triton)", "TensorRT Optimization", "Model Monitoring"), 6, "Scalable AI Microservice on Kubernetes")
                )
            )
            else -> CopilotRoadmap(
                title = "Full-Stack Software Engineering & AI Specialization Roadmap 2026",
                userGoal = if (goalPrompt.isBlank()) "Generate a personalized 2026 full-stack software development roadmap for a beginner student..." else goalPrompt,
                targetDuration = "48 Weeks (1-Year Immersion)",
                phases = listOf(
                    RoadmapPhase(1, "Programming Fundamentals & Logic", listOf("Algorithmic Thinking", "Python & Java Syntax", "Data Structures", "Git Version Control"), 12, "Interactive CLI Financial System & Algorithmic Solver"),
                    RoadmapPhase(2, "Full-Stack Web Development & Databases", listOf("Modern TypeScript & React", "Node.js & FastAPI Backends", "PostgreSQL & Redis Caching"), 16, "Scalable Multi-Tenant E-Commerce & Academy Platform"),
                    RoadmapPhase(3, "AI Integration, Cloud & Career Placement", listOf("Gemini AI API Integration", "Docker & Cloud Deployment", "System Design & Mock Interviews"), 20, "Production SaaS with AI Agents & Global Portfolio")
                )
            )
        }
    }
}
