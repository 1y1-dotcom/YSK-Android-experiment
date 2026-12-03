# Android 实践：从拍照取证到巡检历史

使用 JDK 21，并安装 Android SDK Platform 37。

## 联网查询与运行

1. 在 `room-lab` 运行 `python backend/server.py`，在宿主机打开 `http://127.0.0.1:8765/health` 确认服务启动。
2. 在 Android Studio 打开 `room-lab`，选择 Android 模拟器运行 `app`。首页输入 `A203`，点击「查询设备」。正常场景预期返回 8 台设备。用 `A204` 查询可核对 2 条结果。
3. 从查询结果点开一台设备，核对设备名和地址，完成下方任务后按表单流程拍照并保存。

「打开本地示例设备」可用于离线调试表单。

## 实践任务

| 任务 | 代码位置 | 要掌握的知识 |
| --- | --- | --- |
| 1. 接收相册选图 | `InspectionForm.kt` 的照片选择回调 | 理解 launcher 和回调的关系，使用 `ContentResolver` 读取系统返回的 `content://` URI，把输入交给共用的导入流程 |
| 2. 统一照片上限 | `InspectionForm.kt` 的 `addPhotos` | 从当前数量计算剩余名额，在追加之前裁剪本次输入，保证拍照和相册合计最多三张 |
| 3. 保存巡检 | `InspectionForm.kt` 的保存按钮 | 在协程中整理照片文件名及表单字段，调用 Room DAO 写入并取得记录 ID，随后打开对应详情 |
| 4. 读取详情 | `InspectionHistoryScreen.kt` 的 `InspectionDetailScreen` | 用 ID 观察对应记录，再将 DAO 返回的 Flow 转为 Compose 状态，理解列表与单条查询的关系 |

工程已提供拍照界面、照片文件存储工具、Room 表结构和迁移、历史列表与导航。相机权限由哪些代码申请、相册为何能读取选中的文件、Room 为何只存文件名，请结合工程代码说明。

## 验收与提交

1. App 内拍一张，再从相册选两张。尝试超过三张，确认最终显示三张。删除一张再补一张。
2. 填写备注并修改地址，保存后核对详情。退出并重新打开 App，从历史列表再打开同一记录。
3. 在个人 fork 中提交四处 TODO 的修改，并在仓库根目录的 `practice-report.md` 中附上两张截图。一张为保存前的三图表单，一张为重启后从历史打开的详情。用三五句话说明 URI、应用私有文件和 Room 记录之间的关系。

[下载 Word 实践要求](docs/Android-Camera-Room-Practice.docx)

