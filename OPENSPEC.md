# Atom Habit - 微习惯记录与番茄钟应用 OpenSpec

## 1. 项目概述

### 1.1 项目名称
Atom Habit - 原子习惯追踪与专注计时器

### 1.2 项目定位
一款专注于微习惯养成和时间管理的 Android 应用，通过简单易用的习惯记录和番茄工作法，帮助用户建立良好的日常习惯并提高工作效率。

### 1.3 核心价值
- **简单易用**：最小化操作步骤，降低使用门槛
- **数据可视化**：通过日历和图表直观展示习惯完成情况
- **专注提升**：结合番茄钟和白噪声，提升工作专注度
- **长期追踪**：支持日/周/月/年多维度统计

## 2. 功能需求

### 2.1 微习惯记录模块

#### 2.1.1 习惯管理
- **创建习惯**
  - 习惯名称（必填，最大50字符）
  - 习惯图标（可选，预设图标库）
  - 习惯颜色（可选，用于区分显示）
  - 目标频率（每日/每周/每月）
  - 目标次数（如：每天1次、每周3次等）
  - 提醒时间（可选，支持多个提醒时间）
  - 创建时间

- **编辑习惯**
  - 修改习惯基本信息
  - 修改目标频率和次数
  - 启用/禁用习惯

- **删除习惯**
  - 软删除（保留历史记录）
  - 硬删除（完全清除）

#### 2.1.2 习惯打卡
- **打卡操作**
  - 快速打卡（一键完成）
  - 打卡时间记录（自动记录当前时间）
  - 打卡备注（可选，最多200字符）
  - 打卡图片（可选，最多3张）

- **打卡历史**
  - 查看单日打卡记录
  - 查看历史打卡详情
  - 编辑/删除打卡记录

#### 2.1.3 统计功能

**日历视图**
- 显示当月日历
- 标记已完成日期（不同颜色表示完成度）
- 点击日期查看当日打卡详情
- 支持月份切换
- 显示连续打卡天数

**图表视图**
- **日统计**
  - 当日完成率（饼图/进度条）
  - 当日各习惯完成情况（柱状图）
  
- **周统计**
  - 本周每日完成率趋势（折线图）
  - 本周各习惯完成次数（柱状图）
  - 本周完成率（百分比）
  
- **月统计**
  - 本月每日完成率热力图（日历热力图）
  - 本月各习惯完成次数（柱状图）
  - 本月完成率（百分比）
  - 本月连续打卡天数
  
- **年统计**
  - 全年每月完成率趋势（折线图）
  - 全年各习惯完成总次数（柱状图）
  - 全年完成率（百分比）
  - 全年最长连续打卡天数

**统计维度**
- 完成率 = 实际完成次数 / 目标次数 × 100%
- 连续打卡天数（最长连续天数）
- 总打卡次数
- 平均完成率

### 2.2 番茄钟模块

#### 2.2.1 计时功能
- **标准番茄钟**
  - 工作时长：25分钟（可自定义，5-60分钟）
  - 短休息：5分钟（可自定义，1-15分钟）
  - 长休息：15分钟（可自定义，5-30分钟）
  - 每4个番茄钟后自动进入长休息

- **计时状态**
  - 工作状态（倒计时）
  - 短休息状态（倒计时）
  - 长休息状态（倒计时）
  - 暂停状态
  - 完成状态

- **计时控制**
  - 开始/暂停
  - 重置
  - 跳过当前阶段
  - 后台运行（通知栏显示）

#### 2.2.2 白噪声功能
- **白噪声类型**
  - 雨声
  - 海浪声
  - 森林声
  - 咖啡厅环境音
  - 白噪声（纯白噪声）
  - 粉红噪声
  - 自定义音频（用户上传）

- **音频控制**
  - 播放/暂停
  - 音量调节（0-100%）
  - 循环播放
  - 淡入淡出效果
  - 与番茄钟同步（番茄钟开始时自动播放，结束时自动停止）

- **音频设置**
  - 默认白噪声类型
  - 默认音量
  - 是否自动播放
  - 是否与番茄钟同步

#### 2.2.3 番茄钟统计
- **今日统计**
  - 完成番茄钟数量
  - 总工作时长
  - 总休息时长

- **历史统计**
  - 每日完成番茄钟数量（日历视图）
  - 每周/每月/每年完成番茄钟总数
  - 平均每日工作时长
  - 最长连续专注天数

## 3. 技术架构

### 3.1 技术栈

**前端框架**
- Jetpack Compose（UI框架）
- Material 3（设计系统）
- Kotlin（开发语言）

**架构模式**
- MVVM（Model-View-ViewModel）
- Repository Pattern（数据仓库模式）
- Use Case Pattern（用例模式）

**数据存储**
- Room Database（本地数据库）
  - 习惯数据表
  - 打卡记录表
  - 番茄钟记录表
  - 白噪声配置表
- DataStore（配置存储）
  - 用户偏好设置
  - 应用配置

**依赖注入**
- Hilt（依赖注入框架）

**异步处理**
- Kotlin Coroutines（协程）
- Flow（响应式数据流）

**图表库**
- MPAndroidChart（或 Compose 图表库）
- 自定义日历组件

**音频播放**
- MediaPlayer / ExoPlayer（音频播放）

**通知**
- NotificationManager（后台通知）

### 3.2 项目结构

```
app/src/main/java/com/example/atom_habit/
├── data/
│   ├── local/
│   │   ├── database/
│   │   │   ├── AppDatabase.kt
│   │   │   ├── dao/
│   │   │   │   ├── HabitDao.kt
│   │   │   │   ├── HabitRecordDao.kt
│   │   │   │   ├── PomodoroRecordDao.kt
│   │   │   │   └── WhiteNoiseConfigDao.kt
│   │   │   └── entity/
│   │   │       ├── HabitEntity.kt
│   │   │       ├── HabitRecordEntity.kt
│   │   │       ├── PomodoroRecordEntity.kt
│   │   │       └── WhiteNoiseConfigEntity.kt
│   │   └── datastore/
│   │       └── PreferencesManager.kt
│   └── repository/
│       ├── HabitRepository.kt
│       ├── PomodoroRepository.kt
│       └── WhiteNoiseRepository.kt
├── domain/
│   ├── model/
│   │   ├── Habit.kt
│   │   ├── HabitRecord.kt
│   │   ├── PomodoroRecord.kt
│   │   └── WhiteNoiseConfig.kt
│   └── usecase/
│       ├── habit/
│       │   ├── CreateHabitUseCase.kt
│       │   ├── UpdateHabitUseCase.kt
│       │   ├── DeleteHabitUseCase.kt
│       │   ├── CheckInHabitUseCase.kt
│       │   └── GetHabitStatisticsUseCase.kt
│       └── pomodoro/
│           ├── StartPomodoroUseCase.kt
│           ├── PausePomodoroUseCase.kt
│           └── GetPomodoroStatisticsUseCase.kt
├── ui/
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   ├── navigation/
│   │   └── NavGraph.kt
│   ├── habit/
│   │   ├── HabitListScreen.kt
│   │   ├── HabitDetailScreen.kt
│   │   ├── HabitCreateScreen.kt
│   │   ├── HabitStatisticsScreen.kt
│   │   ├── HabitCalendarView.kt
│   │   ├── HabitChartView.kt
│   │   └── viewmodel/
│   │       ├── HabitListViewModel.kt
│   │       ├── HabitDetailViewModel.kt
│   │       └── HabitStatisticsViewModel.kt
│   ├── pomodoro/
│   │   ├── PomodoroScreen.kt
│   │   ├── PomodoroStatisticsScreen.kt
│   │   ├── WhiteNoiseSelector.kt
│   │   └── viewmodel/
│   │       ├── PomodoroViewModel.kt
│   │       └── PomodoroStatisticsViewModel.kt
│   └── common/
│       ├── components/
│       │   ├── CalendarView.kt
│       │   ├── ChartView.kt
│       │   └── WhiteNoisePlayer.kt
│       └── utils/
│           ├── DateUtils.kt
│           └── StatisticsUtils.kt
├── service/
│   ├── PomodoroService.kt
│   └── WhiteNoiseService.kt
└── MainActivity.kt
```

## 4. 数据模型设计

### 4.1 习惯相关数据模型

```kotlin
// Habit.kt
data class Habit(
    val id: Long = 0,
    val name: String,
    val icon: String? = null,
    val color: Int,
    val targetFrequency: Frequency, // DAILY, WEEKLY, MONTHLY
    val targetCount: Int,
    val reminderTimes: List<LocalTime>? = null,
    val isEnabled: Boolean = true,
    val createdAt: Long,
    val updatedAt: Long
)

enum class Frequency {
    DAILY,   // 每日
    WEEKLY,  // 每周
    MONTHLY  // 每月
}

// HabitRecord.kt
data class HabitRecord(
    val id: Long = 0,
    val habitId: Long,
    val checkInTime: Long, // 打卡时间戳
    val note: String? = null,
    val images: List<String>? = null // 图片路径列表
)
```

### 4.2 番茄钟相关数据模型

```kotlin
// PomodoroRecord.kt
data class PomodoroRecord(
    val id: Long = 0,
    val startTime: Long,
    val endTime: Long? = null,
    val duration: Int, // 工作时长（秒）
    val restDuration: Int, // 休息时长（秒）
    val status: PomodoroStatus,
    val whiteNoiseType: String? = null
)

enum class PomodoroStatus {
    WORKING,      // 工作中
    SHORT_BREAK,  // 短休息
    LONG_BREAK,   // 长休息
    PAUSED,       // 暂停
    COMPLETED     // 完成
}

// WhiteNoiseConfig.kt
data class WhiteNoiseConfig(
    val id: Long = 0,
    val type: String, // 白噪声类型
    val name: String, // 显示名称
    val resourcePath: String, // 资源路径
    val isDefault: Boolean = false,
    val volume: Float = 0.5f // 0.0 - 1.0
)
```

### 4.3 统计数据结构

```kotlin
// HabitStatistics.kt
data class HabitStatistics(
    val habitId: Long,
    val period: StatisticsPeriod,
    val totalCheckIns: Int,
    val targetCheckIns: Int,
    val completionRate: Float, // 0.0 - 1.0
    val consecutiveDays: Int,
    val dailyRecords: Map<String, Int> // 日期 -> 打卡次数
)

enum class StatisticsPeriod {
    DAILY,   // 日统计
    WEEKLY,  // 周统计
    MONTHLY, // 月统计
    YEARLY   // 年统计
}

// PomodoroStatistics.kt
data class PomodoroStatistics(
    val period: StatisticsPeriod,
    val totalPomodoros: Int,
    val totalWorkDuration: Long, // 总工作时长（秒）
    val totalRestDuration: Long, // 总休息时长（秒）
    val averageDailyPomodoros: Float,
    val consecutiveDays: Int,
    val dailyRecords: Map<String, Int> // 日期 -> 番茄钟数量
)
```

## 5. UI/UX 设计规范

### 5.1 设计原则
- **简洁明了**：界面简洁，操作直观
- **一致性**：保持设计风格统一
- **反馈及时**：操作后立即给出视觉反馈
- **数据可视化**：用图表和日历直观展示数据

### 5.2 主要界面

#### 5.2.1 主界面（底部导航）
- **习惯列表页**
  - 显示所有习惯（卡片式）
  - 快速打卡按钮
  - 今日完成进度
  - 添加习惯按钮

- **统计页**
  - 日历视图切换
  - 图表视图切换
  - 时间维度选择（日/周/月/年）
  - 习惯筛选

- **番茄钟页**
  - 大号倒计时显示
  - 开始/暂停按钮
  - 白噪声选择器
  - 当前阶段提示

- **设置页**
  - 应用设置
  - 习惯管理
  - 番茄钟设置
  - 关于

#### 5.2.2 习惯详情页
- 习惯基本信息
- 打卡历史列表
- 快速打卡按钮
- 编辑/删除操作

#### 5.2.3 创建/编辑习惯页
- 表单输入
- 图标选择器
- 颜色选择器
- 目标设置
- 提醒设置

#### 5.2.4 统计详情页
- 日历视图（热力图）
- 图表视图（折线图/柱状图/饼图）
- 统计数据展示
- 时间范围选择

### 5.3 颜色方案
- 主色调：Material 3 动态颜色
- 习惯颜色：支持自定义颜色（预设调色板）
- 状态颜色：
  - 已完成：绿色
  - 未完成：灰色
  - 进行中：蓝色
  - 警告：橙色

## 6. 功能实现细节

### 6.1 习惯打卡逻辑

**打卡规则**
1. 检查习惯是否启用
2. 检查是否已达到当日/周/月目标
3. 记录打卡时间
4. 更新统计数据
5. 检查连续打卡天数

**连续打卡计算**
- 从当前日期往前查找，计算连续打卡天数
- 如果某天未打卡，则连续天数重置

### 6.2 统计计算逻辑

**完成率计算**
```kotlin
// 日统计
完成率 = 当日打卡次数 / 每日目标次数

// 周统计
完成率 = 本周实际打卡次数 / (每日目标次数 × 7)

// 月统计
完成率 = 本月实际打卡次数 / (每日目标次数 × 当月天数)

// 年统计
完成率 = 本年实际打卡次数 / (每日目标次数 × 365)
```

**图表数据生成**
- 日历热力图：按日期聚合打卡数据，用颜色深浅表示完成度
- 折线图：按时间序列展示完成率趋势
- 柱状图：按习惯展示完成次数对比
- 饼图：展示当日各习惯完成占比

### 6.3 番茄钟实现

**计时逻辑**
1. 使用 CountDownTimer 或 Timer 实现倒计时
2. 支持后台运行（Service + Notification）
3. 阶段自动切换（工作 -> 短休息 -> 工作 -> ... -> 长休息）
4. 状态持久化（保存到数据库）

**白噪声集成**
1. 使用 MediaPlayer 播放音频文件
2. 支持循环播放
3. 音量控制
4. 与番茄钟状态同步（开始/暂停/停止）

### 6.4 数据持久化

**Room 数据库表结构**

```sql
-- 习惯表
CREATE TABLE habits (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    icon TEXT,
    color INTEGER NOT NULL,
    target_frequency TEXT NOT NULL,
    target_count INTEGER NOT NULL,
    reminder_times TEXT, -- JSON格式存储时间列表
    is_enabled INTEGER NOT NULL DEFAULT 1,
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL
);

-- 打卡记录表
CREATE TABLE habit_records (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    habit_id INTEGER NOT NULL,
    check_in_time INTEGER NOT NULL,
    note TEXT,
    images TEXT, -- JSON格式存储图片路径列表
    FOREIGN KEY (habit_id) REFERENCES habits(id) ON DELETE CASCADE
);

-- 番茄钟记录表
CREATE TABLE pomodoro_records (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    start_time INTEGER NOT NULL,
    end_time INTEGER,
    duration INTEGER NOT NULL,
    rest_duration INTEGER NOT NULL,
    status TEXT NOT NULL,
    white_noise_type TEXT
);

-- 白噪声配置表
CREATE TABLE white_noise_configs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    type TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    resource_path TEXT NOT NULL,
    is_default INTEGER NOT NULL DEFAULT 0,
    volume REAL NOT NULL DEFAULT 0.5
);
```

**索引优化**
```sql
CREATE INDEX idx_habit_records_habit_id ON habit_records(habit_id);
CREATE INDEX idx_habit_records_check_in_time ON habit_records(check_in_time);
CREATE INDEX idx_pomodoro_records_start_time ON pomodoro_records(start_time);
```

## 7. 开发计划

### 7.1 第一阶段：基础框架搭建（1-2周）
- [ ] 项目架构搭建（MVVM + Repository）
- [ ] Room 数据库设计和实现
- [ ] 基础 UI 组件开发
- [ ] 导航结构搭建

### 7.2 第二阶段：习惯管理功能（2-3周）
- [ ] 习惯 CRUD 功能
- [ ] 习惯打卡功能
- [ ] 习惯列表和详情页
- [ ] 基础统计功能

### 7.3 第三阶段：统计可视化（2-3周）
- [ ] 日历视图实现
- [ ] 图表组件集成
- [ ] 多维度统计计算
- [ ] 统计页面开发

### 7.4 第四阶段：番茄钟功能（2周）
- [ ] 番茄钟计时器实现
- [ ] 后台服务开发
- [ ] 通知功能
- [ ] 番茄钟统计

### 7.5 第五阶段：白噪声功能（1-2周）
- [ ] 音频播放功能
- [ ] 白噪声资源集成
- [ ] 音频控制 UI
- [ ] 与番茄钟集成

### 7.6 第六阶段：优化和测试（1-2周）
- [ ] 性能优化
- [ ] UI/UX 优化
- [ ] 单元测试
- [ ] UI 测试
- [ ] Bug 修复

## 8. 依赖库清单

### 8.1 必需依赖

```kotlin
// 数据库
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
kapt("androidx.room:room-compiler:2.6.1")

// 依赖注入
implementation("com.google.dagger:hilt-android:2.48")
kapt("com.google.dagger:hilt-compiler:2.48")

// 数据存储
implementation("androidx.datastore:datastore-preferences:1.0.0")

// 导航
implementation("androidx.navigation:navigation-compose:2.7.6")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

// 协程
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

// 图表（可选）
implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")
// 或使用 Compose 图表库
implementation("com.github.tehras:charts:0.2.4-alpha")

// 日期时间处理
implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.5.0")

// 图片加载（如果需要）
implementation("io.coil-kt:coil-compose:2.5.0")
```

### 8.2 可选依赖

```kotlin
// 音频播放
implementation("androidx.media3:media3-exoplayer:1.2.0")
implementation("androidx.media3:media3-ui:1.2.0")

// 权限处理
implementation("com.google.accompanist:accompanist-permissions:0.32.0")
```

## 9. 测试用例示例

### 9.1 习惯管理测试用例

**用例1：创建习惯**
- 输入：习惯名称="每日阅读"，目标频率=每日，目标次数=1
- 预期结果：习惯创建成功，出现在习惯列表中

**用例2：打卡习惯**
- 前置条件：存在一个启用的习惯
- 操作：点击打卡按钮
- 预期结果：打卡成功，统计数据更新，连续天数+1

**用例3：查看日统计**
- 前置条件：存在打卡记录
- 操作：进入统计页面，选择"日"视图
- 预期结果：显示当日完成率和各习惯完成情况

### 9.2 番茄钟测试用例

**用例1：开始番茄钟**
- 操作：点击开始按钮
- 预期结果：倒计时开始，状态为"工作中"

**用例2：暂停番茄钟**
- 前置条件：番茄钟正在运行
- 操作：点击暂停按钮
- 预期结果：倒计时暂停，状态为"暂停"

**用例3：白噪声播放**
- 前置条件：选择白噪声类型
- 操作：开始番茄钟
- 预期结果：白噪声自动播放

## 10. 未来扩展功能（可选）

- [ ] 习惯提醒通知
- [ ] 习惯分享功能
- [ ] 数据导出（CSV/JSON）
- [ ] 数据云同步
- [ ] 习惯社区/排行榜
- [ ] 自定义主题
- [ ] Widget 小组件
- [ ] Wear OS 支持

---

## 附录

### A. 术语表
- **微习惯**：简单易执行的小习惯，如"每天读一页书"
- **番茄钟**：25分钟工作 + 5分钟休息的时间管理方法
- **白噪声**：具有均匀频率分布的背景声音，有助于专注

### B. 参考资源
- Material 3 设计指南
- Jetpack Compose 官方文档
- Room 数据库文档
- 番茄工作法原理

---

**文档版本**：v1.0  
**最后更新**：2026-02-09  
**维护者**：开发团队
