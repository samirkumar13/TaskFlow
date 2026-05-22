package com.taskflow.app

import android.app.Application
import com.taskflow.app.data.TaskDatabase

class TaskFlowApp : Application() {

    val database: TaskDatabase by lazy {
        TaskDatabase.getDatabase(this)
    }
}
