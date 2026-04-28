package com.zihadrizkyef.novaprefimplementation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zenwel.kpref.KPref
import com.zenwel.kpref.KPrefConfig
import com.zihadrizkyef.novaprefimplementation.ui.theme.NovaPrefImplementationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        KPrefConfig.init(applicationContext)

        setContent {
            NovaPrefImplementationTheme {
                PrefScreenStateful()
            }
        }
    }
}

@Composable
fun PrefScreen(
    username: String,
    isDarkMode: Boolean,
    counter: Int,
    onUsernameChange: (String) -> Unit,
    onDarkModeChange: (Boolean) -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("KPref Demo", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        Text("Username: $username")

        Spacer(Modifier.height(8.dp))

        TextField(
            value = username,
            onValueChange = onUsernameChange,
            label = { Text("Username") }
        )

        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Dark Mode", modifier = Modifier.weight(1f))
            Switch(
                checked = isDarkMode,
                onCheckedChange = onDarkModeChange
            )
        }

        Spacer(Modifier.height(16.dp))

        Text("Counter: $counter")

        Spacer(Modifier.height(8.dp))

        Row {
            Button(onClick = onIncrement) {
                Text("+")
            }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onDecrement) {
                Text("-")
            }
        }
    }
}

@Composable
fun PrefScreenStateful() {
    val pref = remember { AppPref() }

    var username by remember { mutableStateOf(pref.username) }
    var isDarkMode by remember { mutableStateOf(pref.isDarkMode) }
    var counter by remember { mutableIntStateOf(pref.counter) }

    PrefScreen(
        username = username,
        isDarkMode = isDarkMode,
        counter = counter,
        onUsernameChange = {
            username = it
            pref.username = it
        },
        onDarkModeChange = {
            isDarkMode = it
            pref.isDarkMode = it
        },
        onIncrement = {
            counter++
            pref.counter = counter
        },
        onDecrement = {
            counter--
            pref.counter = counter
        }
    )
}

@Preview(showBackground = true)
@Composable
fun PrefScreenPreview() {
    MaterialTheme {
        PrefScreen(
            username = "Preview User",
            isDarkMode = true,
            counter = 10,
            onUsernameChange = {},
            onDarkModeChange = {},
            onIncrement = {},
            onDecrement = {}
        )
    }
}