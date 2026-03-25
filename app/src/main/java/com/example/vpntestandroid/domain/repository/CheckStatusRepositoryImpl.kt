package com.example.vpntestandroid.domain.repository

import android.content.SharedPreferences
import com.example.vpntestandroid.ui.vpn.Statuses
import javax.inject.Inject

class CheckStatusRepositoryImpl @Inject constructor(
    private val prefs: SharedPreferences
): CheckStatusRepository {

    override suspend fun checkStatus(): Statuses {
        val isConnected = prefs.getBoolean("connected", false)

        return if (isConnected) Statuses.Connected else Statuses.Disconnected
    }
}