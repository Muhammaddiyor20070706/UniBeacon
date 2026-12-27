package com.example.unibeacon.Data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class PresenceStatus(
    val label: String,
    val icon: ImageVector,
    val color: Color,
    val backgroundColor: Color
) {
    Available("Available", Icons.Default.CheckCircle, Color(0xFF2E7D32), Color(0xFFE8F5E9)),
    InClass("In Class", Icons.Default.Schedule, Color(0xFFEF6C00), Color(0xFFFFF3E0)),
    Hidden("Hidden", Icons.Default.VisibilityOff, Color(0xFF616161), Color(0xFFF5F5F5))
}

data class FacultyMember(
    val id: Int,
    val title: String,
    val name: String,
    val department: String,
    val courseCode: String,
    val status: PresenceStatus,
    val location: LocationInfo,
    val isPrivateLocation: Boolean = false,
    val schedule: List<ScheduleItem>,
    val isAvailable: Boolean,
    val enrolledIn: String
)
data class LocationInfo(
    val building: String,
    val room: String,
    val details: String,
    val lastUpdated: String
)

data class ScheduleItem(
    val label: String,
    val timeRange: String
)
enum class TeachersStatus { Available, InClass, InMeeting }

data class VisibilityOption(
    val id: Int,
    val title: String,
    val description: String
)

data class VisibilityUiState(
    val isLocationSharingEnabled: Boolean = false,
    val currentStatus: TeachersStatus = TeachersStatus.Available,
    val locationText: String = "Turing Hall · Rm 304",
    val roomType: String = "Office",
    val selectedOptionId: Int = 2, // "My Enrolled Courses Only"
    val options: List<VisibilityOption> = listOf(
        VisibilityOption(1, "All University Students", "Any signed-in student can view your campus room."),
        VisibilityOption(2, "My Enrolled Courses Only", "Visible only to students in CS-301 and CS-410."),
        VisibilityOption(3, "Office Hours Only", "Automatically hidden outside 14:00–16:30."),
        VisibilityOption(4, "Nobody (Location Hidden)", "Students see \"Location Hidden\" until you allow it.")
    )
)



