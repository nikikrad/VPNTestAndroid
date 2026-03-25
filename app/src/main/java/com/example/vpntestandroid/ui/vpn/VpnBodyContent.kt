package com.example.vpntestandroid.ui.vpn

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.vpntestandroid.R

@Composable
fun VpnBodyContent(
    modifier: Modifier = Modifier,
    state: VpnUiState,
    onAction: (VpnAction) -> Unit,
) {
    Column(
        modifier = modifier,
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp, top = 10.dp),
            painter = painterResource(R.drawable.world_map),
            contentDescription = "map",
        )
        Text(
            modifier = Modifier.padding(start = 16.dp),
            text = "Select Server:"
        )
        CountriesGrid(
            items = state.countries,
            onAction = onAction
        )

    }
}

@Composable
private fun CountriesGrid(
    modifier: Modifier = Modifier,
    items: List<CountriesState>,
    onAction: (VpnAction) -> Unit
) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            CountryItem(
                item = item,
                onAction = onAction
            )
        }
    }
}

@Composable
private fun CountryItem(
    item: CountriesState,
    onAction: (VpnAction) -> Unit
) {
    val backgroundColor = if (item.isSelected) Color.Green else Color.Gray

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(backgroundColor)
            .clickable {
                onAction(VpnAction.SelectServer(item.name))
            }
            .padding(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.flag,
            contentDescription = "flag",
            modifier = Modifier
                .size(32.dp)
                .padding(start = 5.dp),
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = item.name,
        )
    }
}

