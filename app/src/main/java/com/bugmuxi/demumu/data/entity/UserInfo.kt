package com.bugmuxi.demumu.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_info")
data class UserInfo(
    @PrimaryKey
    val id: Int = 1,
    val name: String,
    val emergencyContacts: List<String> // 存储为JSON字符串
)

