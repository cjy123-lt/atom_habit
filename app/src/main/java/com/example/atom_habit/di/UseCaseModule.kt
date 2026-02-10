package com.example.atom_habit.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    // UseCase 通过 @Inject 构造函数由 Hilt 自动提供，无需单例
}
