package com.mikailov.memegenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mikailov.memegenerator.ui.theme.MemeGeneratorTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MemeGeneratorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MemeGeneratorApp()
                }
            }
        }
    }
}

@Composable
fun MemeGeneratorApp() {
    val memeImages = listOf(
        R.drawable.meme_1,
        R.drawable.meme_2,
        R.drawable.meme_3,

    )
    var currentMemeIndex by remember { mutableStateOf(0) }
    var topText by remember { mutableStateOf("") }
    var bottomText by remember { mutableStateOf("") }

    var rotationTrigger by remember { mutableStateOf(0f) }
    val rotation by animateFloatAsState(targetValue = rotationTrigger)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = memeImages[currentMemeIndex]),
                contentDescription = "Meme image",
                modifier = Modifier
                    .fillMaxWidth()
                    .rotate(rotation)
                    .aspectRatio(1.0f)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Text(
                text = topText.uppercase(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Text(
                text = bottomText.uppercase(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = topText,
            onValueChange = { topText = it },
            label = { Text("Верхний текст") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = bottomText,
            onValueChange = { bottomText = it },
            label = { Text("Нижний текст") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = {
                currentMemeIndex = if (currentMemeIndex - 1 < 0) memeImages.lastIndex else currentMemeIndex - 1
            }) {
                Text("Prev")
            }

            Button(onClick = {


                rotationTrigger += 360f
            }) {
                Text("Generate")
            }

            Button(onClick = {
                currentMemeIndex = (currentMemeIndex + 1) % memeImages.size
            }) {
                Text("Next")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}
