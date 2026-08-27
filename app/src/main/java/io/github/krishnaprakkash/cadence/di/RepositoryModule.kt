package io.github.krishnaprakkash.cadence.di

import io.github.krishnaprakkash.cadence.data.repository.CategoryRepository
import io.github.krishnaprakkash.cadence.data.repository.CategoryRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.krishnaprakkash.cadence.data.repository.HabitRepository
import io.github.krishnaprakkash.cadence.data.repository.HabitRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    abstract fun bindHabitRepository(
        impl: HabitRepositoryImpl
    ): HabitRepository
}