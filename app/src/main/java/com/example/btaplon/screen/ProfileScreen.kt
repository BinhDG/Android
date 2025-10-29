// [file: ProfileScreen.kt] (ĐÃ SỬA: THÊM windowInsetsPadding VÀO ProfileTopAppBar)
package com.example.btaplon.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
// THÊM IMPORTS CẦN THIẾT CHO WindowInsets
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.windowInsetsPadding

import com.example.btaplon.R
// Sử dụng một Data Class đơn giản hóa để tránh phụ thuộc vào Room Student
data class ProfileData(
    val studentId: String, val fullName: String, val gender: String, val dateOfBirth: String,
    val studyStatus: String, val citizenId: String, val dateOfIssue: String, val placeOfIssue: String,
    val phoneNumber: String, val email: String, val trainingProgram: String, val specialization: String,
    val nationality: String, val ethnicity: String, val religion: String, val permanentAddressProvince: String,
    val permanentAddressWard: String, val permanentAddressDetail: String
)

// Route cho màn hình này
object Profile {
    const val ROUTE = "profile_screen"
}

// Dữ liệu giả lập
val mockStudentProfile = ProfileData(
    studentId = "B22DCPT023",
    fullName = "Đỗ Giang Bình",
    gender = "Nam",
    dateOfBirth = "06/10/2004",
    studyStatus = "Đang học",
    citizenId = "001204010565",
    dateOfIssue = "20/07/2021",
    placeOfIssue = "Hà Nội",
    phoneNumber = "0923 080 747",
    email = "binhdg.b22pt023@stu.ptit.edu.vn",
    trainingProgram = "D22CQ - Công nghệ đa phương tiện",
    specialization = "Phát triển ứng dụng đa PT",
    nationality = "Việt Nam",
    ethnicity = "Kinh",
    religion = "Không",
    permanentAddressProvince = "Thành phố Hà Nội",
    permanentAddressWard = "Xã Vân Hà",
    permanentAddressDetail = "Thôn Thiết Ứng"
)

@Composable
fun ProfileScreen(
    navController: NavController
) {
    val profile = mockStudentProfile

    Scaffold(
        topBar = { ProfileTopAppBar(navController = navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF0F0F5)) // Màu PtitLightGrey đơn giản
                .padding(paddingValues)
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                ProfileContent(profile = profile)
            }
        }
    }
}

@Composable
fun ProfileTopAppBar(navController: NavController) {
    // Top Bar tùy chỉnh
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            // THÊM windowInsetsPadding ĐỂ TRÁNH TRÙNG VỚI STATUS BAR
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Icon Menu và Logo (Left side)
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Sửa: Dùng popBackStack để quay lại Home
            IconButton(onClick = { navController.popBackStack() }) {
                Image(
                    painter = painterResource(id = R.drawable.ic_menu),
                    contentDescription = "Menu",
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Image(
                painter = painterResource(id = R.drawable.ptit_logo),
                contentDescription = "PTIT Logo",
                modifier = Modifier.size(40.dp)
            )
        }
        // Icons (Right side)
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Icon Grid/Apps
            IconButton(onClick = { /* TODO: Grid/Apps */ }) {
                Image(
                    painter = painterResource(id = R.drawable.ic_apps_grid),
                    contentDescription = "Apps Grid",
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            // Icon Notification
            Box(modifier = Modifier.padding(end = 8.dp)) {
                IconButton(onClick = { /* TODO: Notification */ }) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_bell),
                        contentDescription = "Notifications",
                        modifier = Modifier.size(24.dp)
                    )
                }
                // Số thông báo (99+)
                Text(
                    text = "99+",
                    color = Color.White,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .background(Color(0xFFD32F2F), shape = CircleShape) // Màu PtitRed đơn giản
                        .align(Alignment.TopEnd)
                        .offset(x = (-4).dp, y = 4.dp)
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_avatar),
                contentDescription = "User Avatar",
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
            )
        }
    }
}
// ... (Các hàm ProfileContent, ProfileAlert, ProfileActionButtons, ProfileSectionHeader, ProfileDetail giữ nguyên)
@Composable
fun ProfileContent(profile: ProfileData) {
    // ... (Code ProfileContent giữ nguyên)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), // CardBackground đơn giản
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Thông tin cá nhân",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.Black // TextPrimary đơn giản
            )
            Spacer(modifier = Modifier.height(16.dp))
            ProfileAlert()
            Spacer(modifier = Modifier.height(16.dp))
            ProfileActionButtons()
            Spacer(modifier = Modifier.height(24.dp))
            ProfileSectionHeader()
            Spacer(modifier = Modifier.height(16.dp))

            // Chi tiết Profile
            ProfileDetail(label = "1. Mã sinh viên", value = profile.studentId)
            ProfileDetail(label = "2. Họ và tên", value = profile.fullName)
            ProfileDetail(label = "3. Giới tính", value = profile.gender)
            ProfileDetail(label = "4. Ngày sinh", value = profile.dateOfBirth)
            ProfileDetail(
                label = "5. Trạng thái học",
                value = profile.studyStatus,
                isStatus = true,
                statusValue = profile.studyStatus
            )
            ProfileDetail(label = "6. CCCD/CMND", value = profile.citizenId)
            Text(
                text = "ngày cấp: ${profile.dateOfIssue}, nơi cấp: ${profile.placeOfIssue}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp, top = 2.dp, bottom = 8.dp)
            )

            ProfileDetail(label = "7. Số điện thoại", value = profile.phoneNumber)
            ProfileDetail(label = "8. Email", value = profile.email)

            ProfileDetail(
                label = "9. Khóa ngành đào tạo",
                value = profile.trainingProgram,
                isStatus = true,
                statusValue = "Đang học"
            )
            Text(
                text = "(Chuyên ngành: ${profile.specialization})",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp, top = 2.dp, bottom = 8.dp)
            )

            ProfileDetail(label = "10. Quốc tịch", value = profile.nationality)
            ProfileDetail(label = "11. Dân tộc", value = profile.ethnicity)
            ProfileDetail(label = "12. Tôn giáo", value = profile.religion)

            ProfileDetail(label = "13. Địa chỉ thường trú", value = "")
            Text(
                text = "Tỉnh/Thành phố: ${profile.permanentAddressProvince}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp)
            )
            Text(
                text = "Xã/Phường/Đặc khu: ${profile.permanentAddressWard}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp)
            )
            Text(
                text = "Địa chỉ: ${profile.permanentAddressDetail}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp, bottom = 16.dp)
            )
        }
    }
}

@Composable
fun ProfileAlert() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)) // PtitRed.copy(alpha = 0.1f) đơn giản
    ) {
        Text(
            text = "Đợt cập nhật hồ sơ \"Đợt cập nhật hồ sơ\" từ ngày 01/11/2024 đến ngày 31/01/2026",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = Color(0xFFD32F2F), // PtitRed đơn giản
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Composable
fun ProfileActionButtons() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = { /* TODO: Xử lý Cập nhật hồ sơ */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
            shape = RoundedCornerShape(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Icon(Icons.Default.Create, contentDescription = "Cập nhật", modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Cập nhật hồ sơ")
        }
        Spacer(modifier = Modifier.width(16.dp))
        IconButton(onClick = { /* TODO: Xử lý Danh sách */ }) {
            Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Danh sách", tint = Color.Black)
        }
        IconButton(onClick = { /* TODO: Xử lý Tra cứu */ }) {
            Icon(Icons.Default.Search, contentDescription = "Tra cứu", tint = Color.Black)
        }
    }
}

@Composable
fun ProfileSectionHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "SƠ YẾU LÝ LỊCH",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD32F2F)
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray)
        Image(
            painter = painterResource(id = R.drawable.ic_avatar),
            contentDescription = "User Avatar",
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
        )
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun ProfileDetail(label: String, value: String, isStatus: Boolean = false, statusValue: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Black,
            fontWeight = FontWeight.Normal
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Black
        )
        if (isStatus && statusValue != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = statusValue,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF1E88E5),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}