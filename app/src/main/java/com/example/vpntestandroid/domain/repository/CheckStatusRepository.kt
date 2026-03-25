package com.example.vpntestandroid.domain.repository

import com.example.vpntestandroid.ui.vpn.Statuses

interface CheckStatusRepository {
    suspend fun checkStatus(): Statuses
}