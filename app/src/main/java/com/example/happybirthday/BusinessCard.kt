package com.example.happybirthday

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class BusinessCard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                BusinessCard(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun BusinessCard(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x15253900))
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.red),
            contentDescription = "Noureddine Arbi",
            modifier = Modifier
                .padding(bottom = 10.dp)
                .size(120.dp)
                .clip(CircleShape),
            alignment = Alignment.Center,
        )

        Text(
            text = "Noureddine Arbi",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E20)
        )

        Text(
            text = "Full-Stack Developer",
            fontSize = 18.sp,
            color = Color(0xFF2E7D32)
        )

        Spacer(modifier = Modifier.height(15.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "📞 +216 99808958", fontSize = 14.sp)
            Text(
                text = "✉️ NoureddineArbi@gmail.com",
                fontSize = 14.sp,
                modifier = Modifier
                    .clickable {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://github.com/NoureddineArbi")
                        )
                        context.startActivity(intent)
                    }
            )
            Text(
                text = "🌐 github.com/NoureddineArbi",
                fontSize = 14.sp,
                modifier = Modifier
                    .clickable {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://github.com/elwessdev")
                        )
                        context.startActivity(intent)
                    }
            )
        }
    }
}