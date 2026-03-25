package com.example.vpntestandroid.ui.vpn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vpntestandroid.data.mapper.CountriesResponseToCountriesStateMapper
import com.example.vpntestandroid.domain.usecase.CheckStatusUseCase
import com.example.vpntestandroid.domain.usecase.ConnectUseCase
import com.example.vpntestandroid.domain.usecase.DisconnectUseCase
import com.example.vpntestandroid.domain.usecase.GetCountriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VpnViewModel @Inject constructor(
    private val getCountriesUseCase: GetCountriesUseCase,
    private val connectUseCase: ConnectUseCase,
    private val disconnectUseCase: DisconnectUseCase,
    private val checkStatusUseCase: CheckStatusUseCase,
    private val countriesResponseToCountriesStateMapper: CountriesResponseToCountriesStateMapper,
) : ViewModel() {

    private val _countriesState = MutableStateFlow<List<CountriesState>>(emptyList())
    private val _statusState = MutableStateFlow(Statuses.Disconnected)

    val uiState = combine(_statusState, _countriesState) { status, countries ->
        VpnUiState(countries, status)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = VpnUiState(emptyList(), Statuses.Disconnected)
    )

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val statusDeferred = async { checkStatusUseCase() }
            val countriesDeferred = async { getCountriesUseCase() }

            _statusState.value = statusDeferred.await()
            _countriesState.value =
                countriesResponseToCountriesStateMapper(countriesDeferred.await())
        }
    }

    fun onAction(action: VpnAction) {
        when (action) {
            VpnAction.ConnectClick -> {
                val currentStatus = _statusState.value
                when (currentStatus) {
                    Statuses.Disconnected -> startConnection()
                    Statuses.Connected -> startDisconnection()
                    Statuses.Connecting -> Unit
                }
            }

            VpnAction.HelpClick -> {

            }

            is VpnAction.SelectServer -> {
                _countriesState.update { currentList ->
                    currentList.map { country ->
                        country.copy(isSelected = country.name == action.country)
                    }
                }
            }

            VpnAction.SettingsClick -> {

            }
        }
    }

    private fun startConnection() {
        viewModelScope.launch(Dispatchers.IO) {
            _statusState.value = Statuses.Connecting
            connectUseCase()
            delay(2000)
            _statusState.value = Statuses.Connected
        }
    }

    private fun startDisconnection() {
        viewModelScope.launch {
            disconnectUseCase()
            _statusState.value = Statuses.Disconnected
        }
    }
}