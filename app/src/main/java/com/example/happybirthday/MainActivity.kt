package com.example.happybirthday

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HappyBirthdayTheme {
                // Utiliser Surface comme conteneur principal est une bonne pratique.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background // La couleur vient du thème.
                ) {
                    BirthdayCard(
                        message = "Happy Birthday nouri!",
                        from = "From nouri"
                    )
                }
            }
        }
    }
}

@Composable
fun BirthdayCard(message: String, from: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8E1)), // fond jaune clair
        contentAlignment = Alignment.Center // Centre tout le contenu (la Column) au milieu
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth() // Prend toute la largeur disponible
                .padding(horizontal = 16.dp) // Ajoute de l'espace sur les côtés
        ) {
            // 🎂 Image depuis res/drawable
            Image(
                // Assurez-vous que l'image 'cake.png' existe dans res/drawable !
                painter = painterResource(id = R.drawable.cake),
                contentDescription = "Birthday Cake",
                modifier = Modifier
                    .size(180.dp)
                    .padding(bottom = 24.dp)
            )

            // 🟨 La carte avec les textes
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .background(Color(0xFFFFF3E0), shape = RoundedCornerShape(16.dp))
                    .padding(horizontal = 24.dp, vertical = 32.dp) // Augmente l'espace vertical
                    .fillMaxWidth()
            ) {
                Text(
                    text = message,
                    fontSize = 40.sp,
                    lineHeight = 48.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6D4C41)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = from,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF8D6E63),
                    modifier = Modifier.align(Alignment.End) // Parfait pour aligner à droite
                )
            }
            Button(onClick = {
                val intent = Intent(context, BusinessCard::class.java)
                context.startActivity(intent)
            }) {
                Text("Business Card")
            }
        }
    }
}


