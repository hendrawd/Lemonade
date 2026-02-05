package io.github.hendrawd.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.hendrawd.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeApp() {
    var currentState by remember { mutableIntStateOf(0) }
    var squeezeTime by remember { mutableIntStateOf((2..4).random()) }
    LemonadeTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.app_name),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .fillMaxWidth(),
                        )
                    },
                    colors = TopAppBarColors(
                        titleContentColor = Color.Black,
                        containerColor = Color.Yellow,
                        scrolledContainerColor = Color.Transparent,
                        navigationIconContentColor = Color.Transparent,
                        actionIconContentColor = Color.Transparent,
                    ),
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Button(
                    onClick = {
                        when (currentState) {
                            0, 2 -> currentState++
                            1    -> {
                                if (squeezeTime > 0) --squeezeTime else currentState++
                            }

                            3    -> {
                                currentState = 0
                                squeezeTime = (2..4).random()
                            }
                        }
                    },
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Image(
                        painter = painterResource(
                            when (currentState) {
                                0    -> R.drawable.lemon_tree
                                1    -> R.drawable.lemon_squeeze
                                2    -> R.drawable.lemon_drink
                                else -> R.drawable.lemon_restart
                            }
                        ),
                        contentDescription = stringResource(
                            when (currentState) {
                                0    -> R.string.lemon_tree_content_description
                                1    -> R.string.lemon_squeeze_content_description
                                2    -> R.string.lemon_drink_content_description
                                else -> R.string.lemon_restart_content_description
                            }
                        )
                    )
                }
                Spacer(
                    modifier = Modifier.height(16.dp),
                )
                Text(
                    text = stringResource(
                        when (currentState) {
                            0    -> R.string.lemon_tree_text
                            1    -> R.string.lemon_squeeze_text
                            2    -> R.string.lemon_drink_text
                            else -> R.string.lemon_restart_text
                        }
                    ),
                    fontSize = 18.sp,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    LemonadeApp()
}
