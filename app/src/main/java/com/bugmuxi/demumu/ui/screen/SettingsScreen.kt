package com.bugmuxi.demumu.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bugmuxi.demumu.data.database.AppDatabase
import com.bugmuxi.demumu.data.repository.UserRepository
import com.bugmuxi.demumu.ui.viewmodel.MainViewModel
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onTestAlert: () -> Unit
) {
    val context = LocalContext.current
    val repository = remember {
        val database = AppDatabase.getDatabase(context)
        UserRepository(
            database.userInfoDao(),
            database.checkInRecordDao()
        )
    }
    
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var nameInput by remember { mutableStateOf(uiState.userName) }
    var emailInput by remember { mutableStateOf("") }
    var emergencyContacts by remember { mutableStateOf(uiState.emergencyContacts.toMutableList()) }
    
    LaunchedEffect(uiState.userName, uiState.emergencyContacts) {
        nameInput = uiState.userName
        emergencyContacts = uiState.emergencyContacts.toMutableList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "返回")
            }
            Text(
                text = "设置",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            OutlinedTextField(
                value = nameInput,
                onValueChange = { nameInput = it },
                label = { Text("你的姓名") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "紧急联系人邮箱",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = emailInput,
                    onValueChange = { emailInput = it },
                    label = { Text("邮箱地址") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true
                )
                IconButton(
                    onClick = {
                        if (emailInput.isNotBlank() && android.util.Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
                            if (!emergencyContacts.contains(emailInput)) {
                                emergencyContacts.add(emailInput)
                                emailInput = ""
                            }
                        }
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "添加")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            emergencyContacts.forEach { email ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = email,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { emergencyContacts.remove(email) }
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "删除")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    CoroutineScope(Dispatchers.IO).launch {
                        repository.updateUserInfo(nameInput, emergencyContacts)
                    }
                    viewModel.refresh()
                    onBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("保存")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onTestAlert,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("告警测试")
            }
        }
    }
}

