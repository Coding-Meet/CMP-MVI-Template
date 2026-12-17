package com.example.cmp_mvi_template.core.platform.database

import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.web.WebWorkerSQLiteDriver
import com.example.cmp_mvi_template.core.data.local.AppDatabase
import com.example.cmp_mvi_template.core.data.local.DB_Name
import kotlinx.coroutines.Dispatchers
import org.w3c.dom.Worker
import kotlin.js.ExperimentalWasmJsInterop

@OptIn(ExperimentalWasmJsInterop::class)
private fun createSqliteWorker(): Worker =
    js("""new Worker(new URL("sqlite-web-worker/worker.js", import.meta.url))""")

actual fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    return Room.databaseBuilder<AppDatabase>(
        name = DB_Name,
    )
        .setDriver(WebWorkerSQLiteDriver(createSqliteWorker()))
        .setQueryCoroutineContext(Dispatchers.Default)
}
