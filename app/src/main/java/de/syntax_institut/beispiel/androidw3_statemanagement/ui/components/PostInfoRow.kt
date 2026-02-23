package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Comment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PostInfoRow(
    modifier: Modifier = Modifier,
    view: String,
    like: String,
    comment: String,
    date: String

) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        InfoItem(
            icon = Icons.Default.BarChart,
            text = view
        )
        Spacer(modifier.width(16.dp))
        InfoItem(
            icon = Icons.Default.Favorite,
            text =like
        )
        Spacer(modifier.width(16.dp))
        InfoItem(
            icon = Icons.Default.Comment,
            text = comment
        )
        Spacer(modifier.weight(1f))
        Text(text = date, fontSize = 14.sp, color = Color.Gray)

    }

}


@Composable
fun InfoItem(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = modifier.size(20.dp), tint = Color.DarkGray
        )
        Spacer(modifier.width(4.dp))
        Text(text = text, fontSize = 14.sp)

    }
}

@Preview(showBackground = true)
@Composable
fun PostInfoRowLayout(){
    PostInfoRow(
        view = "13332",
        like = "14444",
        comment = "500",
        date = "11.12.2026",
    )
}