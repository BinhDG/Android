
package com.example.btaplon.viewmodel

import android.app.Application
// THÊM CÁC IMPORTS CẦN THIẾT
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.btaplon.room.AppDatabase
import com.example.btaplon.room.User
import com.example.btaplon.room.Student // CẦN IMPORT STUDENT
import kotlinx.coroutines.launch
import com.example.btaplon.R // Cần import R cho Avatar ID

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val studentDao = AppDatabase.getDatabase(application).studentDao() // KHỞI TẠO STUDENT DAO

    // THÊM: LiveData để quan sát trạng thái đăng nhập
    private val _isAuthenticated = MutableLiveData<Boolean?>(null)
    val isAuthenticated: LiveData<Boolean?> = _isAuthenticated

    // THÊM: LiveData để lưu thông tin người dùng đã đăng nhập thành công
    private val _currentUser = MutableLiveData<User?>(null)
    val currentUser: LiveData<User?> = _currentUser

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val user = userDao.login(username, password)
            _isAuthenticated.postValue(user != null)

            // Nếu đăng nhập thành công, lưu thông tin User
            if (user != null) {
                _currentUser.postValue(user)
            }
        }
    }

    // HÀM KHỞI TẠO USER VÀ STUDENT PROFILE DEMO (MỚI - SỬA LỖI THAM SỐ)
    fun addDemoUserAndProfiles() {
        viewModelScope.launch {
            // USER 1: admin/123 -> Hồ sơ Đỗ Giang Bình
            if (userDao.login("admin", "123") == null) {
                userDao.insertUser(User("admin", "123"))
                studentDao.insertStudent(
                    Student(
                        studentId = "B22DCPT023",
                        username = "admin", // LIÊN KẾT
                        fullName = "Đỗ Giang Bình",
                        gender = "Nam",
                        dateOfBirth = "06/10/2004", // THAM SỐ ĐÃ THÊM
                        studyStatus = "Đang học", // THAM SỐ ĐÃ THÊM
                        citizenId = "001204010565", // THAM SỐ ĐÃ THÊM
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
                        permanentAddressDetail = "Thôn Thiết Ứng",
                        avatarResId = R.drawable.ic_avatar // Giả định R.drawable.ic_avatar tồn tại
                    )
                )
            }
            // USER 2: user/456 -> Hồ sơ Lê Văn An (thêm để đảm bảo dữ liệu demo đầy đủ)
            if (userDao.login("user", "456") == null) {
                userDao.insertUser(User("user", "456"))
                studentDao.insertStudent(
                    Student(
                        studentId = "B22DCPT099",
                        username = "user", // LIÊN KẾT
                        fullName = "Lê Văn An",
                        gender = "Nữ",
                        dateOfBirth = "15/05/2003",
                        studyStatus = "Đang học",
                        citizenId = "001203051234",
                        dateOfIssue = "10/06/2020",
                        placeOfIssue = "Hồ Chí Minh",
                        phoneNumber = "0987 654 321",
                        email = "anlv.b22pt099@stu.ptit.edu.vn",
                        trainingProgram = "D22CQ - Công nghệ thông tin",
                        specialization = "An toàn thông tin",
                        nationality = "Việt Nam",
                        ethnicity = "Tày",
                        religion = "Thiên Chúa giáo",
                        permanentAddressProvince = "Thành phố Hồ Chí Minh",
                        permanentAddressWard = "Phường 1",
                        permanentAddressDetail = "Số 123 Đường ABC",
                        avatarResId = R.drawable.ic_avatar
                    )
                )
            }
        }
    }

    // Hàm reset trạng thái
    fun resetAuth() {
        _isAuthenticated.value = null
        _currentUser.value = null
    }
}