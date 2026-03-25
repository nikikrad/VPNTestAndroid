package com.example.vpntestandroid.app.di.repository

import com.example.vpntestandroid.domain.repository.CheckStatusRepository
import com.example.vpntestandroid.domain.repository.CheckStatusRepositoryImpl
import com.example.vpntestandroid.domain.repository.ConnectRepository
import com.example.vpntestandroid.domain.repository.ConnectRepositoryImpl
import com.example.vpntestandroid.domain.repository.CountriesRepository
import com.example.vpntestandroid.domain.repository.CountriesRepositoryImpl
import com.example.vpntestandroid.domain.repository.DisconnectRepository
import com.example.vpntestandroid.domain.repository.DisconnectRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindCountriesRepository(repository: CountriesRepositoryImpl): CountriesRepository
    @Binds
    fun bindDisconnectRepository(repository: DisconnectRepositoryImpl): DisconnectRepository
    @Binds
    fun bindConnectRepositoryRepository(repository: ConnectRepositoryImpl): ConnectRepository
    @Binds
    fun bindCheckStatusRepositoryRepository(repository: CheckStatusRepositoryImpl): CheckStatusRepository
}