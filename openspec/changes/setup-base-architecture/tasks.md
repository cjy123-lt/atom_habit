## 1. 依赖配置
- [x] 1.1 更新 `gradle/libs.versions.toml` 添加 Room、Hilt、Navigation 版本
- [x] 1.2 更新 `app/build.gradle.kts` 添加必要依赖
- [x] 1.3 创建 `Application` 类并配置 Hilt

## 2. 数据库设置
- [x] 2.1 创建 `AppDatabase` 类
- [x] 2.2 创建基础 DAO 接口（HabitDao、HabitRecordDao、PomodoroRecordDao、WhiteNoiseConfigDao）
- [x] 2.3 创建基础 Entity 类（HabitEntity、HabitRecordEntity、PomodoroRecordEntity、WhiteNoiseConfigEntity）
- [x] 2.4 配置数据库迁移策略

## 3. 依赖注入配置
- [x] 3.1 创建 `DatabaseModule` 提供数据库实例
- [x] 3.2 创建 `RepositoryModule` 提供 Repository 实例
- [x] 3.3 创建 `UseCaseModule` 提供 UseCase 实例

## 4. 导航设置
- [x] 4.1 创建 `NavGraph` 定义导航路由
- [x] 4.2 创建基础屏幕占位符（HabitListScreen、PomodoroScreen、StatisticsScreen、SettingsScreen）
- [x] 4.3 配置底部导航栏

## 5. UI 基础组件
- [x] 5.1 更新主题颜色和字体配置
- [x] 5.2 创建通用组件（如 LoadingIndicator、ErrorView）
- [x] 5.3 配置深色模式支持

## 6. Repository 和 UseCase 基础结构
- [x] 6.1 创建 Repository 接口和实现的基础结构
- [x] 6.2 创建 UseCase 的基础结构
- [x] 6.3 配置 DataStore 用于应用配置存储

## 7. 测试和验证
- [x] 7.1 编写数据库单元测试
- [x] 7.2 验证 Hilt 依赖注入正常工作
- [x] 7.3 验证导航功能正常
