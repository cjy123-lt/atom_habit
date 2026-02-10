## 1. 数据模型实现
- [ ] 1.1 实现 Habit 领域模型（包含所有字段和验证逻辑）
- [ ] 1.2 实现 HabitRecord 领域模型
- [ ] 1.3 实现 HabitEntity 和 HabitRecordEntity（Room 实体）
- [ ] 1.4 实现数据模型之间的转换函数（Entity <-> Domain Model）

## 2. Repository 实现
- [ ] 2.1 实现 HabitRepository 接口和实现类
- [ ] 2.2 实现习惯 CRUD 操作（create, update, delete, getAll, getById）
- [ ] 2.3 实现打卡记录操作（checkIn, getRecordsByHabit, getRecordsByDateRange）
- [ ] 2.4 实现基础统计查询（完成率、连续天数）

## 3. UseCase 实现
- [ ] 3.1 实现 CreateHabitUseCase
- [ ] 3.2 实现 UpdateHabitUseCase
- [ ] 3.3 实现 DeleteHabitUseCase
- [ ] 3.4 实现 CheckInHabitUseCase
- [ ] 3.5 实现 GetHabitStatisticsUseCase

## 4. ViewModel 实现
- [ ] 4.1 实现 HabitListViewModel（管理习惯列表状态）
- [ ] 4.2 实现 HabitDetailViewModel（管理习惯详情和打卡记录）
- [ ] 4.3 实现 HabitCreateEditViewModel（管理创建/编辑表单状态）

## 5. UI 实现
- [ ] 5.1 实现 HabitListScreen（习惯列表页面）
- [ ] 5.2 实现 HabitDetailScreen（习惯详情页面）
- [ ] 5.3 实现 HabitCreateScreen（创建习惯页面）
- [ ] 5.4 实现 HabitEditScreen（编辑习惯页面）
- [ ] 5.5 实现习惯卡片组件（HabitCard）
- [ ] 5.6 实现打卡按钮组件（CheckInButton）

## 6. 表单验证
- [ ] 6.1 实现习惯名称验证（必填、最大长度50字符）
- [ ] 6.2 实现目标频率和次数验证
- [ ] 6.3 实现提醒时间验证（可选）
- [ ] 6.4 实现打卡备注验证（最大200字符）

## 7. 统计功能
- [ ] 7.1 实现完成率计算逻辑
- [ ] 7.2 实现连续打卡天数计算逻辑
- [ ] 7.3 在习惯详情页显示统计数据

## 8. 测试
- [ ] 8.1 编写 Repository 单元测试
- [ ] 8.2 编写 UseCase 单元测试
- [ ] 8.3 编写 ViewModel 单元测试
- [ ] 8.4 编写 UI 组件测试
