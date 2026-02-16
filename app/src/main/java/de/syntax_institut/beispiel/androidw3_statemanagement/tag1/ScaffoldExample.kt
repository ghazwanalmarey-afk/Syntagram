package de.syntax_institut.beispiel.androidw3_statemanagement.tag1

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample(
    modifier: Modifier = Modifier
) {

    var helloToggle: Boolean by remember { mutableStateOf(true) }
    val withoutByExample: MutableState<String> = remember { mutableStateOf("Titel") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(withoutByExample.value)
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                {
                    Log.d("FAB","Floating Action Button gedrückt")
                    helloToggle = !helloToggle
                    Log.d("FAB","Aktueller Wert vom Toggle: $helloToggle")
                }
            ) {
                if (helloToggle) {
                    Text("Verabschieden")
                } else {
                    Text("Begrüssen")
                }

            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {
            Text(if (helloToggle) "Hallo!" else "Ciao!")
        }

    }
}

@Preview(showSystemUi = true)
@Composable
private fun ScaffoldExamplePreview() {
    // Use Theme here
    ScaffoldExample()
}