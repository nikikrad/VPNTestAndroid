package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.ui.vpn.Statuses

interface CheckStatusUseCase {
    suspend operator fun invoke(): Statuses
}