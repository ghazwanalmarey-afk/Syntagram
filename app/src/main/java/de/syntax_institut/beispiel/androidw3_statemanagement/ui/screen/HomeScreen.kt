package de.syntax_institut.beispiel.androidw3_statemanagement.ui.screen

import android.R.attr.contentDescription
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.komponentenkatalog.ui.components.HeaderLayout
import de.syntax_institut.komponentenkatalog.ui.components.PostCardLayout
import de.syntax_institut.komponentenkatalog.ui.components.StoryItemLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(){
    var isProfileView by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            TopAppBar(title = {  HeaderLayout()})
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                isProfileView !=isProfileView

            }
            ){
                Icon(imageVector =
                    if (isProfileView)
                        Icons.Default.Home else
                            Icons.Default.Person ,
                    contentDescription=" Switch Screen",

                    )
            }
        }
    )
    {
        innerPadding -> Column(modifier = Modifier.padding(innerPadding)) {
            if (isProfileView){
                ProfilScreenLayout()
            }else {

                StoryItemLayout()
                PostCardLayout()
            }



    }
    }
 }
@Preview(showBackground = true)
@Composable
fun HomeScreenLayout(){
    HomeScreen()
}