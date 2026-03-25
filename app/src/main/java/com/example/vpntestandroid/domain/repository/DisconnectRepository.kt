package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.ui.vpn.Statuses

interface DisconnectRepository {
    suspend fun disconnect(): Statuses
}