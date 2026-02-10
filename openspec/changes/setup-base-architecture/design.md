# Design: 基础架构设计

## Context
Atom Habit 是一个 Android 应用，需要建立清晰的分层架构，支持后续的功能扩展。项目采用 MVVM + Repository + UseCase 模式，使用 Jetpack Compose 构建 UI。

## Goals / Non-Goals

### Goals
- 建立清晰的分层架构（Data、Domain、UI）
- 配置 Room 数据库支持本地数据持久化
- 使用 Hilt 实现依赖注入，提高可测试性
- 使用 Navigation Compose 实现页面导航
- 建立可复用的基础组件

### Non-Goals
- 不实现具体业务功能（将在后续提案中实现）
- 不实现网络请求（当前版本仅支持本地数据）
- 不实现复杂的动画效果（基础动画即可）

## Decisions

### Decision: 使用 Room 作为本地数据库
**理由**：
- Room 是 Android 官方推荐的数据库解决方案
- 提供编译时 SQL 验证
- 与 LiveData 和 Flow 良好集成
- 支持数据库迁移

**替代方案**：SQLite 直接使用、Realm
**选择原因**：Room 更符合 Android 开发最佳实践

### Decision: 使用 Hilt 进行依赖注入
**理由**：
- Hilt 是 Dagger 的简化版本，更易使用
- 与 Android 组件生命周期良好集成
- 减少样板代码
- 提高代码可测试性

**替代方案**：Koin、手动依赖注入
**选择原因**：Hilt 是官方推荐方案，社区支持好

### Decision: 使用 Navigation Compose
**理由**：
- 与 Jetpack Compose 原生集成
- 类型安全的导航
- 支持深层链接
- 支持动画过渡

**替代方案**：手动 Intent、第三方导航库
**选择原因**：官方推荐，与 Compose 完美集成

### Decision: 分层架构（Data/Domain/UI）
**理由**：
- 清晰的职责分离
- 易于测试和维护
- 符合 Clean Architecture 原则
- 便于后续扩展

**结构**：
```
data/          # 数据层（Repository、DataSource）
domain/        # 领域层（Model、UseCase）
ui/            # UI 层（Screen、ViewModel、Component）
```

## Risks / Trade-offs

### Risk: 过度设计
**缓解措施**：遵循"简单优先"原则，只在必要时添加抽象层

### Risk: 数据库迁移复杂
**缓解措施**：使用 Room 的 Migration 机制，版本号从 1 开始

### Trade-off: Hilt 学习曲线
**权衡**：初期配置稍复杂，但长期维护成本更低

## Migration Plan
- 新项目，无需迁移
- 数据库版本从 1 开始
- 后续功能将基于此架构扩展

## Open Questions
- [ ] 是否需要支持数据导出/导入功能？（后续决定）
- [ ] 是否需要云同步功能？（后续决定）
