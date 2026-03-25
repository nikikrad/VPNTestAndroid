package com.example.vpntestandroid.ui.vpn

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.vpntestandroid.R

@Composable
fun VpnScreenRoute(
    modifier: Modifier,
    viewModel: VpnViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsState()

    VpnScreen(
        modifier = modifier,
        state = state,
        onAction = viewModel::onAction,
    )
}

@Composable
fun VpnScreen(
    modifier: Modifier,
    state: VpnUiState,
    onAction: (VpnAction) -> Unit,
) {
    Column(modifier) {
        Header(
            modifier = Modifier,
            onAction = onAction,
        )
        VpnBodyContent(
            modifier = Modifier,
            state = state,
            onAction = onAction,
        )
        Spacer(modifier = Modifier.weight(1f))
        VpnFooterContent(
            modifier = Modifier,
            state = state,
            onAction = onAction,
        )
    }
}

@Composable
private fun Header(
    modifier: Modifier = Modifier,
    onAction: (VpnAction) -> Unit,
) {
    Row(
        modifier = modifier.padding(16.dp)
    ) {
        Image(
            modifier = Modifier
                .size(24.dp)
                .clickable {
                    onAction(VpnAction.SettingsClick)
                },
            painter = painterResource(R.drawable.ic_settings),
            contentDescription = "Settings",
            colorFilter = ColorFilter.tint(Color.Gray)
        )

        Spacer(modifier = Modifier.weight(1f))

        Image(
            modifier = Modifier
                .size(24.dp)
                .clickable {
                    onAction(VpnAction.HelpClick)
                },
            painter = painterResource(R.drawable.ic_help),
            contentDescription = "Help",
            colorFilter = ColorFilter.tint(Color.Gray)
        )
    }
}