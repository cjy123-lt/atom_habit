# Project Context

## Purpose
Atom Habit 是一款专注于微习惯养成和时间管理的 Android 应用。通过简单易用的习惯记录和番茄工作法，帮助用户建立良好的日常习惯并提高工作效率。

核心价值：
- **简单易用**：最小化操作步骤，降低使用门槛
- **数据可视化**：通过日历和图表直观展示习惯完成情况
- **专注提升**：结合番茄钟和白噪声，提升工作专注度
- **长期追踪**：支持日/周/月/年多维度统计

## Tech Stack

### 前端框架
- **Jetpack Compose** - UI 框架
- **Material 3** - 设计系统
- **Kotlin** - 开发语言

### 架构模式
- **MVVM** (Model-View-ViewModel)
- **Repository Pattern** - 数据仓库模式
- **Use Case Pattern** - 用例模式

### 数据存储
- **Room Database** - 本地数据库（习惯数据、打卡记录、番茄钟记录、白噪声配置）
- **DataStore** - 配置存储（用户偏好设置、应用配置）

### 依赖注入
- **Hilt** - 依赖注入框架

### 异步处理
- **Kotlin Coroutines** - 协程
- **Flow** - 响应式数据流

### 其他库
- **Navigation Compose** - 导航
- **MPAndroidChart** 或 Compose 图表库 - 图表展示
- **MediaPlayer / ExoPlayer** - 音频播放
- **NotificationManager** - 后台通知

## Project Conventions

### 项目规则（必须遵守）

**规则 1：文档语言**
- 所有文档都必须使用中文描述
- 包括：OpenSpec 规范文档、代码注释、README、技术文档、Git 提交信息
- 例外：代码中的变量名、函数名、类名使用英文（遵循 Kotlin 命名规范）
- 技术术语可以使用英文，但需要中文说明

**规则 2：代码修改确认**
- 每次修改代码前必须先获得用户确认
- AI 助手在实施任何代码修改前必须：
  1. 明确说明要修改的文件和内容
  2. 解释修改的原因和目的
  3. 等待用户明确确认后再执行修改
- 需要确认的操作：创建新文件、修改现有文件、删除文件、修改配置文件、修改依赖库
- 不需要确认的操作：仅读取文件、运行查询命令、验证操作

### Code Style
- 优先保证代码简洁易懂
- 避免过度设计，简单实用
- 注意圈复杂度，函数尽量小，尽量可以复用，尽量不写重复代码
- 注意模块设计，尽量使用设计模式
- 使用 Kotlin 编码规范
- 使用 ktlint 或 detekt 进行代码检查

### Architecture Patterns
- **MVVM 架构**：ViewModel 管理 UI 状态，Repository 处理数据
- **单一数据源**：所有数据通过 Repository 访问
- **响应式编程**：使用 Flow 和 StateFlow 进行状态管理
- **依赖注入**：使用 Hilt 进行依赖注入，提高可测试性

### 项目结构
```
app/src/main/java/com/example/atom_habit/
├── data/          # 数据层
│   ├── local/      # 本地数据源（Room、DataStore）
│   └── repository/ # 数据仓库
├── domain/         # 领域层
│   ├── model/      # 领域模型
│   └── usecase/    # 用例
├── ui/             # UI 层
│   ├── habit/      # 习惯相关 UI
│   ├── pomodoro/   # 番茄钟相关 UI
│   └── common/     # 通用组件
└── service/        # 后台服务
```

### Testing Strategy
- **单元测试**：测试 ViewModel、Repository、UseCase
- **UI 测试**：使用 Compose Testing 测试 UI 组件
- **集成测试**：测试完整功能流程
- 测试覆盖率目标：核心业务逻辑 > 80%

### Git Workflow
- 主分支：`main`
- 功能分支：`feature/功能名称`
- 提交信息：使用中文，格式：`类型: 简短描述`
- 类型：feat（新功能）、fix（修复）、refactor（重构）、docs（文档）、test（测试）

## Domain Context

### 核心概念

**微习惯（Micro Habit）**
- 简单易执行的小习惯，如"每天读一页书"
- 通过小目标降低执行难度，提高完成率
- 支持每日/每周/每月三种频率

**习惯打卡（Habit Check-in）**
- 记录习惯完成情况
- 支持备注和图片
- 自动记录时间戳

**番茄钟（Pomodoro）**
- 25分钟工作 + 5分钟休息的时间管理方法
- 每4个番茄钟后进入长休息（15分钟）
- 支持自定义时长

**白噪声（White Noise）**
- 具有均匀频率分布的背景声音
- 有助于提高专注度
- 支持多种类型（雨声、海浪、森林等）

### 业务规则

**习惯打卡规则**
- 检查习惯是否启用
- 检查是否已达到当日/周/月目标
- 记录打卡时间
- 更新统计数据
- 计算连续打卡天数

**统计计算规则**
- 完成率 = 实际完成次数 / 目标次数 × 100%
- 连续打卡天数：从当前日期往前查找，计算连续打卡天数
- 如果某天未打卡，则连续天数重置

**番茄钟规则**
- 标准工作时长：25分钟（可自定义 5-60分钟）
- 短休息：5分钟（可自定义 1-15分钟）
- 长休息：15分钟（可自定义 5-30分钟）
- 每4个番茄钟后自动进入长休息

## Important Constraints

### 技术约束
- **最低 SDK 版本**：Android API 34
- **目标 SDK 版本**：Android API 36
- **Java 版本**：Java 11
- **Kotlin 版本**：2.0.21

### 性能约束
- 应用启动时间 < 2秒
- 列表滚动流畅（60 FPS）
- 数据库查询响应时间 < 100ms
- 内存占用 < 200MB

### 用户体验约束
- 操作步骤最小化（打卡不超过2步）
- 界面响应及时（操作反馈 < 100ms）
- 支持深色模式
- 支持横竖屏切换

### 数据约束
- 习惯名称最大长度：50字符
- 打卡备注最大长度：200字符
- 打卡图片最多：3张
- 本地数据存储，无需网络

## External Dependencies

### 核心依赖
- **AndroidX Core KTX** - Android 核心库
- **AndroidX Lifecycle Runtime KTX** - 生命周期管理
- **AndroidX Activity Compose** - Compose Activity 支持
- **AndroidX Compose BOM** - Compose 依赖管理
- **AndroidX Compose Material3** - Material 3 组件

### 数据库相关
- **Room Runtime & KTX** - 数据库 ORM
- **Room Compiler** - 数据库代码生成

### 依赖注入
- **Hilt Android** - 依赖注入框架
- **Hilt Compiler** - 代码生成

### 导航
- **Navigation Compose** - 导航组件

### 图表（待添加）
- **MPAndroidChart** 或 Compose 图表库

### 音频播放（待添加）
- **Media3 ExoPlayer** - 音频播放库

## 开发优先级

### 第一阶段：基础框架搭建
1. 项目架构搭建（MVVM + Repository）
2. Room 数据库设计和实现
3. 基础 UI 组件开发
4. 导航结构搭建

### 第二阶段：习惯管理功能
1. 习惯 CRUD 功能
2. 习惯打卡功能
3. 习惯列表和详情页
4. 基础统计功能

### 第三阶段：统计可视化
1. 日历视图实现
2. 图表组件集成
3. 多维度统计计算
4. 统计页面开发

### 第四阶段：番茄钟功能
1. 番茄钟计时器实现
2. 后台服务开发
3. 通知功能
4. 番茄钟统计

### 第五阶段：白噪声功能
1. 音频播放功能
2. 白噪声资源集成
3. 音频控制 UI
4. 与番茄钟集成
