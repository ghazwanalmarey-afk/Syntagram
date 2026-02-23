package de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.CircleImageData
import de.syntax_institut.komponentenkatalog.ui.components.CircleImage
import de.syntax_institut.komponentenkatalog.ui.components.HeaderLayout
import de.syntax_institut.komponentenkatalog.ui.components.PostCardLayout
import de.syntax_institut.komponentenkatalog.ui.components.ProfileBio
import de.syntax_institut.komponentenkatalog.ui.components.ProfileBioLayout
import de.syntax_institut.komponentenkatalog.ui.components.ProfileStats

@Composable
fun ProfilScreen() {
    Column() {
        Row(
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleImage(
                modifier = Modifier,
                size = 100.dp,
                circleImageData = CircleImageData(R.drawable.man1)
            )
            ProfileStats()
        }
        ProfileBioLayout()
        Row(modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
            ) {
            Button(onClick = {}){
                Text("Folgen")
            }
            Button(onClick = {}){
                Text("Nachricht")
            }


        }
        PostCardLayout()
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilScreenLayout() {
    ProfilScreen()
}