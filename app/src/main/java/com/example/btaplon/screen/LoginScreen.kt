// [file: LoginScreen.kt] (ĐÃ KIỂM TRA LẠI - KHÔNG CẦN THAY ĐỔI THÊM)
package com.example.btaplon.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavController
import com.example.btaplon.viewmodel.LoginViewModel
import com.example.btaplon.screen.Screen
import com.example.btaplon.room.User // Import cần thiết cho currentUser
import androidx.compose.runtime.State // THÊM IMPORT CẦN THIẾT CÓ THỂ GÂY LỖI


@Composable
fun LoginScreen(navController: NavController) {

    val loginViewModel: LoginViewModel = viewModel()

    // SỬA LỖI: Gọi đúng tên hàm mới là addDemoUserAndProfiles()
    LaunchedEffect(Unit) { loginViewModel.addDemoUserAndProfiles() }

    // KHÔI PHỤC DELEGATE 'by' để biến được nhận dạng trong LaunchedEffect
    val isAuthenticated by loginViewModel.isAuthenticated.observeAsState()

    // Thêm currentUser vào phạm vi để truy cập giá trị của nó
    val currentUser by loginViewModel.currentUser.observeAsState()


    // Giữ nguyên logic điều hướng
    LaunchedEffect(isAuthenticated) {
        when (isAuthenticated) {
            true -> {
                // Lỗi 'currentUser' được khắc phục vì nó là property của loginViewModel
                val username = currentUser?.username ?: "admin"

                navController.navigate(Screen.HOME.route) {
                    // Xóa stack để không thể quay lại màn hình Login
                    popUpTo(Screen.LOGIN.route) { inclusive = true }
                }
            }
            false -> { /* Đăng nhập thất bại, đã xử lý trong LoginForm */ }
            else -> {}
        }
    }

    // Gọi composable LoginForm đã được cải tiến
    LoginForm(loginViewModel)
}

// Giữa nguyên LoginForm nhưng cải thiện giao diện
@Composable
fun LoginForm(loginViewModel: LoginViewModel) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Sử dụng Scaffold để có cấu trúc màn hình chuẩn
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        // Đặt màu nền của màn hình là màu phụ trợ để tạo sự tương phản nhẹ
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) { paddingValues ->

        // Box để căn giữa toàn bộ nội dung
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            // Surface để tạo một "thẻ" (card) nâng cao cho form
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.9f) // Chiếm 90% chiều rộng
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp), // Góc bo tròn hiện đại
                color = MaterialTheme.colorScheme.surface, // Màu nền thẻ
                tonalElevation = 4.dp // Tạo đổ bóng nhẹ, hiệu ứng Material 3
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp), // Padding bên trong thẻ
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Tiêu đề nổi bật
                    Text(
                        text = "Đăng Nhập",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary, // Màu chủ đạo
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    // Trường Username
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Tên đăng nhập") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Username Icon") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Trường Password
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Mật khẩu") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password Icon") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    // Nút Đăng nhập
                    Button(
                        onClick = { loginViewModel.login(username, password) },
                        enabled = username.isNotBlank() && password.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp), // Chiều cao nút lớn hơn để dễ bấm
                        shape = RoundedCornerShape(12.dp) // Góc bo tròn cho nút
                    ) {
                        Text(
                            "ĐĂNG NHẬP",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    // Hiển thị thông báo lỗi
                    // KHẮC PHỤC LỖI: DÒNG 142 (NẾU DÒNG 35 KHÔNG PHẢI LÀ NGUYÊN NHÂN)
                    val isAuthenticated by loginViewModel.isAuthenticated.observeAsState()
                    if (isAuthenticated == false) {
                        Text(
                            "Đăng nhập thất bại. Vui lòng kiểm tra lại!",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }

                    // Thêm tùy chọn khác (ví dụ: Quên mật khẩu)
                    TextButton(
                        onClick = { /* TODO: Xử lý quên mật khẩu */ },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("Quên mật khẩu?")
                    }
                }
            }
        }
    }
}