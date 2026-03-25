package com.example.vpntestandroid.ui.vpn

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VpnFooterContent(
    modifier: Modifier = Modifier,
    state: VpnUiState,
    onAction: (VpnAction) -> Unit,
) {
    val isSomeCountrySelected = state.countries.any { it.isSelected }

    val isInteractionEnabled = state.status != Statuses.Connecting &&
            (state.status == Statuses.Connected || isSomeCountrySelected)

    val (buttonText, buttonColor) = when (state.status) {
        Statuses.Disconnected -> "Connect" to Color.Green
        Statuses.Connecting -> "Connecting..." to Color.Yellow
        Statuses.Connected -> "Disconnect" to Color.Red
    }

    val (textStatus, textColor) = when (state.status) {
        Statuses.Disconnected -> "Disconnected" to Color.Red
        Statuses.Connecting -> "" to Color.Red
        Statuses.Connected -> "Connected" to Color.Green
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.padding(bottom = 8.dp),
            text = textStatus,
            color = textColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(
                    color = if (isInteractionEnabled) buttonColor else buttonColor.copy(
                        alpha = 0.5f
                    )
                )
                .clickable(enabled = isInteractionEnabled) {
                    onAction(VpnAction.ConnectClick)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                modifier = Modifier.padding(32.dp),
                text = buttonText,
                fontSize = 26.sp,
                color = Color.Black,
            )
        }
    }
}