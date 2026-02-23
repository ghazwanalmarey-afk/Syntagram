package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Comment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.NameAcountData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.PostCardData
import de.syntax_institut.beispiel.androidw3_statemanagement.model.ProfilrImageData
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.components.NameAcount
import de.syntax_institut.beispiel.androidw3_statemanagement.ui.components.ProfileImage

@Composable
fun PostCard(postCardData: PostCardData) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                //um die Box je nach Inhalt zu verkleinern oder zu vergrößern
                .wrapContentHeight()
                .background(color = Color.LightGray)

        ) {
            Image(
                // painter = painterResource(R.drawable.berg1),
                painter = painterResource(postCardData.imagePost),
                contentDescription = "Picture for Cloud",
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter),
                contentScale = ContentScale.FillWidth
            )
            Row(
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.1f))
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                // .padding(44.dp)
                , verticalAlignment = Alignment.CenterVertically
            ) {

                ProfileImage(profilrImageData = ProfilrImageData(postCardData.imageProfile))
                Spacer(modifier = Modifier.padding(8.dp))
                NameAcount(nameAcountData = NameAcountData(postCardData.namePerson))

                //"Sonja Sonnig")
            }
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(color = Color.LightGray)
                    .padding(8.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(

                    ) {
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = "Bar Chat Icon",
                            modifier = Modifier.padding(4.dp)

                        )
                        Text(
                            "${postCardData.barChart}",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favorite Icon",
                            modifier = Modifier.padding(4.dp)
                        )
                        Text(
                            "${postCardData.favorite}",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Comment,
                            contentDescription = "Comment Icon",
                            modifier = Modifier.padding(4.dp)
                        )
                        Text(
                            "${postCardData.comment}",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                }
                Text("02.02.2026", fontSize = 18.sp)


            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun PostCardLayout() {
    Column() {
        PostCard(
            PostCardData(
                imageProfile = R.drawable.man1,
                namePerson = "saad",
                imagePost = R.drawable.cloud,
                barChart = 1234, favorite = 5677, comment = 576
            )
        )
        PostCard(
            PostCardData(
                imageProfile = R.drawable.girl1,
                namePerson = "sandra",
                imagePost = R.drawable.berg1,
                barChart = 1234, favorite = 5677, comment = 576
            )
        )
        PostCard(
            PostCardData(
                imageProfile = R.drawable.man1,
                namePerson = "saad",
                imagePost = R.drawable.cloud,
                barChart = 1234, favorite = 5677, comment = 576
            )
        )
        PostCard(
            PostCardData(
                imageProfile = R.drawable.girl1,
                namePerson = "sandra",
                imagePost = R.drawable.berg1,
                barChart = 1234, favorite = 5677, comment = 576
            )
        )
    }

}