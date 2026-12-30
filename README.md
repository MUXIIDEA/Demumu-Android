<div align="center">

<img src="docs/assets/banner.svg" alt="活着吗 Demumu — 每日平安签到与紧急联系人告警" width="100%">

# 活着吗（Demumu）Android 版

**每天点一下，报个平安；连续 2 天没签到，自动邮件提醒你的紧急联系人。**

一款轻量、隐私优先的 Android 应用，复刻 Demumu（“死了么”）的核心功能与设计理念 —— 无论独居、远行，还是只想给家人多一份安心。

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Android](https://img.shields.io/badge/Android-minSdk%2024%20(Android%207.0%2B)-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![Stars](https://img.shields.io/github/stars/MUXIIDEA/Demumu-Android?style=flat&logo=github&color=fbbf24)](https://github.com/MUXIIDEA/Demumu-Android/stargazers)

</div>

> [!NOTE]
> 本项目为 Demumu 的 Android 版本复刻，保留了原应用的核心功能和设计理念。目前仓库未提供预编译 APK / Release，需自行构建运行；且**邮件告警依赖你自己配置的邮件发送 API**（见[配置说明](#配置说明邮件发送-api)），开箱并不能直接发信。

## ✨ 功能特性

| 功能 | 说明 |
| --- | --- |
| ✅ **每日签到** | 主界面中央一个大型签到按钮，点击即完成当日签到，记录你的安全状态 |
| 📧 **紧急联系人告警** | 连续 2 天未签到，自动发送邮件通知紧急联系人（需自配邮件 API） |
| 🔄 **后台监控** | 使用 WorkManager 每天自动检查签到状态；发送成功后在应用内显示通知 |
| 🎨 **简洁界面** | Jetpack Compose + Material 3 构建的现代化 UI |
| 💾 **本地存储** | 使用 Room 数据库在本地存储用户数据 |

## 🚀 快速开始

### 环境要求

- Android Studio（项目使用 AGP 8.13.1 / Kotlin 2.0.21，见 `gradle/libs.versions.toml`）
- Android 7.0（API 24）及以上设备或模拟器（`minSdk = 24`，`targetSdk / compileSdk = 36`）

### 构建与运行

```bash
git clone https://github.com/MUXIIDEA/Demumu-Android.git
```

1. 使用 Android Studio 打开项目；
2. 配置邮件发送 API 地址（见下方[配置说明](#配置说明邮件发送-api)，不配则无法发送告警邮件）；
3. 同步 Gradle 依赖；
4. 连接设备或启动模拟器，运行应用。

## 📖 使用方法

1. **用户设置**：首次启动时输入姓名，并添加 1–3 个紧急联系人邮箱；
2. **每日签到**：每天点击主界面中央的大型签到按钮，完成当日签到；
3. **后台监控**：应用通过 WorkManager 每天自动检查签到状态 —— 若连续 2 天未签到，自动发送邮件给紧急联系人，发送成功后会在应用内显示通知。

## ⚙️ 配置说明：邮件发送 API

在 `app/src/main/java/com/bugmuxi/demumu/network/RetrofitClient.kt` 中配置你的邮件发送 API 地址：

```kotlin
private const val BASE_URL = "https://your-email-api.com/api/"
```

你需要实现一个邮件发送 API，接收以下格式的请求：

```json
{
  "userName": "用户姓名",
  "emergencyContacts": ["email1@example.com", "email2@example.com"],
  "daysNotCheckedIn": 2
}
```

API 应返回：

```json
{
  "success": true,
  "message": "邮件发送成功"
}
```

**推荐邮件服务**（任选其一，或自建）：

- **SendGrid**：提供免费的邮件发送 API
- **Mailgun**：提供免费的邮件发送服务
- **AWS SES**：Amazon 的邮件发送服务
- **自建邮件服务器**：使用 SMTP 服务器

## 🔒 隐私说明

基于仓库代码与原 README 的说明：

- 应用仅存储姓名和紧急联系人邮箱，不收集其他个人信息（原 README 注意事项）；
- 数据使用 Room 数据库**本地存储**；
- `AndroidManifest.xml` 仅声明两个权限：`INTERNET`（发送告警请求）与 `POST_NOTIFICATIONS`（应用内通知）；
- 告警邮件经由**你自己配置的邮件 API** 发出，姓名与联系人邮箱会随请求发送到该 API —— 请自行评估所选邮件服务的数据处理方式。

## 🛠️ 技术栈

| 方面 | 选型 |
| --- | --- |
| 语言 | Kotlin 2.0.21 |
| UI 框架 | Jetpack Compose（Compose BOM 2024.09.00）+ Material 3 |
| 架构模式 | MVVM（手动依赖注入） |
| 数据库 | Room 2.6.1 |
| 后台任务 | WorkManager 2.9.0 |
| 网络请求 | Retrofit 2.9.0 + OkHttp 4.12.0 |
| 其他 | Navigation Compose、Lifecycle ViewModel、Kotlin Coroutines、Gson |
| 构建 | Gradle（Kotlin DSL）+ AGP 8.13.1，包名 `com.bugmuxi.demumu`，版本 1.0 |

## 📁 项目结构

```
app/src/main/java/com/bugmuxi/demumu/
├── data/
│   ├── dao/              # Room DAO 接口
│   ├── database/         # Room 数据库配置
│   ├── entity/           # 数据库实体类
│   └── repository/       # 数据仓库层
├── network/              # 网络请求相关（RetrofitClient 在此配置邮件 API）
├── ui/
│   ├── screen/           # Compose 界面
│   ├── theme/            # 主题配置
│   └── viewmodel/        # ViewModel 层
└── work/                 # WorkManager 后台任务
```

## ⚠️ 注意事项

1. **后台权限**：Android 系统对后台任务有严格限制，WorkManager 在不同厂商设备上的表现可能不同；
2. **邮件送达率**：邮件可能被识别为垃圾邮件，建议使用专业的邮件发送服务；
3. **隐私安全**：应用仅存储姓名和邮箱，不收集其他个人信息；
4. **设备时间**：应用依赖设备本地时间，如果设备时间被篡改，可能影响签到判断。

## 🗺️ 后续迭代方向

- [ ] 支持短信通知（需付费服务）
- [ ] 添加 PIN 码或手势验证，防止误触签到
- [ ] 与智能穿戴设备联动
- [ ] 社交功能：好友相互关注签到状态
- [ ] 数据统计：查看签到历史记录

## 📄 许可证

本项目仅供学习和参考使用。（仓库暂未附带 `LICENSE` 文件。）

## 🙏 致谢

本项目复刻了 Demumu（“死了么”）的核心功能，感谢原作者的创意和设计理念。

<div align="center">

如果这个小工具对你有帮助，欢迎点一个 ⭐ Star

</div>
