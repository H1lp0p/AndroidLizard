package com.example.lizard

import android.media.SoundPool
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lizard.ui.theme.LIZARDTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LIZARDTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ){
                        LizardBtn()
                    }
                }
            }
        }
    }
}

@Composable
fun LizardBtn(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    var soundId by remember { mutableStateOf(0) }
    var soundLoaded by remember { mutableStateOf(false) }

    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(20)
            .build().apply {
                setOnLoadCompleteListener { _, sampleId, status ->
                    if (status == 0 && sampleId == soundId) {
                        soundLoaded = true
                    }
                }
            }
    }

    LaunchedEffect(Unit) {
        soundId = soundPool.load(context, R.raw.lizard, 1)
    }

    val play: () -> Unit = {
        soundPool.play(soundId, 1f, 1f, 1, 0, 1f)
    }

    Button(
        onClick = play,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = Color.Transparent,
        ),
        modifier = modifier
            .size(300.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.lizard_orig),
            contentDescription = "Lizard"
        )
    }
}