package com.example.cmp_mvi_template.core.platform.database

import androidx.room3.RoomDatabase
import com.example.cmp_mvi_template.core.data.local.AppDatabase

expect fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase>

fun getAppDatabase(): AppDatabase {
    return getDatabaseBuilder().build()
}
