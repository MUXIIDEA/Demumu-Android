package com.bugmuxi.demumu.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.bugmuxi.demumu.data.dao.CheckInRecordDao
import com.bugmuxi.demumu.data.dao.UserInfoDao
import com.bugmuxi.demumu.data.entity.CheckInRecord
import com.bugmuxi.demumu.data.entity.UserInfo

@Database(
    entities = [UserInfo::class, CheckInRecord::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userInfoDao(): UserInfoDao
    abstract fun checkInRecordDao(): CheckInRecordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "alive_check_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

