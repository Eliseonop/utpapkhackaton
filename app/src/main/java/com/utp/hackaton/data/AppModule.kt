package com.utp.hackaton.data

import android.content.Context
import com.utp.hackaton.MyApp
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    fun provideContext(app: MyApp): Context = app.applicationContext

}