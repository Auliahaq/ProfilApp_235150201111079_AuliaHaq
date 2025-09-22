package com.example.profilapp_235150201111079_auliahaq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profilapp_235150201111079_auliahaq.ui.theme.ProfilApp_235150201111079_AuliaHaqTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfilApp_235150201111079_AuliaHaqTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ProfileCard(
                        name = "Aulia Haq",
                        nim = "235150201111079",
                        desc = "Mahasiswa Teknik Informatika"
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileImage() {
    Image(
        painter = painterResource(id = R.drawable.profil),
        contentDescription = "Foto Profil",
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
            .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
    )
}

@Composable
fun FollowButton() {
    var followed by remember { mutableStateOf(false) }
    Button(onClick = { followed = !followed }) {
        Text(if (followed) "Unfollow" else "Follow")
    }
}

@Composable
fun ProfileCard(
    name: String,
    nim: String,
    desc: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f))
            .padding(16.dp)
    ) {
        ProfileImage()
        Spacer(Modifier.height(12.dp))
        Text(text = name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(text = "NIM: $nim")
        Text(text = desc)
        Spacer(Modifier.height(12.dp))
        FollowButton()
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfilApp_235150201111079_AuliaHaqTheme {
        ProfileCard(
            name = "Aulia Haq",
            nim = "235150201111079",
            desc = "Mahasiswa Teknik Informatika"
        )
    }
}
