package com.utp.hackaton.data.db

import android.content.Context
import androidx.room.Room
import com.utp.hackaton.data.db.dao.EventDao
import com.utp.hackaton.data.db.dao.LocationDao
import com.utp.hackaton.data.db.dao.LogoDao
import com.utp.hackaton.data.db.dao.PartidoDao
import com.utp.hackaton.data.db.dao.UsuarioDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "mi_bd.db"
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }

    @Provides
    @Singleton
    fun provideUsuarioDao(db: AppDatabase): UsuarioDao {
        return db.usuarioDao()
    }

    @Provides
    @Singleton
    fun provideLocationDao(db: AppDatabase): LocationDao {
        return db.locationDao()
    }

    @Provides
    @Singleton
    fun provideEventDao(db: AppDatabase): EventDao {
        return db.eventDao()
    }
    @Provides
    @Singleton
    fun partidoDao(db: AppDatabase): PartidoDao {
        return db.partidoDao()
    }

    @Provides
    @Singleton
    fun logoDao(db: AppDatabase): LogoDao {
        return db.logoDao()
    }

}