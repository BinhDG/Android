// [file: ScreenNavigation.kt] (ĐÃ SỬA: DÙNG Profile.ROUTE và BỎ navArgument)
package com.example.btaplon.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
// THÊM IMPORT THIẾU
import com.example.btaplon.screen.LoginScreen
import com.example.btaplon.screen.HomeScreen
import com.example.btaplon.screen.ProfileScreen
import com.example.btaplon.screen.Profile // Cần import Profile object

// TẠO HÀM PLACEHOLDER ĐỂ NGĂN CRASH KHI BẤM VÀO CÁC MỤC KHÁC
@OptIn(ExperimentalMaterial3Api::class) // FIX: Thêm OptIn cho TopAppBar
@Composable
fun PlaceholderScreen(title: String, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Màn hình $title đang được phát triển.", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("Quay lại")
            }
        }
    }
}


enum class Screen(val route: String) {
    LOGIN("Login"),
    HOME("HomeScreen"),
    PROFILE("ProfileScreen") // VẪN DÙNG CHUNG TÊN ROUTE CƠ BẢN
}

@Composable
fun ScreenNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LOGIN.route
    ) {
        composable(Screen.LOGIN.route) { LoginScreen(navController) }

        // Màn hình Home (Route: HomeScreen)
        composable(Screen.HOME.route) { HomeScreen(navController) }

        // Màn hình Profile (Route: PROFILE_ROUTE)
        composable(
            route = Profile.ROUTE // ĐÃ SỬA TÊN CONSTANT
        ) {
            // KHÔNG CẦN TRÍCH XUẤT THAM SỐ
            ProfileScreen(navController = navController)
        }

        // THÊM TẤT CẢ CÁC ROUTE CÒN THIẾU ĐỂ NGĂN CRASH VÀ HIỂN THỊ PLACEHOLDER
        composable("news") { PlaceholderScreen("Tin Tức", navController) }
        composable("schedule") { PlaceholderScreen("Lịch", navController) }
        composable("credit_class") { PlaceholderScreen("Lớp tín chỉ", navController) }
        composable("admin_class") { PlaceholderScreen("Lớp hành chính", navController) }
        composable("study") { PlaceholderScreen("Học Tập", navController) }
        composable("training") { PlaceholderScreen("Rèn luyện", navController) }
        composable("research") { PlaceholderScreen("Nghiên cứu khoa học", navController) }
        composable("one_stop_service") { PlaceholderScreen("Dịch vụ một cửa", navController) }
        composable("library") { PlaceholderScreen("Thư viện", navController) }
        composable("finance") { PlaceholderScreen("Tài chính", navController) }
        composable("feedback") { PlaceholderScreen("Phản hồi", navController) }
        composable("survey") { PlaceholderScreen("Khảo sát", navController) }
        composable("contest") { PlaceholderScreen("Cuộc thi", navController) }
        composable("notifications_drawer") { PlaceholderScreen("Thông báo (Menu)", navController) }
        composable("utilities") { PlaceholderScreen("Tiện ích khác", navController) }
        composable("study_progress") { PlaceholderScreen("Tiến trình học tập", navController) }
        composable("register_form") { PlaceholderScreen("Phiếu đăng ký học phần", navController) }
        composable("register_credit") { PlaceholderScreen("Đăng ký tín chỉ", navController) }
        composable("register_ed_book") { PlaceholderScreen("Đăng ký sách ED", navController) }
        composable("register_demand") { PlaceholderScreen("Đăng ký học tập theo nhu cầu", navController) }
        composable("exam_schedule") { PlaceholderScreen("Lịch thi", navController) }
        composable("study_result_sub") { PlaceholderScreen("Kết quả học tập", navController) }
        composable("certificate") { PlaceholderScreen("Chứng chỉ, tốt nghiệp", navController) }
        composable("study_other") { PlaceholderScreen("Khác (Học Tập)", navController) }
        composable("logout") { PlaceholderScreen("Đăng xuất", navController) }
    }
}