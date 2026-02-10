## ADDED Requirements

### Requirement: Hilt 应用配置
应用必须（SHALL）使用 Hilt 进行依赖注入。

#### Scenario: Application 类设置
- **WHEN** 应用启动时
- **THEN** Application 类使用 @HiltAndroidApp 注解
- **AND** Hilt 被初始化

#### Scenario: Activity 注入
- **WHEN** MainActivity 被创建时
- **THEN** MainActivity 使用 @AndroidEntryPoint 注解
- **AND** 依赖项自动注入

### Requirement: 数据库模块
应用必须（SHALL）通过 Hilt 模块提供数据库实例。

#### Scenario: 数据库模块创建
- **WHEN** 需要数据库时
- **THEN** DatabaseModule 提供 AppDatabase 实例
- **AND** 数据库是单例

#### Scenario: DAO 提供
- **WHEN** 需要 DAO 时
- **THEN** DatabaseModule 提供 DAO 实例（HabitDao, HabitRecordDao, PomodoroRecordDao, WhiteNoiseConfigDao）
- **AND** DAO 从数据库实例创建

### Requirement: Repository 模块
应用必须（SHALL）通过 Hilt 模块提供 Repository 实例。

#### Scenario: Repository 模块创建
- **WHEN** 需要 Repository 时
- **THEN** RepositoryModule 提供 Repository 实例
- **AND** Repository 通过构造函数注入接收 DAO 依赖

#### Scenario: Repository 单例
- **WHEN** 多个组件需要相同的 Repository 时
- **THEN** Repository 实例是单例
- **AND** 状态在组件间共享

### Requirement: UseCase 模块
应用必须（SHALL）通过 Hilt 模块提供 UseCase 实例。

#### Scenario: UseCase 模块创建
- **WHEN** 需要 UseCase 时
- **THEN** UseCaseModule 提供 UseCase 实例
- **AND** UseCase 通过构造函数注入接收 Repository 依赖

#### Scenario: UseCase 作用域
- **WHEN** UseCase 被创建时
- **THEN** UseCase 不是单例（可以有多个实例）
- **AND** 每个 ViewModel 可以有自己独立的 UseCase 实例

### Requirement: DataStore 模块
应用必须（SHALL）通过 Hilt 模块提供 DataStore 实例。

#### Scenario: DataStore 模块创建
- **WHEN** 需要偏好设置时
- **THEN** DataStoreModule 提供 DataStore 实例
- **AND** DataStore 是单例

#### Scenario: 偏好设置访问
- **WHEN** 应用需要读写偏好设置时
- **THEN** DataStore 提供类型安全的偏好设置访问
- **AND** 偏好设置在应用重启后持久化
