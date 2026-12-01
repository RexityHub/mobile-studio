package com.mobilestudio

import android.app.Application
import com.mobilestudio.di.startKoin
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class MobileStudioApplication : Application() {
    private val supervisor = SupervisorJob()
    private val handler = CoroutineExceptionHandler { _, t -> android.util.Log.e("MobileStudio", "Uncaught", t) }
    val scope: CoroutineScope get() = kotlinx.coroutines.CoroutineScope(supervisor + handler)
    override fun onCreate() { super.onCreate(); startKoin(this) }
    override fun onTrimMemory(l: Int) { super.onTrimMemory(l) }
    override fun onLowMemory() { super.onLowMemory() }
}