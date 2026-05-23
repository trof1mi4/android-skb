package com.example.myapplication.di

import android.content.Context
import com.example.myapplication.cache.FilterBadgeCache
import com.example.myapplication.data.db.FavoritesDatabase
import com.example.myapplication.data.db.FavoriteDao
import com.example.myapplication.data.preferences.FilterPreferences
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
    fun provideFilterBadgeCache(): FilterBadgeCache = FilterBadgeCache()

    @Provides
    @Singleton
    fun provideFilterPreferences(
        @ApplicationContext context: Context
    ): FilterPreferences = FilterPreferences(context)

    @Provides
    @Singleton
    fun provideFavoritesDatabase(
        @ApplicationContext context: Context
    ): FavoritesDatabase = FavoritesDatabase.create(context)

    @Provides
    fun provideFavoriteDao(db: FavoritesDatabase): FavoriteDao = db.favoriteDao()
}