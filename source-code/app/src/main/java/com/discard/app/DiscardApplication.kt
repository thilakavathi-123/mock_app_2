package com.discard.app

import android.app.Application
import com.discard.app.di.AppContainer

class DiscardApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}
