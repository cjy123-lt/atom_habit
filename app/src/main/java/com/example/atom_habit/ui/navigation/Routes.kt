package com.example.atom_habit.ui.navigation

object Routes {
    const val HABIT_LIST = "habit_list"
    const val HABIT_DETAIL = "habit_detail/{habitId}"
    const val HABIT_CREATE = "habit_create"
    const val HABIT_EDIT = "habit_edit/{habitId}"
    const val POMODORO = "pomodoro"
    const val STATISTICS = "statistics"
    const val SETTINGS = "settings"

    fun habitDetail(habitId: Long) = "habit_detail/$habitId"
    fun habitEdit(habitId: Long) = "habit_edit/$habitId"
}
