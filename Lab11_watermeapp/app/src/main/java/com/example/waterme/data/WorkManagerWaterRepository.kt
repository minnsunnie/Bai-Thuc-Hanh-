package com.example.waterme.data

import android.content.Context
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.waterme.model.Plant
import com.example.waterme.worker.WaterReminderWorker
import java.util.concurrent.TimeUnit

class WorkManagerWaterRepository(context: Context) : WaterRepository {
    private val workManager = WorkManager.getInstance(context)

    override val plants: List<Plant>
        get() = DataSource.plants

    override fun scheduleReminder(duration: Long, unit: TimeUnit, plantName: String) {
        // 1. Tạo biến data bằng Data.Builder với key là WaterReminderWorker.nameKey và value là plantName
        val data = Data.Builder()
            .putString(WaterReminderWorker.nameKey, plantName)
            .build()

        // 2. Tạo yêu cầu công việc một lần (OneTimeWorkRequest) kèm độ trễ và dữ liệu đầu vào
        val workRequestBuilder = OneTimeWorkRequestBuilder<WaterReminderWorker>()
            .setInitialDelay(duration, unit)
            .setInputData(data)
            .build()

        // 3. Gọi enqueueUniqueWork() với tên cây nối với thời lượng và chính sách REPLACE
        workManager.enqueueUniqueWork(
            plantName + duration,
            ExistingWorkPolicy.REPLACE,
            workRequestBuilder
        )
    }
}