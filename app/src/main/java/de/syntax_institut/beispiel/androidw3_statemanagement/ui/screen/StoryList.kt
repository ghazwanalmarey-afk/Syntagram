package de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.CircleImageData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.NameAcountData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.StoryItemData
import de.syntax_institut.komponentenkatalog.ui.components.CircleImage
import de.syntax_institut.komponentenkatalog.ui.components.StoryItem


@Composable
fun StoryList(modifier: Modifier = Modifier
              ,storyList: List<StoryItemData>) {


    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color.Red),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(storyList) { story ->
            StoryItem(storyItemData = story,
                )

        }
    }

}

@Preview(showBackground = true)
@Composable
fun StoryListLayout() {

    val myStories = listOf(
        StoryItemData(
            name = ("1"),
            imageResInt = (R.drawable.man1)
        ),
        StoryItemData(
            name = ("2"),
            imageResInt = (R.drawable.girl1)
        ),
        StoryItemData(
            name = ("3"),
            imageResInt = (R.drawable.man2)
        ),
        StoryItemData(
            name = ("sammme"),
            imageResInt = (R.drawable.girl2)
        ),
        StoryItemData(
            name = ("sammme"),
            imageResInt = (R.drawable.man3)
        ),
        StoryItemData(
            name = ("sammme"),
            imageResInt = (R.drawable.girl3)
        ),
        StoryItemData(
            name = ("sammme"),
            imageResInt = (R.drawable.man4)
        ),
        StoryItemData(
            name = ("sammme"),
            imageResInt = (R.drawable.girl4)
        ),

        )

    StoryList(storyList = myStories)
}