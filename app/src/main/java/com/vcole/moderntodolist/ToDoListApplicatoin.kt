package com.vcole.moderntodolist

import android.app.Application
import com.vcole.moderntodolist.data.AppContainer
import com.vcole.moderntodolist.data.AppDataContainer

class ToDoListApplication : Application() {

    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
