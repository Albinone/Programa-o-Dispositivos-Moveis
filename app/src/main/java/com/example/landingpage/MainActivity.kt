package com.example.landingpage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.landingpage.ui.theme.LandingPageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LandingPageTheme {
                SmartwatchIntroScreen()
            }
        }
    }
}

@Preview
@Composable
fun SmartwatchIntroScreen() {
     Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 48.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Logo (Topo)
            Text(
                text = "ERAORA", // Logo invertido ou estilizado
                modifier = Modifier.align(Alignment.Start),
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.5f)
            )

            // Título
            Column(
                modifier = Modifier.fillMaxWidth(),
                ) { Column(
                modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End
            ) {
                    Text(
                        text = "What’s",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Text(
                        text = "the",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Row {
                        Text(
                            text = "time",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = "?",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    // Subtítulo
                    Text(
                        text = "A brand new of smartwatch,\nas smart as you want.\nYou wear it, you own it.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFFCCCCCC).copy(alpha = 0.9f),
                            lineHeight = 20.sp
                        )
                    )
                }


            // Botão
            Button(
                onClick = { /* Navegar para galeria */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.15f)
                ),
                border = BorderStroke(1.dp, Color.White)
            ) {
                Text(
                    text = "gallery",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }

        Imagem do relógio (decorativa)
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background), // Substitua com sua imagem
            contentDescription = "Smartwatch",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.Center)
                .size(300.dp)
                .alpha(0.3f) // Transparência opcional
        )

}