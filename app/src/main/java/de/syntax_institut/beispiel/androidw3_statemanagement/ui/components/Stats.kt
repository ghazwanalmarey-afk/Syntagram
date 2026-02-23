package de.syntax_institut.komponentenkatalog.ui.components

import android.os.StatFs
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.beispiel.androidw3_statemanagement.model.StatsData

@Composable

fun Stats(statsData: StatsData, modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "${statsData.count}",
            modifier = modifier,
                //.padding(8.dp),
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        //Spacer(Modifier.height(5.dp))
        Text(
            statsData.label ,
            modifier = modifier,
           // padding(8.dp),
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp
        )

    }
}

@Preview(showBackground = true)
@Composable
fun StatsLayout() {
 // val myStats= StatsData(count = 12443, label = "Post")
  //  Stats(statsData = myStats)
    Stats(statsData = StatsData(count = 2334, label = "Posts"))
}