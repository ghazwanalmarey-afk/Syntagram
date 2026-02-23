package de.syntax_institut.beispiel.androidw3_statemanagement.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.ProfilrImageData


@Composable
fun ProfileImage(profilrImageData: ProfilrImageData ){
    Image(painter=painterResource(profilrImageData.profileImage),

        contentDescription=" Picture for Man",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(55.dp).clip(CircleShape).scale(1.0f)


    )
}



@Preview(showBackground = true)
@Composable
private fun ProfileImageImagePreview() {

    ProfileImage(ProfilrImageData(R.drawable.man1))
}