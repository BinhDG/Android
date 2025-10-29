// [file: StudentViewModel.kt] (ĐÃ SỬA)
package com.example.btaplon.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.switchMap // Cần thiết cho switchMap
import com.example.btaplon.room.AppDatabase
import com.example.btaplon.room.Student
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val studentDao = AppDatabase.getDatabase(application).studentDao()

    // 1. MutableLiveData để chứa username của người dùng đang xem hồ sơ
    private val _currentUsername = MutableLiveData<String>()

    // 2. LiveData chứa thông tin hồ sơ sinh viên, tự động cập nhật khi username thay đổi
    val studentProfile: LiveData<Student?> = _currentUsername.switchMap { username ->
        // Gọi hàm DAO mới để lấy hồ sơ theo username (từ StudentDao đã sửa)
        studentDao.getStudentProfileByUsername(username).asLiveData()
    }

    // XÓA init {} và addDemoStudentProfile() cũ.

    // 3. Hàm công khai để load hồ sơ khi username được cung cấp từ ProfileScreen
    fun loadStudentProfile(username: String) {
        // Chỉ cập nhật giá trị nếu nó khác với giá trị hiện tại
        if (_currentUsername.value != username) {
            _currentUsername.value = username
        }
    }
}