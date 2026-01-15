package com.bugmuxi.demumu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bugmuxi.demumu.data.database.AppDatabase
import com.bugmuxi.demumu.data.repository.UserRepository
import com.bugmuxi.demumu.ui.screen.*
import com.bugmuxi.demumu.ui.theme.DemumuTheme
import com.bugmuxi.demumu.ui.viewmodel.MainViewModel
import com.bugmuxi.demumu.ui.viewmodel.SetupViewModel
import com.bugmuxi.demumu.work.NotificationHelper
import com.bugmuxi.demumu.work.WorkManagerHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 创建通知渠道
        NotificationHelper.createNotificationChannel(this)
        
        // 启动后台检查任务
        WorkManagerHelper.scheduleDailyCheck(this)
        
        enableEdgeToEdge()
        setContent {
            DemumuTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent() {
    val context = LocalContext.current
    val database = remember { AppDatabase.getDatabase(context) }
    val repository = remember {
        UserRepository(
            database.userInfoDao(),
            database.checkInRecordDao()
        )
    }
    
    val mainViewModel: MainViewModel = viewModel {
        MainViewModel(repository)
    }
    
    var showWelcome by remember { mutableStateOf<Boolean?>(null) }
    var showSettings by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            showWelcome = !repository.hasUserInfo()
        }
    }
    
    val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()
    
    when {
        showWelcome == true -> {
            WelcomeScreen(
                onStartSetup = {
                    showWelcome = false
                }
            )
        }
        showWelcome == false && !uiState.isInitialized -> {
            // 显示设置界面
            val setupViewModel: SetupViewModel = viewModel {
                SetupViewModel(repository)
            }
            SetupScreen(
                viewModel = setupViewModel,
                onComplete = {
                    mainViewModel.refresh()
                }
            )
        }
        showSettings -> {
            SettingsScreen(
                viewModel = mainViewModel,
                onBack = { showSettings = false },
                onTestAlert = {
                    // TODO: 实现测试告警功能
                }
            )
        }
        else -> {
            MainScreen(
                viewModel = mainViewModel,
                onSettingsClick = { showSettings = true }
            )
        }
    }
}
