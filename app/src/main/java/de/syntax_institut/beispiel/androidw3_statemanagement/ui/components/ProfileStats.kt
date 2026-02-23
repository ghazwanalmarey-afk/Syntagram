package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.model.StatsData

@Composable
fun ProfileStats() {
    Box(
        modifier = Modifier
            .padding(all = 8.dp)
           // .background(Color.White)
            //.fillMaxWidth(1f)
         //   .border(border = BorderStroke(width = 3.dp, color = Color.Black))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Stats(modifier = Modifier, statsData = StatsData(count = 123, label = "Posts"))
            Stats(modifier = Modifier, statsData = StatsData(count = 456, label = "Follower"))
            Stats(modifier = Modifier, statsData = StatsData(count = 789, label = "Folgt"))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileStatsLayout() {
    ProfileStats()
}

