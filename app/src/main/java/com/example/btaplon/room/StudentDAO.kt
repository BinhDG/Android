
package com.example.btaplon.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: Student)

    // LẤY THÔNG TIN SINH VIÊN THEO USERNAME (MỚI)
    @Query("SELECT * FROM student_profile WHERE username = :username")
    fun getStudentProfileByUsername(username: String): Flow<Student?>
}