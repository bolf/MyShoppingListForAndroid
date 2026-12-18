package me.blf.myshoppinglist

import android.app.Application
import me.blf.myshoppinglist.di.AppContainer

class MyShoppingListApp: Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}