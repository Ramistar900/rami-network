package com.rami.network

import android.app.Application

class RamiNetworkRemoteIconApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        RemoteAppIconSync.initialize(this)
    }
}
