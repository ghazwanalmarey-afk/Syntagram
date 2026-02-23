package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.CircleImageData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.NameAcountData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.StoryItemData
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.components.NameAcount


@Composable
fun StoryItem(
   storyItemData: StoryItemData,
    modifier: Modifier = Modifier
) {
    val colorList = listOf(
        Color(0xFFEE2A7B),
        Color(0xfff9ed32),
        Color(0xFF002AFF),
        Color(0xFFEE2A7B),

        )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = modifier
                .size(100.dp)
                .border(
                    width = 6.dp,
                    //For Colored Border
                    brush = Brush.sweepGradient(colorList), shape = CircleShape
                )
                .padding(6.dp)
                .background(Color.White, shape = CircleShape)
                .padding(4.dp)
        ) {
            CircleImage(
                modifier = modifier,
                circleImageData = CircleImageData(
                    imageInt = storyItemData.imageResInt
                ), size = 100.dp
            )
        }
        NameAcount(NameAcountData(nameAcount = storyItemData.name))

    }
}
@Preview(showBackground = true)
@Composable
fun StoryItemLayout() {
    Row(modifier = Modifier.padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
        StoryItem(
            storyItemData = StoryItemData(name ="sam", imageResInt =
                R.drawable.man4)
        )
        StoryItem(
            storyItemData = StoryItemData(name ="man", imageResInt =
                R.drawable.man1)
        )
        StoryItem(
            storyItemData = StoryItemData(name ="Sandra", imageResInt =
                R.drawable.girl3)
        )
    }



}


