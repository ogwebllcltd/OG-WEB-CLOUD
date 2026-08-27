package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.theme.*
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdmissionsScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val applicantName by viewModel.admissionApplicantName.collectAsStateWithLifecycle()
    val email by viewModel.admissionEmail.collectAsStateWithLifecycle()
    val phone by viewModel.admissionPhone.collectAsStateWithLifecycle()
    val program by viewModel.admissionProgram.collectAsStateWithLifecycle()
    val studyMode by viewModel.admissionStudyMode.collectAsStateWithLifecycle()
    val eduLevel by viewModel.admissionEducationLevel.collectAsStateWithLifecycle()
    val motivation by viewModel.admissionMotivation.collectAsStateWithLifecycle()
    val isSubmitting by viewModel.isAdmissionSubmitting.collectAsStateWithLifecycle()
    val submittedApps by viewModel.admissions.collectAsStateWithLifecycle()

    var showSuccessCard by remember { mutableStateOf(false) }
    var lastSubmittedId by remember { mutableStateOf("") }

    val programOptions = listOf(
        "Advanced Diploma in Software Engineering",
        "Cloud Infrastructure & DevOps Mastery",
        "Applied Artificial Intelligence & Machine Learning",
        "Cybersecurity Defense & Ethical Hacking",
        "Native Android & Multiplatform App Engineering"
    )

    val studyModeOptions = listOf(
        "Full Immersion (1 Year)",
        "Hybrid Evening / Weekend (9 Months)",
        "Online Accelerated Self-Paced (6 Months)"
    )

    val eduLevelOptions = listOf(
        "High School / Secondary Graduate",
        "Undergraduate Student / Degree Holder",
        "Working Tech Professional",
        "Non-Tech Career Switcher"
    )

    var programExpanded by remember { mutableStateOf(false) }
    var modeExpanded by remember { mutableStateOf(false) }
    var eduExpanded by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(BgDarkNavy)
            .padding(16.dp)
            .testTag("admissions_screen")
    ) {
        // Header
        Text(
            text = "Admissions & Enrollment Portal",
            color = Color.White,
            fontWeight = FontWeight.Black,
            fontSize = 24.sp
        )
        Text(
            text = "Take the first step toward becoming an industry-ready tech professional.",
            color = TextSecondary,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Success Confirmation Banner if just submitted
        if (showSuccessCard) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(EmeraldDark.copy(alpha = 0.15f))
                    .border(1.dp, EmeraldSuccess, RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = EmeraldSuccess,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Application Successfully Received!",
                            color = EmeraldSuccess,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Your admission reference ID is $lastSubmittedId. Our admissions committee will review your profile and reach out within 24-48 business hours.",
                        color = Color.White,
                        fontSize = 12.sp,
                        lineHeight = 17.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Form Container Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceDarkNavy)
                .border(1.dp, SurfaceCardBorder, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    text = "Candidate Information",
                    color = CyanAccent,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                // Full Name
                OutlinedTextField(
                    value = applicantName,
                    onValueChange = { viewModel.admissionApplicantName.value = it },
                    label = { Text("Full Legal Name", color = TextSecondary, fontSize = 12.sp) },
                    placeholder = { Text("e.g. Chinedu Eze", color = TextMuted) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = SurfaceCardBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("admission_name_input")
                )

                // Email Address
                OutlinedTextField(
                    value = email,
                    onValueChange = { viewModel.admissionEmail.value = it },
                    label = { Text("Email Address", color = TextSecondary, fontSize = 12.sp) },
                    placeholder = { Text("e.g. learner@domain.com", color = TextMuted) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = SurfaceCardBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("admission_email_input")
                )

                // Phone Number
                OutlinedTextField(
                    value = phone,
                    onValueChange = { viewModel.admissionPhone.value = it },
                    label = { Text("Contact Phone / WhatsApp", color = TextSecondary, fontSize = 12.sp) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = SurfaceCardBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("admission_phone_input")
                )

                // Program Dropdown
                ExposedDropdownMenuBox(
                    expanded = programExpanded,
                    onExpandedChange = { programExpanded = !programExpanded }
                ) {
                    OutlinedTextField(
                        value = program,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Selected Program", color = TextSecondary, fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = programExpanded) },
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SurfaceCard,
                            unfocusedContainerColor = SurfaceCard,
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = SurfaceCardBorder,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth().menuAnchor()
                    )

                    ExposedDropdownMenu(
                        expanded = programExpanded,
                        onDismissRequest = { programExpanded = false },
                        modifier = Modifier.background(SurfaceDarkNavy)
                    ) {
                        programOptions.forEach { opt ->
                            DropdownMenuItem(
                                text = { Text(opt, color = Color.White, fontSize = 12.sp) },
                                onClick = {
                                    viewModel.admissionProgram.value = opt
                                    programExpanded = false
                                }
                            )
                        }
                    }
                }

                // Study Mode Dropdown
                ExposedDropdownMenuBox(
                    expanded = modeExpanded,
                    onExpandedChange = { modeExpanded = !modeExpanded }
                ) {
                    OutlinedTextField(
                        value = studyMode,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Preferred Study Mode", color = TextSecondary, fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = modeExpanded) },
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SurfaceCard,
                            unfocusedContainerColor = SurfaceCard,
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = SurfaceCardBorder,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth().menuAnchor()
                    )

                    ExposedDropdownMenu(
                        expanded = modeExpanded,
                        onDismissRequest = { modeExpanded = false },
                        modifier = Modifier.background(SurfaceDarkNavy)
                    ) {
                        studyModeOptions.forEach { opt ->
                            DropdownMenuItem(
                                text = { Text(opt, color = Color.White, fontSize = 12.sp) },
                                onClick = {
                                    viewModel.admissionStudyMode.value = opt
                                    modeExpanded = false
                                }
                            )
                        }
                    }
                }

                // Education Level Dropdown
                ExposedDropdownMenuBox(
                    expanded = eduExpanded,
                    onExpandedChange = { eduExpanded = !eduExpanded }
                ) {
                    OutlinedTextField(
                        value = eduLevel,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Current Background / Education", color = TextSecondary, fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = eduExpanded) },
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SurfaceCard,
                            unfocusedContainerColor = SurfaceCard,
                            focusedBorderColor = CyanAccent,
                            unfocusedBorderColor = SurfaceCardBorder,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth().menuAnchor()
                    )

                    ExposedDropdownMenu(
                        expanded = eduExpanded,
                        onDismissRequest = { eduExpanded = false },
                        modifier = Modifier.background(SurfaceDarkNavy)
                    ) {
                        eduLevelOptions.forEach { opt ->
                            DropdownMenuItem(
                                text = { Text(opt, color = Color.White, fontSize = 12.sp) },
                                onClick = {
                                    viewModel.admissionEducationLevel.value = opt
                                    eduExpanded = false
                                }
                            )
                        }
                    }
                }

                // Motivation Statement
                OutlinedTextField(
                    value = motivation,
                    onValueChange = { viewModel.admissionMotivation.value = it },
                    label = { Text("Statement of Purpose / Career Goal", color = TextSecondary, fontSize = 12.sp) },
                    placeholder = { Text("Tell us about your tech ambition and why OG WEB CLOUD...", color = TextMuted) },
                    minLines = 3,
                    maxLines = 5,
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = SurfaceCardBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Submit Button
                Button(
                    onClick = {
                        viewModel.submitAdmissionForm {
                            lastSubmittedId = "OG-${System.currentTimeMillis() % 100000}"
                            showSuccessCard = true
                        }
                    },
                    enabled = !isSubmitting,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("submit_admission_button")
                ) {
                    if (isSubmitting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Submitting Application...", color = Color.White, fontWeight = FontWeight.Bold)
                    } else {
                        Text(
                            text = "Submit Admission Application",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Submitted Applications Tracker if any exist
        if (submittedApps.isNotEmpty()) {
            Text(
                text = "Submitted Applications (${submittedApps.size})",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                submittedApps.forEach { app ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(SurfaceDarkNavy)
                            .border(1.dp, SurfaceCardBorder, RoundedCornerShape(10.dp))
                            .padding(12.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = app.program,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(EmeraldDark.copy(alpha = 0.2f))
                                        .border(1.dp, EmeraldSuccess, RoundedCornerShape(6.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = app.status,
                                        color = EmeraldSuccess,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Applicant: ${app.applicantName} • ${app.studyMode}",
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
