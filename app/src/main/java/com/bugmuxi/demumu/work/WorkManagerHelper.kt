package com.bugmuxi.demumu.work

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object WorkManagerHelper {
    private const val WORK_NAME = "check_in_work"

    fun scheduleDailyCheck(context: Context) {
        val workRequest = PeriodicWorkRequestBuilder<CheckInWorker>(
            1, TimeUnit.DAYS
        )
            .setInitialDelay(1, TimeUnit.HOURS) // 1小时后开始第一次检查
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }

    fun cancelDailyCheck(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }
}

