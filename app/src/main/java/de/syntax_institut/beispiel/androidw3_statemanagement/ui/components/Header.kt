package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.beispiel.androidw3_statemanagement.model.HeaderDataClass


@Composable
fun Header(modifier: Modifier = Modifier,
            headerDataClass: HeaderDataClass
           ) {

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        //AppNameText(modifier= Modifier,
           // AppName("Syntagram"))
        Text(
            headerDataClass.nameApp,
            modifier = Modifier.alpha(0.7f)
                    .padding(8.dp),
                fontSize = 25.sp,
                color = Color.Black,
                fontFamily = FontFamily.Cursive,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
            
            )
        Row(

        ) {

                Icon(
                    imageVector = Icons.Default.ChatBubbleOutline,
                    contentDescription = null,
                    modifier = modifier.size(20.dp),
                    tint = Color.DarkGray
                )
            Spacer(modifier= Modifier.width(16.dp))

                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    modifier = modifier.size(20.dp),
                    tint = Color.DarkGray
                )
            }

    }
}


@Preview(showBackground = true)
@Composable
fun HeaderLayout() {
    Header(modifier = Modifier,

        headerDataClass = HeaderDataClass("Syntagram"))
}