# GitHub 发布指南

## 步骤1：在GitHub上创建新仓库

1. 登录 [GitHub](https://github.com)
2. 点击右上角的 "+" 号，选择 "New repository"
3. 填写仓库信息：
   - **Repository name**: `活者吗-Demumu-安卓版` 或 `Demumu-Android`（推荐使用英文名称）
   - **Description**: `复刻Demumu核心功能的Android应用 - 每日签到和紧急联系人告警系统`
   - **Visibility**: 选择 Public（公开）或 Private（私有）
   - **不要**勾选 "Initialize this repository with a README"（因为我们已经有了）
4. 点击 "Create repository"

## 步骤2：推送代码到GitHub

在终端中执行以下命令（将 `YOUR_USERNAME` 替换为您的GitHub用户名，`REPO_NAME` 替换为仓库名称）：

```bash
# 添加远程仓库（如果仓库名是中文，可能需要URL编码）
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git

# 或者使用SSH（如果您配置了SSH密钥）
# git remote add origin git@github.com:YOUR_USERNAME/REPO_NAME.git

# 推送代码到GitHub
git branch -M main
git push -u origin main
```

## 步骤3：验证推送

1. 刷新GitHub仓库页面
2. 确认所有文件都已上传
3. 确认README.md正确显示

## 注意事项

- 如果仓库名称包含中文，GitHub会自动处理URL编码
- 如果遇到认证问题，可能需要配置GitHub Personal Access Token
- 建议使用SSH方式连接GitHub（更安全）

## 后续操作

推送成功后，您可以：
- 在GitHub上添加项目描述和标签
- 添加LICENSE文件
- 创建Release版本
- 添加Issues和Pull Request模板

