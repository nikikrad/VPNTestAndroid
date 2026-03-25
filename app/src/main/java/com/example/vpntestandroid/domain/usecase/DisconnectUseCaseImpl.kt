package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.ui.vpn.Statuses
import javax.inject.Inject

class DisconnectUseCaseImpl @Inject constructor(

): DisconnectUseCase {
    override suspend fun invoke(): Statuses {
        return Statuses.Connecting
    }
}