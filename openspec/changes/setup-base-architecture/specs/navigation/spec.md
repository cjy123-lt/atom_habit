## ADDED Requirements

### Requirement: 导航图配置
应用必须（SHALL）使用 Navigation Compose 进行屏幕导航。

#### Scenario: 导航图初始化
- **WHEN** 应用启动时
- **THEN** NavGraph 使用定义的路由初始化
- **AND** 导航是类型安全的

#### Scenario: 路由定义
- **WHEN** 定义导航路由时
- **THEN** 路由包括：habit_list, habit_detail, habit_create, habit_edit, pomodoro, statistics, settings
- **AND** 每个路由都有唯一标识符

### Requirement: 底部导航栏
应用必须（SHALL）为主要屏幕提供底部导航栏。

#### Scenario: 底部导航显示
- **WHEN** 用户在主要屏幕上时
- **THEN** 底部导航栏显示标签：Habits（习惯）, Statistics（统计）, Pomodoro（番茄钟）, Settings（设置）
- **AND** 当前标签被高亮显示

#### Scenario: 标签间导航
- **WHEN** 用户点击底部导航中的标签时
- **THEN** 应用导航到对应的屏幕
- **AND** 导航动画流畅

### Requirement: 屏幕导航
应用必须（SHALL）支持相关屏幕之间的导航。

#### Scenario: 导航到习惯详情
- **WHEN** 用户在习惯列表中点击某个习惯时
- **THEN** 应用导航到习惯详情屏幕
- **AND** 习惯 ID 作为参数传递

#### Scenario: 导航到创建习惯
- **WHEN** 用户点击创建习惯按钮时
- **THEN** 应用导航到习惯创建屏幕
- **AND** 屏幕准备好接收输入

#### Scenario: 返回导航
- **WHEN** 用户点击返回按钮或手势时
- **THEN** 应用导航到上一个屏幕
- **AND** 导航状态被保留

### Requirement: 深链支持
应用必须（SHALL）支持关键屏幕的深链。

#### Scenario: 深链到习惯详情
- **WHEN** 应用接收到带有习惯 ID 的深链时
- **THEN** 应用直接导航到习惯详情屏幕
- **AND** 习惯数据被加载
