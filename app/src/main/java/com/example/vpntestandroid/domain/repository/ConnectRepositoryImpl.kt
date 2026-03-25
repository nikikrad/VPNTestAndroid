package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.ui.vpn.Statuses
import javax.inject.Inject

class ConnectRepositoryImpl @Inject constructor(

): ConnectRepository {
    override suspend fun connect(): Statuses {
        return Statuses.Connecting
    }
}