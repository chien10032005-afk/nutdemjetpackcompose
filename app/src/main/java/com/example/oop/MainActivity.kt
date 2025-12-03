package com.example.oop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.oop.ui.theme.OopTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OopTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GetLayout(
                        title = "Trang Chu",
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun GetLayout(title: String = "", innerPadding: PaddingValues = PaddingValues(0.dp)) {
    var count by rememberSaveable { mutableIntStateOf(0) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(innerPadding)
    ) {
        GetTextTitle(count.toString())
        Button(onClick = { count++ }) {
            Text("Click me")
        }
    }
}

@Composable
fun GetTextTitle( title: String = "" ) {
    Text(
        text = title,
        fontSize = 30.sp,
        color = Color.Red,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth().padding(8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun GetLayoutPreview() {
    OopTheme {
        GetLayout("Trang Chu", PaddingValues())
    }
}
