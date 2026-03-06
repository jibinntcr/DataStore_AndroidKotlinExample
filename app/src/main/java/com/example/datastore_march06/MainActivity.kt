package com.example.datastore_march06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.datastore_march06.ui.theme.DataStore_March06Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStore_March06Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DataStoreScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DataStoreScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val userPreferences = remember { UserPreferences(context) }

    // State for the text field input
    var textInput by remember { mutableStateOf("") }

    // State to show the retrieved data on the screen
    var displayText by remember { mutableStateOf("Click Retrieve to see data") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Retrieved: $displayText",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text("Enter Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SAVE BUTTON ---
        Button(
            onClick = {
                scope.launch {
                    userPreferences.saveUserName(textInput)
                    textInput = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to DataStore")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- RETRIEVE BUTTON ---
        Button(
            onClick = {
                scope.launch {
                    // Manually fetch the latest value and update the display state
                    displayText = userPreferences.getSavedNameOnce()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Retrieve Saved Data")
        }
    }
}