package com.bugmuxi.demumu.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bugmuxi.demumu.data.entity.UserInfo

@Dao
interface UserInfoDao {
    @Query("SELECT * FROM user_info WHERE id = 1")
    suspend fun getUserInfo(): UserInfo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserInfo(userInfo: UserInfo)

    @Update
    suspend fun updateUserInfo(userInfo: UserInfo)

    @Query("SELECT COUNT(*) FROM user_info WHERE id = 1")
    suspend fun hasUserInfo(): Int
}

