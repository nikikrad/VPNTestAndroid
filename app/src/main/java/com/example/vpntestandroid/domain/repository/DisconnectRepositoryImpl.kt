package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.ui.vpn.Statuses
import javax.inject.Inject

class DisconnectRepositoryImpl @Inject constructor(

): DisconnectRepository {
    override suspend fun disconnect(): Statuses {
        return Statuses.Connecting
    }
}