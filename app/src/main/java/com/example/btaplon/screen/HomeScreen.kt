// [file: HomeScreen.kt] (ĐÃ SỬA: KHẮC PHỤC LỖI CÚ PHÁP TRÙNG LẶP modifier VÀ THIẾU DẤU ĐÓNG NGOẶC)
package com.example.btaplon.screen
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
// KHÔI PHỤC VÀ KHẮC PHỤC CÁC IMPORTS ICON CƠ BẢN (UNRESOLVED REFERENCE)
import androidx.compose.material.icons.filled.CalendarToday // SỬ DỤNG CHO LỊCH
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Logout // Thêm Logout icon
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.btaplon.R
import com.example.btaplon.ui.theme.PtitGradientEnd
import com.example.btaplon.ui.theme.PtitGradientStart
import com.example.btaplon.ui.theme.PtitLightGrey
import com.example.btaplon.ui.theme.PtitRed
import com.example.btaplon.ui.theme.TextPrimary
import com.example.btaplon.ui.theme.TextSecondary
import com.example.btaplon.ui.theme.CardBackground
import com.example.btaplon.ui.theme.DividerColor

import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import com.example.btaplon.viewmodel.LoginViewModel
import com.example.btaplon.room.User
import com.example.btaplon.screen.Profile
import com.example.btaplon.screen.Screen // THÊM IMPORT ENUM SCREEN
import com.example.btaplon.viewmodel.StudentViewModel
import com.example.btaplon.room.Student
// Định nghĩa các mục menu cho Drawer (FIX LỖI SELF REFERENCES)
sealed class DrawerItem(val route: String, val title: String, val icon: ImageVector, val isSubMenu: Boolean = false) {
    // MỤC CHÍNH (Sắp xếp và Icon theo ảnh)
    object Home : DrawerItem("HomeScreen", "Trang Chủ", Icons.Default.Home) // Home icon
    object News : DrawerItem("news", "Tin Tức", Icons.AutoMirrored.Filled.Chat) // Icon Chat (Giả định vì ảnh dùng icon tùy chỉnh)
    // SỬA ROUTE: Chỉ dùng route cơ bản (profile_screen)
    object Profile : DrawerItem(com.example.btaplon.screen.Profile.ROUTE, "Thông Tin Cá Nhân", Icons.Default.Person)
    object Schedule : DrawerItem("schedule", "Lịch", Icons.Default.CalendarToday) // THÊM MỤC LỊCH (Sử dụng CalendarToday icon)
    object CreditClass : DrawerItem("credit_class", "Lớp tín chỉ", Icons.Default.Description) // Icon Description (Giả định)
    object AdminClass : DrawerItem("admin_class", "Lớp hành chính", Icons.Default.Description) // Icon Description (Giả định)
    object Study : DrawerItem("study", "Học Tập", Icons.Default.School) // Icon School
    object Training : DrawerItem("training", "Rèn luyện", Icons.Default.FitnessCenter) // Icon FitnessCenter
    object Research : DrawerItem("research", "Nghiên cứu khoa học", Icons.Default.Science) // Icon Science
    object OneStopService : DrawerItem("one_stop_service", "Dịch vụ một cửa", Icons.Default.Storefront) // Icon Storefront
    object Library : DrawerItem("library", "Thư viện", Icons.Default.LibraryBooks) // Icon LibraryBooks
    object Finance : DrawerItem("finance", "Tài chính", Icons.Default.AttachMoney) // Icon AttachMoney
    object Feedback : DrawerItem("feedback", "Phản hồi", Icons.Default.Feedback) // Icon Feedback
    object Survey : DrawerItem("survey", "Khảo sát", Icons.Default.GridOn)
    object Contest : DrawerItem("contest", "Cuộc thi", Icons.Default.EmojiEvents)
    object Notifications : DrawerItem("notifications_drawer", "Thông báo", Icons.Default.Notifications)
    object Utilities : DrawerItem("utilities", "Tiện ích khác", Icons.Default.Widgets)
    object Logout : DrawerItem("logout", "Đăng xuất", Icons.Default.Logout)
    // Sub-items (Giữ nguyên)
    object StudyProgress : DrawerItem("study_progress", "Tiến trình học tập", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object RegisterForm : DrawerItem("register_form", "Phiếu đăng ký học phần", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object RegisterCredit : DrawerItem("register_credit", "Đăng ký tín chỉ", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object RegisterEdBook : DrawerItem("register_ed_book", "Đăng ký sách ED", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object RegisterDemand : DrawerItem("register_demand", "Đăng ký học tập theo nhu cầu", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object ExamSchedule : DrawerItem("exam_schedule", "Lịch thi", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object StudyResult : DrawerItem("study_result_sub", "Kết quả học tập", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object Certificate : DrawerItem("certificate", "Chứng chỉ, tốt nghiệp", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
    object StudyOther : DrawerItem("study_other", "Khác", Icons.AutoMirrored.Filled.KeyboardArrowRight, isSubMenu = true)
}

@Composable
fun HomeScreen(
    navController: NavController,
    loginViewModel: LoginViewModel = viewModel(),
    studentViewModel: StudentViewModel = viewModel() // THÊM STUDENT VIEWMODEL
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val currentUser by loginViewModel.currentUser.observeAsState()
    val studentProfile by studentViewModel.studentProfile.observeAsState() // THÊM STUDENT PROFILE

    // THÊM: Tự động load Student Profile khi currentUser thay đổi (Giữ lại dù không dùng trong ProfileScreen)
    LaunchedEffect(currentUser) {
        val username = currentUser?.username
        if (username != null) {
            studentViewModel.loadStudentProfile(username)
        }
    }


    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                currentUser = currentUser,
                studentProfile = studentProfile, // TRUYỀN STUDENT PROFILE
                onCloseDrawer = { scope.launch { drawerState.close() } },
                onItemClick = { item ->
                    scope.launch { drawerState.close() }

                    // SỬA LOGIC ĐIỀU HƯỚNG:
                    when (item) {
                        DrawerItem.Profile -> {
                            // Điều hướng trực tiếp đến route không tham số
                            navController.navigate(Profile.ROUTE) // SỬ DỤNG Profile.ROUTE MỚI
                        }
                        DrawerItem.Logout -> {
                            // Xử lý Logout: Quay lại màn hình Login và reset trạng thái
                            loginViewModel.resetAuth()
                            navController.navigate(Screen.LOGIN.route) {
                                popUpTo(Screen.HOME.route) { inclusive = true }
                            }
                        }
                        else -> {
                            // Đối với các mục khác, dùng route đã định nghĩa trong DrawerItem
                            navController.navigate(item.route)
                        }
                    }
                }
            )
        },
        gesturesEnabled = true
    ) {
        Scaffold(
            topBar = { TopAppBarContent(onMenuClick = {
                scope.launch { drawerState.open() } // Gọi hàm mở Drawer
            }) },
        ) { paddingValues ->
            // Nội dung chính của màn hình Home
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(PtitLightGrey)
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                // 1. Thẻ Chào mừng (Greeting)
                GreetingSection()
                Spacer(modifier = Modifier.height(16.dp))
                // 2. Thẻ Thông báo (Notification)
                NotificationCard()

                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

// ... (Các hàm DrawerContent, DrawerItemRow, TopAppBarContent, GreetingSection, NotificationCard GIỮ NGUYÊN)

@Composable
fun DrawerContent(
    currentUser: User?,
    studentProfile: Student?, // THAM SỐ KHÔNG CÒN ĐƯỢC DÙNG, NHƯNG VẪN GIỮ ĐỂ NGĂN COMPILER WARNING
    onCloseDrawer: () -> Unit,
    onItemClick: (DrawerItem) -> Unit
) {
    // Trạng thái mở/đóng của SubMenu Học Tập (SỬA: Đặt mặc định là false để thu gọn khi mở lần đầu)
    var isStudySubMenuOpen by remember { mutableStateOf(false) }
    // THÊM: Trạng thái mở/đóng cho các mục có dropdown
    var isTrainingExpanded by remember { mutableStateOf(false) } // Rèn luyện
    var isResearchExpanded by remember { mutableStateOf(false) } // Nghiên cứu khoa học
    var isOneStopServiceExpanded by remember { mutableStateOf(false) } // Dịch vụ một cửa
    var isLibraryExpanded by remember { mutableStateOf(false) } // Thư viện
    var isFinanceExpanded by remember { mutableStateOf(false) } // Tài chính
    var isUtilitiesSubMenuOpen by remember { mutableStateOf(false) } // Tiện ích khác

    // Các mục chính DASHBOARD & HỌC TẬP (SẮP XẾP THEO ẢNH MỚI)
    val dashboardItems = listOf(
        DrawerItem.Home,
        DrawerItem.News,
        DrawerItem.Profile,
        DrawerItem.Schedule, // THÊM MỤC LỊCH
        DrawerItem.CreditClass,
        DrawerItem.AdminClass,
        DrawerItem.Study,
    )

    // Các mục KHÁC
    val expandableOtherItems = listOf(
        DrawerItem.Training, // Rèn luyện
        DrawerItem.Research, // Nghiên cứu khoa học
        DrawerItem.OneStopService,
        DrawerItem.Library,
        DrawerItem.Finance,
        DrawerItem.Feedback,
        DrawerItem.Survey,
        DrawerItem.Contest,
        DrawerItem.Notifications,
        DrawerItem.Utilities,
        DrawerItem.Logout // Thêm nút Logout vào cuối danh sách
    )

    // Mục được chọn hiện tại (Đặt Trang Chủ là mục được chọn)
    val selectedItem = DrawerItem.Home // Giữ Trang Chủ được highlight

    ModalDrawerSheet(
        modifier = Modifier
            .width(300.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Thêm khoảng cách đệm trên cùng thay cho DrawerHeader đã bị loại bỏ
        Spacer(modifier = Modifier.height(30.dp))

        // Tiêu đề "DASHBOARD & HỌC TẬP"
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp).fillMaxWidth()
        ) {
            Text(
                text = "DASHBOARD & HỌC TẬP",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(16.dp)) // Khoảng cách giữa tiêu đề và mục đầu tiên
        }

        // DANH SÁCH CÁC MỤC CHÍNH (DASHBOARD & HỌC TẬP)
        dashboardItems.forEach { item ->
            // Logic xử lý khi click vào mục "Học Tập"
            if (item == DrawerItem.Study) {
                DrawerItemRow(
                    item = item,
                    selected = item == selectedItem, // Highlight Trang Chủ
                    onClick = {
                        isStudySubMenuOpen = !isStudySubMenuOpen // Đảo trạng thái
                    },
                    isExpandable = true, // Đánh dấu là mục có thể mở rộng
                    isExpanded = isStudySubMenuOpen // Truyền trạng thái hiện tại
                )
            } else {
                DrawerItemRow(
                    item = item,
                    selected = item == selectedItem, // Highlight Trang Chủ
                    onClick = { onItemClick(item) }
                )
            }
            // Hiển thị sub-items chỉ khi là mục Học Tập VÀ đang mở
            // Giữ lại logic hiển thị sub-items ẩn (nếu có trong code gốc)
            if (item == DrawerItem.Study && isStudySubMenuOpen) {
                // (Chèn logic hiển thị studySubItems nếu cần, hiện tại đang bỏ qua để đơn giản hóa)
                // Tuy nhiên, để đảm bảo code hoạt động đúng, ta phải chèn lại logic của sub-items
                // Sub-items (CẬP NHẬT ĐẦY ĐỦ)
                val studySubItems = listOf(
                    DrawerItem.StudyProgress,
                    DrawerItem.RegisterForm,
                    DrawerItem.RegisterCredit,
                    DrawerItem.RegisterEdBook,
                    DrawerItem.RegisterDemand,
                    DrawerItem.ExamSchedule,
                    DrawerItem.StudyResult,
                    DrawerItem.Certificate,
                    DrawerItem.StudyOther
                )
                studySubItems.forEach { subItem ->
                    // Logic mở rộng cho "Chứng chỉ, tốt nghiệp" và "Khác"
                    val isExpandableSub = subItem in listOf(DrawerItem.Certificate, DrawerItem.StudyOther)
                    val isExpandedSub = when(subItem) {
                        // Cần trạng thái mở/đóng cho sub-item của sub-item (nếu có)
                        else -> false
                    }

                    DrawerItemRow(
                        item = subItem,
                        selected = false,
                        onClick = { onItemClick(subItem) }, // Giả định không có sub-sub menu phức tạp
                        isSubMenu = true,
                        isExpandable = isExpandableSub,
                        isExpanded = isExpandedSub
                    )
                }
            }
        }


        // TIÊU ĐỀ KHÁC VÀ CÁC MỤC LIÊN QUAN
        Spacer(modifier = Modifier.height(16.dp)) // Tạo khoảng cách trước phần "KHÁC"
        HorizontalDivider(color = DividerColor) // Thêm đường kẻ

        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp).fillMaxWidth()
        ) {
            Text(
                text = "KHÁC",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        // DANH SÁCH CÁC MỤC (KHÁC) BAO GỒM RÈN LUYỆN, NGHIÊN CỨU, DỊCH VỤ...
        expandableOtherItems.forEach { item ->
            // Ngoại trừ Logout (mục cuối) ra thì các mục kia đều có thể là expandable
            val isExpandable = item in listOf(DrawerItem.Training, DrawerItem.Research, DrawerItem.OneStopService, DrawerItem.Library, DrawerItem.Finance, DrawerItem.Utilities)
            val isExpanded = when(item) {
                DrawerItem.Training -> isTrainingExpanded
                DrawerItem.Research -> isResearchExpanded
                DrawerItem.OneStopService -> isOneStopServiceExpanded
                DrawerItem.Library -> isLibraryExpanded
                DrawerItem.Finance -> isFinanceExpanded
                DrawerItem.Utilities -> isUtilitiesSubMenuOpen
                else -> false
            }

            DrawerItemRow(
                item = item,
                selected = false,
                onClick = {
                    when(item) {
                        DrawerItem.Training -> isTrainingExpanded = !isTrainingExpanded
                        DrawerItem.Research -> isResearchExpanded = !isResearchExpanded
                        DrawerItem.OneStopService -> isOneStopServiceExpanded = !isOneStopServiceExpanded
                        DrawerItem.Library -> isLibraryExpanded = !isLibraryExpanded
                        DrawerItem.Finance -> isFinanceExpanded = !isFinanceExpanded
                        DrawerItem.Utilities -> isUtilitiesSubMenuOpen = !isUtilitiesSubMenuOpen
                        else -> onItemClick(item)
                    }
                },
                isExpandable = isExpandable,
                isExpanded = isExpanded
            )
        }
    }
}

// ... (Hàm DrawerHeader, DrawerItemRow, TopAppBarContent, GreetingSection, NotificationCard GIỮ NGUYÊN)

@Composable
fun DrawerHeader(currentUser: User?, studentProfile: Student?) {
    // HÀM NÀY ĐÃ BỊ LOẠI BỎ KHỎI DrawerContent NHƯNG VẪN GIỮ ĐỊNH NGHĨA ĐỂ TRÁNH LỖI REFERENCES NẾU CÓ.
    // Nếu bạn muốn xóa hoàn toàn, bạn cần đảm bảo nó không được gọi ở bất kỳ đâu khác.
    // Hiện tại: Chỉ giữ định nghĩa cũ, nhưng không gọi nó trong DrawerContent.
    Column(modifier = Modifier.padding(16.dp)) {
        // Avatar
        Image(
            // FIX LỖI: Lấy avatarResId từ studentProfile (Dòng 385 đã được sửa)
            painter = painterResource(id = studentProfile?.avatarResId ?: R.drawable.ic_avatar),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            // FIX LỖI: Lấy fullName từ studentProfile (Dòng 393 đã được sửa)
            text = studentProfile?.fullName ?: "Sinh viên", // Hiển thị tên
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            // Hiển thị Mã SV (studentId nếu có, hoặc username nếu không)
            text = studentProfile?.studentId ?: currentUser?.username ?: "Mã SV",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Composable
fun DrawerItemRow(
    item: DrawerItem,
    selected: Boolean,
    onClick: () -> Unit,
    isSubMenu: Boolean = false,
    isExpandable: Boolean = false, // Tham số mới
    isExpanded: Boolean = false // Tham số mới
) {
    val backgroundColor = if (selected) PtitRed.copy(alpha = 0.1f) else Color.Transparent
    val textColor = if (selected) PtitRed else TextPrimary
    // Icon chính dùng màu đỏ nếu được chọn, màu xám nếu không
    val iconColor = if (selected) PtitRed else TextSecondary

    // Padding cho mục con
    val paddingStart = if (isSubMenu) 40.dp else 16.dp

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .height(48.dp)
            .background(backgroundColor, shape = if(selected) RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp) else RoundedCornerShape(0.dp)) // Thêm bo góc nếu được chọn
            .padding(start = paddingStart, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // KHÔI PHỤC Icon DÙNG ImageVector

        // Chỉ hiển thị icon mũi tên phải nếu là SubMenu VÀ KHÔNG có khả năng mở rộng (như Tiến trình học tập, Đăng ký tín chỉ,...)
        if (isSubMenu && !isExpandable) {
            // Khi không được chọn, dùng màu xám cho icon để khớp với text
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = item.title,
                tint = if (selected) iconColor else TextSecondary,
                modifier = Modifier.size(20.dp)
            )
        }
        // Nếu không phải là SubMenu (là mục chính) HOẶC là SubMenu nhưng có thể mở rộng (như Chứng chỉ, tốt nghiệp)
        else if (!isSubMenu || (isSubMenu && isExpandable)) {
            // Nếu là mục chính, dùng item.icon (Home, News, Study,...)
            // Nếu là sub-item có thể mở rộng (Chứng chỉ, tốt nghiệp, Khác), không hiển thị icon ở đây.
            if (!isSubMenu) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Text và Mũi tên mở rộng nằm trong Row có weight để đẩy Mũi tên sang phải
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyLarge,
                color = textColor,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
            )

            // Icon Mở Rộng/Thu Gọn (Hiển thị nếu isExpandable là true)
            if (isExpandable) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (isExpanded) "Thu gọn" else "Mở rộng",
                    tint = TextSecondary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}


// =========================================================================
// CÁC HÀM UI CỦA MÀN HÌNH CHÍNH (Giữ nguyên)
// =========================================================================

// TopAppBarContent vẫn dùng Drawables để giống ảnh mẫu
@Composable
fun TopAppBarContent(onMenuClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            // ÁP DỤNG PADDING CHO NỘI DUNG DƯỚI STATUS BAR
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)) // ĐÃ SỬA
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Icon Menu và Logo
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onMenuClick) {
                // Dùng ic_menu drawable
                Image(
                    painter = painterResource(id = R.drawable.ic_menu),
                    contentDescription = "Menu",
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            // Logo PTIT
            Image(
                painter = painterResource(id = R.drawable.ptit_logo),
                contentDescription = "PTIT Logo",
                modifier = Modifier.size(40.dp)
            )
        }

        // Icons Thông báo và Avatar
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.padding(end = 8.dp)) {
                IconButton(onClick = { /* TODO: Xử lý khi nhấn thông báo */ }) {
                    // Dùng ic_bell drawable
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
                        .background(PtitRed, shape = CircleShape)
                        .align(Alignment.TopEnd)
                        .offset(x = (-4).dp, y = 4.dp)
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }

            // Avatar
            Image(
                painter = painterResource(id = R.drawable.ic_avatar),
                contentDescription = "User Avatar",
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable { /* TODO: Xử lý khi nhấn avatar */ }
            )
        }
    }
}

// GreetingSection vẫn dùng Drawable ic_hand_wave
@Composable
fun GreetingSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(PtitGradientStart, PtitGradientEnd)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Icon vẫy tay
                Image(
                    painter = painterResource(id = R.drawable.ic_hand_wave),
                    contentDescription = "Hand wave",
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Xin chào,",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "mừng bạn quay lại",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                }
            }
        }
    }
}

// NotificationCard vẫn dùng drawable navigation arrows
@Composable
fun NotificationCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Thông báo (Thêm nút điều hướng < >)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Thông báo",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Row {
                    // Mũi tên trái
                    Image(
                        painter = painterResource(id = R.drawable.ic_left_arrow_grey),
                        contentDescription = "Previous Notification",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { /* TODO */ }
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    // Mũi tên phải
                    Image(
                        painter = painterResource(id = R.drawable.ic_right_arrow_grey),
                        contentDescription = "Next Notification",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { /* TODO */ }
                    )
                }
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = DividerColor)

            // Nội dung thông báo
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Kế hoạch thi Chuẩn đầu ra Tiếng Anh Đợt 2 năm 2025",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Text(
                        text = "24/10/2025",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                // Nút "Mới"
                Text(
                    text = "Mới",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    // SỬA LỖI CÚ PHÁP: Xóa dòng modifier trùng lặp
                    modifier = Modifier
                        .background(PtitRed, shape = RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}