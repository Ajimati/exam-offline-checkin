package com.example.exam.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("exam-offline-checkin", "engine ready=$ok ($message)") }
    }
}
