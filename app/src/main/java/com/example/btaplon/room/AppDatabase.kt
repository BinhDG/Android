
package com.example.btaplon.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.btaplon.room.UserDao
import com.example.btaplon.room.User
import com.example.btaplon.room.Student // THÊM IMPORT STUDENT
import com.example.btaplon.room.StudentDao // THÊM IMPORT STUDENTDAO

// SỬA: Tăng VERSION lên 2 và THÊM STUDENT::CLASS
@Database(entities = [User::class, Student::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun studentDao(): StudentDao // THÊM StudentDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_db"
                )
                    // BẮT BUỘC: Dùng fallbackToDestructiveMigration khi thay đổi schema lớn
                    .fallbackToDestructiveMigration()
                    .build()
                instance = db
                db
            }
        }
    }
}