package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.beispiel.androidw3_statemanagement.model.AppNameData

@Composable
fun AppName(
    modifier: Modifier = Modifier,name: AppNameData
) {
    // Schreibe hier deinen Code
    Text(name.appNamw,
        modifier = Modifier.alpha(0.7f)
            // .background(color = Color.LightGray)
            .padding(8.dp)
        ,fontSize = 25.sp,
        color = Color.Black,
        fontFamily = FontFamily.Cursive,
        fontStyle = FontStyle.Italic,
        fontWeight = FontWeight.Bold,
    )
}

@Preview(showBackground = true)
@Composable
private fun AppNameTextPreview() {
    AppName(modifier = Modifier, AppNameData(appNamw = "Syntagram"))
}