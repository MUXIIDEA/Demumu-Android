package com.bugmuxi.demumu

import android.app.Application
import com.bugmuxi.demumu.work.NotificationHelper
import com.bugmuxi.demumu.work.WorkManagerHelper

class AliveCheckApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // 创建通知渠道
        NotificationHelper.createNotificationChannel(this)
        // 启动后台检查任务
        WorkManagerHelper.scheduleDailyCheck(this)
    }
}

