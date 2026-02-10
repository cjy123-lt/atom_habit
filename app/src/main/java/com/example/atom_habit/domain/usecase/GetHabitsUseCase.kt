package com.example.atom_habit.domain.usecase

import com.example.atom_habit.data.local.entity.HabitEntity
import com.example.atom_habit.data.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHabitsUseCase @Inject constructor(
    private val habitRepository: HabitRepository
) {
    operator fun invoke(): Flow<List<HabitEntity>> = habitRepository.getAll()
}
