package com.zihadrizkyef.novaprefimplementation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.zenwel.kpref.KPref
import com.zenwel.kpref.KPrefConfig
import com.zihadrizkyef.novaprefimplementation.ui.theme.NovaPrefImplementationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        KPrefConfig.init(this)
        setContent {
            NovaPrefImplementationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val pref = UserPref()
                    var foods by remember { mutableIntStateOf(pref.food) }
                    Content(
                        modifier = Modifier.padding(innerPadding),
                        name = pref.userName,
                        food = foods,
                    ) {
                        foods++
                        pref.food = foods
                    }
                }
            }
        }
    }
}

class UserPref : KPref() {
    val userName by stringPref("Zihad")
    var food by intPref(0)
}

@Composable
fun Content(
    modifier: Modifier = Modifier,
    name: String = "Zihad",
    food: Int = 0,
    onAddFood: () -> Unit = {},
) {
    Column(modifier = modifier) {
        Text(
            text = "Hello $name! your food is $food",
        )

        ElevatedButton(onAddFood) {
            Text("Add food")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContentPreview() {
    NovaPrefImplementationTheme {
        Content()
    }
}