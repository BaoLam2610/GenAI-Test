package com.lambao.training

import android.app.Application
import com.lambao.training.di.networkModule
import com.lambao.training.di.repositoryModule
import com.lambao.training.di.useCaseModule
import com.lambao.training.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TrainingApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidLogger()
            androidContext(this@TrainingApplication)
            modules(
                networkModule,
                repositoryModule,
                useCaseModule,
                viewModelModule
            )
        }
    }
}
