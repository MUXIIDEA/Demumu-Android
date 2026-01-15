package com.bugmuxi.demumu.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.bugmuxi.demumu.data.database.AppDatabase
import com.bugmuxi.demumu.data.repository.UserRepository
import com.bugmuxi.demumu.network.AlertEmailRequest
import com.bugmuxi.demumu.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CheckInWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val database = AppDatabase.getDatabase(applicationContext)
            val repository = UserRepository(
                database.userInfoDao(),
                database.checkInRecordDao()
            )

            val userInfo = repository.getUserInfo() ?: return@withContext Result.success()
            
            val daysNotCheckedIn = repository.getLastCheckInDaysAgo()
            
            // 如果连续2天未签到，发送告警邮件
            if (daysNotCheckedIn >= 2) {
                try {
                    val request = AlertEmailRequest(
                        userName = userInfo.name,
                        emergencyContacts = userInfo.emergencyContacts,
                        daysNotCheckedIn = daysNotCheckedIn
                    )
                    val response = RetrofitClient.emailService.sendAlertEmail(request)
                    
                    if (response.success) {
                        // 发送通知给用户
                        NotificationHelper.showAlertNotification(
                            applicationContext,
                            "由于您连续${daysNotCheckedIn}日未签到，已按约定向您的紧急联系人发送了提醒邮件"
                        )
                    }
                } catch (e: Exception) {
                    // 邮件发送失败，记录日志但不影响Worker执行
                    e.printStackTrace()
                }
            }

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}

