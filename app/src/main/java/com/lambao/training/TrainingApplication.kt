package com.lambao.training

import android.app.Application
import com.lambao.training.di.dataModule
import com.lambao.training.di.domainModule
import com.lambao.training.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

/**
 * Application class for initializing Koin DI
 * Following Clean Architecture with proper dependency injection
 */
class TrainingApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Initialize Koin
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@TrainingApplication)
            modules(
                dataModule,
                domainModule,
                presentationModule
            )
        }
    }
}
