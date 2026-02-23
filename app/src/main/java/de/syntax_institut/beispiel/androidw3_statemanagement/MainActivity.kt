package de.syntax_institut.beispiel.androidw3_statemanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.beispiel.androidw3_statemanagement.model.PostCardData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.StoryItemData
import de.syntax_institut.beispiel.androidw3_statemanagement.tag1.ScaffoldExample
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen.PostCardList
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen.StoryList
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.theme.AndroidW3_StateManagementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidW3_StateManagementTheme {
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


                Column(modifier = Modifier.fillMaxSize()) {
              // StoryList(storyList = myStories)
                   //    PostCardList(modifier = Modifier, postList =posts )

                    }
               // ScaffoldExample()
            }
        }
    }}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidW3_StateManagementTheme {
        Greeting("Android")
    }
}