package com.example.vpntestandroid.app.di.usecase

import com.example.vpntestandroid.domain.usecase.CheckStatusUseCase
import com.example.vpntestandroid.domain.usecase.CheckStatusUseCaseImpl
import com.example.vpntestandroid.domain.usecase.ConnectUseCase
import com.example.vpntestandroid.domain.usecase.ConnectUseCaseImpl
import com.example.vpntestandroid.domain.usecase.DisconnectUseCase
import com.example.vpntestandroid.domain.usecase.DisconnectUseCaseImpl
import com.example.vpntestandroid.domain.usecase.GetCountriesUseCase
import com.example.vpntestandroid.domain.usecase.GetCountriesUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {
    @Binds
    fun bindGetCountriesUseCase(useCase: GetCountriesUseCaseImpl): GetCountriesUseCase

    @Binds
    fun bindConnectUseCase(useCase: ConnectUseCaseImpl): ConnectUseCase

    @Binds
    fun bindDisconnectUseCase(useCase: DisconnectUseCaseImpl): DisconnectUseCase

    @Binds
    fun bindCheckStatusUseCaseUseCase(useCase: CheckStatusUseCaseImpl): CheckStatusUseCase
}