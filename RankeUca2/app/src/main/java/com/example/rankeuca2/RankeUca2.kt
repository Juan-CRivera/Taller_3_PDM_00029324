package com.example.rankeuca2

import android.app.Application
import com.example.rankeuca2.data.AppProvider

class RankeUca2Application : Application() {
    val appProvider by lazy { AppProvider(this) }
}