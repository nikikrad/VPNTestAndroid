package com.example.vpntestandroid.ui.vpn

sealed class VpnAction {
    object SettingsClick: VpnAction()
    object HelpClick: VpnAction()
    data class SelectServer(val country: String): VpnAction()
    object ConnectClick: VpnAction()
}