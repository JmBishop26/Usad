package dev.jmbishop.usad.features.trip.display.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.ExpandableListComponent
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadEmptyScreen
import dev.jmbishop.usad.core.ui.components.UsadTabComponent
import dev.jmbishop.usad.features.trip.display.state.TripUIState
import dev.jmbishop.usad.features.trip.display.ui.enums.TripFilter


@Composable
fun TripComponent(
    modifier: Modifier = Modifier,
    state: TripUIState.Success,
    onStartTripClick: (Boolean) -> Unit,
) {
    var selectedFilter by remember {
        mutableStateOf(TripFilter.ALL)
    }

    val allTripModeList = state.allTripModelList
    val gpsTripModeList = state.gpsTripModelList
    val manualTripModeList = state.manualTripModelList

    val filteredTripList = when (selectedFilter) {
        TripFilter.ALL -> allTripModeList
        TripFilter.GPS -> gpsTripModeList
        TripFilter.MANUAL -> manualTripModeList
    }

    Column(
        modifier = modifier.padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = "Your Trips",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                )

                Text(
                    text = "Track and review your journeys.",
                    style = MaterialTheme.typography.labelMedium
                )
            }

            IconButton(
                onClick = { onStartTripClick(true) },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Trip"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        UsadTabComponent(
            tabs = TripFilter.entries,
            selectedTab = selectedFilter,
            onTabSelected = {
                selectedFilter = it
            },
            tabLabel = { filter ->
                when (filter) {
                    TripFilter.ALL -> "ALL (${allTripModeList.size})"
                    TripFilter.GPS -> "GPS (${gpsTripModeList.size})"
                    TripFilter.MANUAL -> "MANUAL (${manualTripModeList.size})"
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredTripList.isEmpty()) {
            UsadEmptyScreen(
                heading = "No trips available to display",
                body = "Start tracking or manually record a trip to see your trip history here.",
                action = {
                    UsadButton(
                        text = "Start Trip",
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Start Trip"
                            )
                        },
                        onClick = { onStartTripClick(true) }
                    )
                },
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    ExpandableListComponent(
                        items = filteredTripList,
                        itemKey = { it.id }
                    ) { trip, _, _ ->
                        TripCard(
                            trip = trip,
                            preferredDistanceUnit = state.preferredDistanceUnit,
                            onClick = {}
                        )
                    }
                }
            }
        }
    }
}

