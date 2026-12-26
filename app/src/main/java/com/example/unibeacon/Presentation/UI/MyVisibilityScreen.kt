package com.example.unibeacon.Presentation.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unibeacon.Data.TeachersStatus
import com.example.unibeacon.Data.VisibilityUiState
import com.example.unibeacon.Presentation.UI.Components.InfoCard
import com.example.unibeacon.Presentation.UI.Components.SectionHeader
import com.example.unibeacon.Presentation.UI.Components.StatusChip
import com.example.unibeacon.Presentation.UI.Components.VisibilityRadioOption

@Composable
fun VisibilitySettingsScreen() {
    // In a real app, use: val viewModel: VisibilityViewModel = viewModel()
    // For this demo, we use local state
    var state by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(
        VisibilityUiState()
    ) }

    Scaffold(
        containerColor = LightGreyBg,
        bottomBar = {
            BottomNavigationPill(
                currentTab = "My Visibility",
                onTabClick = { /* Handle navigation */ }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            SectionHeader("My Visibility & Status", "Control whether students can see your campus room and who has permission.")

            // 1. Share Location Toggle Card
            InfoCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Share Campus Location", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Allow permitted students to see your building and room in real time.", fontSize = 12.sp, color = Color.Gray)
                    }
                    Switch(
                        checked = state.isLocationSharingEnabled,
                        onCheckedChange = { state = state.copy(isLocationSharingEnabled = it) },
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = NavyBlue)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Current Status & Room", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // 2. Status & Room Card
            InfoCard {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatusChip(TeachersStatus.Available, true)
                    StatusChip(TeachersStatus.InClass, false)
                    StatusChip(TeachersStatus.InMeeting, false)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(state.locationText, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.weight(1f))
                    Text("Office", color = NavyBlue, fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Who Can See My Location", fontWeight = FontWeight.Bold, fontSize = 16.sp)

            // 3. Radio Options List
            state.options.forEach { option ->
                VisibilityRadioOption(
                    option = option,
                    isSelected = state.selectedOptionId == option.id,
                    onClick = { state = state.copy(selectedOptionId = option.id) }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 4. Save Button
            Button(
                onClick = { /* Save logic */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text("Save Visibility", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(80.dp)) // Space for bottom nav
        }
    }
}

@Composable
fun BottomNavigationPill(currentTab: String, onTabClick: (String) -> Unit) {
    Surface(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(50.dp),
        color = Color.White,
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Directory Button
            Box(
                modifier = Modifier.weight(1f).fillMaxHeight().clickable { onTabClick("Directory") },
                contentAlignment = Alignment.Center
            ) {
                Text("Directory", color = Color.DarkGray, fontWeight = FontWeight.Medium)
            }

            // Vertical Divider
            Box(modifier = Modifier.width(1.dp).fillMaxHeight().background(Color.LightGray))

            // My Visibility Button (Active)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50.dp))
                    .background(NavyBlue)
                    .clickable { onTabClick("My Visibility") },
                contentAlignment = Alignment.Center
            ) {
                Text("My Visibility", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
