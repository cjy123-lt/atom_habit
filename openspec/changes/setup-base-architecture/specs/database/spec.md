## ADDED Requirements

### Requirement: Room 数据库配置
应用必须（SHALL）使用 Room 数据库进行本地数据持久化。

#### Scenario: 数据库初始化
- **WHEN** 应用启动时
- **THEN** Room 数据库以版本 1 初始化
- **AND** 数据库实例通过依赖注入提供

#### Scenario: 数据库迁移支持
- **WHEN** 未来版本中数据库架构发生变化
- **THEN** Room 迁移机制应处理版本升级
- **AND** 现有用户数据被保留

### Requirement: 数据库实体
应用必须（SHALL）为核心数据模型定义数据库实体。

#### Scenario: 习惯实体创建
- **WHEN** 创建习惯实体时
- **THEN** 实体包含字段：id, name, icon, color, targetFrequency, targetCount, reminderTimes, isEnabled, createdAt, updatedAt

#### Scenario: 习惯记录实体创建
- **WHEN** 创建习惯记录实体时
- **THEN** 实体包含字段：id, habitId, checkInTime, note, images
- **AND** 与 Habit 实体建立外键关系

#### Scenario: 番茄钟记录实体创建
- **WHEN** 创建番茄钟记录实体时
- **THEN** 实体包含字段：id, startTime, endTime, duration, restDuration, status, whiteNoiseType

#### Scenario: 白噪声配置实体创建
- **WHEN** 创建白噪声配置实体时
- **THEN** 实体包含字段：id, type, name, resourcePath, isDefault, volume

### Requirement: 数据访问对象（DAO）
应用必须（SHALL）为数据库操作提供 DAO 接口。

#### Scenario: HabitDao 操作
- **WHEN** 访问习惯数据时
- **THEN** HabitDao 提供方法：insert, update, delete, getAll, getById, getEnabled
- **AND** 方法返回 Flow 以支持响应式数据访问

#### Scenario: HabitRecordDao 操作
- **WHEN** 访问习惯记录数据时
- **THEN** HabitRecordDao 提供方法：insert, update, delete, getByHabitId, getByDateRange
- **AND** 方法支持按习惯和日期范围查询

#### Scenario: PomodoroRecordDao 操作
- **WHEN** 访问番茄钟记录数据时
- **THEN** PomodoroRecordDao 提供方法：insert, update, delete, getByDateRange, getStatistics
- **AND** 方法支持统计查询

#### Scenario: WhiteNoiseConfigDao 操作
- **WHEN** 访问白噪声配置数据时
- **THEN** WhiteNoiseConfigDao 提供方法：insert, update, delete, getAll, getDefault
- **AND** 方法支持默认配置检索

### Requirement: 数据库索引
应用必须（SHALL）为频繁查询的字段创建索引。

#### Scenario: 习惯记录索引
- **WHEN** 查询习惯记录时
- **THEN** habitId 和 checkInTime 字段上存在索引
- **AND** 查询性能得到优化

#### Scenario: 番茄钟记录索引
- **WHEN** 查询番茄钟记录时
- **THEN** startTime 字段上存在索引
- **AND** 统计查询性能得到优化
