package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.ui.vpn.Statuses

interface DisconnectUseCase {
    suspend operator fun invoke(): Statuses
}