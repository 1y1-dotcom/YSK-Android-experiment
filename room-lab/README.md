# Android 实践：从拍照取证到巡检历史

打开 Android Studio 时选择本仓库的 `room-lab` 目录。使用 JDK 21，并安装 Android SDK Platform 37。运行 `app` 后可点「打开本地示例设备」进入表单。联网演示可在宿主机运行 `python backend/server.py`，在模拟器里按 `A203` 或 `A204` 查询。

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

## 运行参考

下图为前一版 Room 实验在模拟器中重启后看到的本机历史，用于参考 Room 持久化验收。拍照实践的验收以本次表单和详情中的照片为准。

<img src="docs/room-history-reference.png" alt="前一版 Room 实验重启后的历史列表" width="320">

[下载 Word 实践要求](docs/Android-Camera-Room-Practice.docx)

