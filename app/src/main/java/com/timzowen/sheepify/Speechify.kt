package com.timzowen.sheepify

import android.app.Application
import com.timzowen.sheepify.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class Speechify : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@Speechify)
            modules(appModule)
        }
    }
}