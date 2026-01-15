# 活着吗 (Demumu) 安卓版

一个复刻Demumu（"死了么"）核心功能的Android应用，用于每日签到和紧急联系人告警。

> **注意**：本项目为Demumu的Android版本复刻，保留了原应用的核心功能和设计理念。

## 功能特性

- ✅ **每日签到**：简单的每日签到功能，记录您的安全状态
- ✅ **紧急联系人告警**：连续2天未签到，自动发送邮件通知紧急联系人
- ✅ **后台监控**：使用WorkManager实现可靠的后台状态检查
- ✅ **简洁界面**：采用Jetpack Compose构建的现代化UI
- ✅ **本地存储**：使用Room数据库安全存储用户数据

## 技术栈

- **语言**：Kotlin
- **UI框架**：Jetpack Compose
- **架构模式**：MVVM
- **数据库**：Room
- **后台任务**：WorkManager
- **网络请求**：Retrofit + OkHttp
- **依赖注入**：手动依赖注入

## 项目结构

```
app/src/main/java/com/bugmuxi/demumu/
├── data/
│   ├── dao/              # Room DAO接口
│   ├── database/         # Room数据库配置
│   ├── entity/           # 数据库实体类
│   └── repository/       # 数据仓库层
├── network/              # 网络请求相关
├── ui/
│   ├── screen/          # Compose界面
│   ├── theme/           # 主题配置
│   └── viewmodel/       # ViewModel层
└── work/                # WorkManager后台任务
```

## 核心功能说明

### 1. 用户设置
首次启动应用时，用户需要：
- 输入姓名
- 添加1-3个紧急联系人邮箱

### 2. 每日签到
主界面中央有一个大型签到按钮，点击即可完成当日签到。

### 3. 后台监控
应用使用WorkManager每天自动检查签到状态：
- 如果连续2天未签到，自动发送邮件给紧急联系人
- 发送成功后，会在应用内显示通知

## 配置说明

### 邮件发送API配置

在 `app/src/main/java/com/bugmuxi/demumu/network/RetrofitClient.kt` 中配置您的邮件发送API地址：

```kotlin
private const val BASE_URL = "https://your-email-api.com/api/"
```

您需要实现一个邮件发送API，接收以下格式的请求：

```json
{
  "userName": "用户姓名",
  "emergencyContacts": ["email1@example.com", "email2@example.com"],
  "daysNotCheckedIn": 2
}
```

API应返回：

```json
{
  "success": true,
  "message": "邮件发送成功"
}
```

### 推荐邮件服务

您可以使用以下服务之一：
- **SendGrid**：提供免费的邮件发送API
- **Mailgun**：提供免费的邮件发送服务
- **AWS SES**：Amazon的邮件发送服务
- **自建邮件服务器**：使用SMTP服务器

## 构建和运行

1. 克隆项目到本地
2. 使用Android Studio打开项目
3. 配置邮件发送API地址（见上方配置说明）
4. 同步Gradle依赖
5. 运行应用

## 注意事项

1. **后台权限**：Android系统对后台任务有严格限制，WorkManager在不同厂商设备上的表现可能不同
2. **邮件送达率**：邮件可能被识别为垃圾邮件，建议使用专业的邮件发送服务
3. **隐私安全**：应用仅存储姓名和邮箱，不收集其他个人信息
4. **设备时间**：应用依赖设备本地时间，如果设备时间被篡改可能影响签到判断

## 后续迭代方向

- [ ] 支持短信通知（需付费服务）
- [ ] 添加PIN码或手势验证，防止误触签到
- [ ] 与智能穿戴设备联动
- [ ] 社交功能：好友相互关注签到状态
- [ ] 数据统计：查看签到历史记录

## 许可证

本项目仅供学习和参考使用。

## 致谢

本项目复刻了Demumu（"死了么"）的核心功能，感谢原作者的创意和设计理念。

