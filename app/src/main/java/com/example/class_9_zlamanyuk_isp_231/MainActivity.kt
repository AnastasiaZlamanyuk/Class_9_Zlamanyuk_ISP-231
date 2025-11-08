package com.example.class_9_zlamanyuk_isp_231

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.class_9_zlamanyuk_isp_231.ui.theme.Class_9_Zlamanyuk_ISP231Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            Text(text = "Hello world!",
                modifier = Modifier
                    .background(color = Color.Red)
                    .border(width = 5.dp, color = Color.Blue, shape = CircleShape)
                    .padding(start = 30.dp,top=16.dp,end=25.dp, bottom = 32.dp)
                    .width(60.dp),
                fontWeight = FontWeight.Bold,
                color = Color.Green,
                fontSize = 20.sp,
                fontFamily = FontFamily.Cursive
                )
        }
        println("Hello world!")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Class_9_Zlamanyuk_ISP231Theme {
        Greeting("Android")
    }
}