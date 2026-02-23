package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ProfileBio(
    modifier: Modifier = Modifier,
    titel: String,
    text: String

) {
    Box(
        modifier = modifier
            .padding(8.dp)
            .background(color = Color.White)
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                titel,
                modifier = modifier.padding(8.dp),
                fontSize = 22.sp,
                fontStyle = FontStyle.Normal,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = text,
                modifier = modifier.padding(8.dp),
                fontSize = 20.sp,
                fontStyle = FontStyle.Normal,
                //fontFamily = FontFamily.
                fontWeight = FontWeight.Normal
            )
        }

    }
}


@Preview(showSystemUi = true)
@Composable
fun ProfileBioLayout() {
    ProfileBio(
        titel = "Ines Inflenzer | Entrereneur ✨ ",
        text = "Folge mir für super tolle Posts unglaubliche Reels und high quality lifestyle Tipps und Tricks"
    )
}
