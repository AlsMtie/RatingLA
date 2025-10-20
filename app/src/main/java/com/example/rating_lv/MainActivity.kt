package com.example.rating_lv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rating_lv.ui.theme.Rating_LVTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Rating_LVTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    RatingLa()
                }
            }
        }
    }
}

@Composable
fun RatingLa(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf("") }
    Column(){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
            .fillMaxWidth()

        ) {
            Row(
                modifier = Modifier
                    .background(Color(0xFF6302ED))
            ) {
                Text(
                    text = "RatingLvova",
                    textAlign = TextAlign.Left,
                    fontSize = 25.sp,
                    fontWeight = Bold,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp, top = 35.dp, bottom = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row() {
                TextField(
                    value = input,
                    onValueChange = { input = it },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(),
                    label = { Text(stringResource(R.string.input_name),color = Color.Gray) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFFEF7FF),
                        unfocusedContainerColor = Color(0xFFFEF7FF)),
                    modifier = modifier
                )
                Button(onClick = { /*TODO*/ }) {
                    Text(stringResource(R.string.ok),
                        )
                }
            }
        }
        Column(modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceAround){
            Image(
                painter= painterResource(R.drawable.al),
                contentDescription = "al",
                modifier = Modifier
                    .width(250.dp)

            )

            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier
                .fillMaxWidth()
                .padding(start = 30.dp, end = 30.dp, bottom = 16.dp)){
                Image(
                    painter= painterResource(R.drawable.dislike),
                    contentDescription = "dislike",
                    modifier = Modifier
                        .width(100.dp))
                Image(
                    painter= painterResource(R.drawable.like),
                    contentDescription = "like",
                    modifier = Modifier
                        .width(100.dp))


            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Rating_LVTheme {
        RatingLa()
    }
}