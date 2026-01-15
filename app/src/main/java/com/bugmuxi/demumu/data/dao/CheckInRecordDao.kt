package com.bugmuxi.demumu.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.bugmuxi.demumu.data.entity.CheckInRecord

@Dao
interface CheckInRecordDao {
    @Insert
    suspend fun insertCheckIn(record: CheckInRecord)

    @Query("SELECT * FROM check_in_records ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestCheckIn(): CheckInRecord?

    @Query("SELECT * FROM check_in_records WHERE date = :date LIMIT 1")
    suspend fun getCheckInByDate(date: String): CheckInRecord?

    @Query("SELECT COUNT(*) FROM check_in_records WHERE date >= :startDate")
    suspend fun getConsecutiveDaysCount(startDate: String): Int

    @Query("SELECT * FROM check_in_records ORDER BY timestamp DESC")
    suspend fun getAllCheckIns(): List<CheckInRecord>
}

