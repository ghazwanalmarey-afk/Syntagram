package de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.PostCardData
import de.syntax_institut.komponentenkatalog.ui.components.PostCard

@Composable
fun PostCardList(modifier: Modifier = Modifier,
                 postList: List<PostCardData>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(postList) { post ->
            PostCard(postCardData = post)

        }


    }
}


@Preview(showBackground = true)
@Composable
fun PostCardListLayout() {
    val posts = listOf(
        PostCardData(
            imageProfile = R.drawable.man1,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
        PostCardData(
            imageProfile = R.drawable.man2,
            namePerson = "ghazwan",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
        PostCardData(
            imageProfile = R.drawable.man3,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876
        ),
        PostCardData(
            imageProfile = R.drawable.man4,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
        PostCardData(
            imageProfile = R.drawable.man5,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
        PostCardData(
            imageProfile = R.drawable.man6,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
        PostCardData(
            imageProfile = R.drawable.man7,
            namePerson = "sammmm",
            imagePost = R.drawable.cloud,
            barChart = 12233,
            favorite = 44565,
            comment = 98876

        ),
    )

    PostCardList(postList = posts)
}
