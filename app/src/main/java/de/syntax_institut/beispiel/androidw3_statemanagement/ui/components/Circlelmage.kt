package de.syntax_institut.komponentenkatalog.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.syntax_institut.beispiel.androidw3_statemanagement.R
import de.syntax_institut.beispiel.androidw3_statemanagement.model.CircleImageData


@Composable
fun CircleImage(
   circleImageData: CircleImageData,
    size: Dp,
    modifier: Modifier = Modifier
) {
    // Schreibe deinen Code hier

    Image(
        painter = painterResource(id = circleImageData.imageInt),
        //R.drawable.man),
        contentDescription = " Picture for Man",
        contentScale = ContentScale.Crop,
        modifier = modifier.size(size).clip(CircleShape)
        //modifier = Modifier.clip(RoundedCornerShape(77.dp))

    )
}

@Preview(showBackground = true)
@Composable
private fun ProfileImagePreview() {
    // Preview erstellen

    CircleImage(
        modifier = Modifier,
        circleImageData = CircleImageData(
            imageInt = R.drawable.man3
        ), size = 100.dp

    )
}