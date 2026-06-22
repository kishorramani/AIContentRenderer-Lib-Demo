package com.kishorramani.aicontentrenderer

import android.app.Application
import com.kishorramani.aicontentrenderer.library.di.libraryModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.dsl.module

import com.kishorramani.aicontentrenderer.library.ui.AiRegistry
import androidx.compose.material3.Text
import androidx.compose.material3.ElevatedCard
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class AIContentApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Register custom component
        AiRegistry.register("weather") { params ->
            ElevatedCard {
                Text(
                    text = "Weather in ${params["location"] ?: "Unknown"}: ${params["temp"] ?: "--"}°C",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        startKoin {
            androidLogger()
            androidContext(this@AIContentApplication)
            modules(appModule, libraryModule)
        }
    }
}

val appModule = module {
    // App specific dependencies
}
