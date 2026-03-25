package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.ui.vpn.Statuses

interface ConnectUseCase {
    suspend operator fun invoke(): Statuses
}