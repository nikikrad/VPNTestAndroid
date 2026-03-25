package com.example.vpntestandroid.ui.vpn

data class VpnUiState(
    val countries: List<CountriesState>,
    val status: Statuses = Statuses.Disconnected,
)

data class CountriesState(
    val flag: String,
    val name: String,
    val isSelected: Boolean = false,
)

enum class Statuses{
    Disconnected, Connecting, Connected
}

enum class Countries{
    Germany, Japan, US, Netherlands
}