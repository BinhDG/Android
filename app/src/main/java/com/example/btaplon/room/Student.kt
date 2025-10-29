package com.example.btaplon.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.btaplon.R // Cần import R cho Avatar ID

@Entity(tableName = "student_profile")
data class Student(
    @PrimaryKey val studentId: String, // Mã sinh viên (Primary Key cho Hồ sơ)
    val username: String, // KHÓA NGOẠI: Liên kết với username trong bảng users
    val fullName: String, // Họ và tên
    val gender: String, // Giới tính
    val dateOfBirth: String, // Ngày sinh
    val studyStatus: String, // Trạng thái học: Đang học
    val citizenId: String, // CCCD/CMND
    val dateOfIssue: String, // Ngày cấp
    val placeOfIssue: String, // Nơi cấp: Hà Nội
    val phoneNumber: String, // Số điện thoại
    val email: String, // Email
    val trainingProgram: String, // Khóa ngành đào tạo
    val specialization: String, // Chuyên ngành
    val nationality: String, // Quốc tịch
    val ethnicity: String, // Dân tộc
    val religion: String, // Tôn giáo
    val permanentAddressProvince: String, // Tỉnh/Thành phố thường trú
    val permanentAddressWard: String, // Xã/Phường/Đặc khu thường trú
    val permanentAddressDetail: String, // Địa chỉ chi tiết
    val avatarResId: Int // Resource ID của ảnh đại diện
)