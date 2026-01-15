package com.bugmuxi.demumu.data.repository

import com.bugmuxi.demumu.data.dao.CheckInRecordDao
import com.bugmuxi.demumu.data.dao.UserInfoDao
import com.bugmuxi.demumu.data.entity.CheckInRecord
import com.bugmuxi.demumu.data.entity.UserInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UserRepository(
    private val userInfoDao: UserInfoDao,
    private val checkInRecordDao: CheckInRecordDao
) {
    suspend fun getUserInfo(): UserInfo? = userInfoDao.getUserInfo()

    suspend fun hasUserInfo(): Boolean = userInfoDao.hasUserInfo() > 0

    suspend fun saveUserInfo(name: String, emergencyContacts: List<String>) {
        val userInfo = UserInfo(
            id = 1,
            name = name,
            emergencyContacts = emergencyContacts
        )
        userInfoDao.insertUserInfo(userInfo)
    }

    suspend fun updateUserInfo(name: String, emergencyContacts: List<String>) {
        val userInfo = UserInfo(
            id = 1,
            name = name,
            emergencyContacts = emergencyContacts
        )
        userInfoDao.updateUserInfo(userInfo)
    }

    suspend fun checkIn() {
        val now = System.currentTimeMillis()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val date = dateFormat.format(Date(now))
        
        // 检查今天是否已经签到
        val todayCheckIn = checkInRecordDao.getCheckInByDate(date)
        if (todayCheckIn == null) {
            val record = CheckInRecord(
                timestamp = now,
                date = date
            )
            checkInRecordDao.insertCheckIn(record)
        }
    }

    suspend fun getLatestCheckIn(): CheckInRecord? = checkInRecordDao.getLatestCheckIn()

    suspend fun hasCheckedInToday(): Boolean {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val today = dateFormat.format(Date())
        return checkInRecordDao.getCheckInByDate(today) != null
    }

    suspend fun getConsecutiveDays(): Int {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val calendar = java.util.Calendar.getInstance()
        var count = 0
        var daysBack = 0
        
        while (true) {
            calendar.time = Date()
            calendar.add(java.util.Calendar.DAY_OF_YEAR, -daysBack)
            val date = dateFormat.format(calendar.time)
            val checkIn = checkInRecordDao.getCheckInByDate(date)
            if (checkIn != null) {
                count++
                daysBack++
            } else {
                break
            }
        }
        
        return count
    }

    suspend fun getLastCheckInDaysAgo(): Int {
        val latest = getLatestCheckIn() ?: return Int.MAX_VALUE
        val now = System.currentTimeMillis()
        val diff = now - latest.timestamp
        return (diff / (1000 * 60 * 60 * 24)).toInt()
    }
}

