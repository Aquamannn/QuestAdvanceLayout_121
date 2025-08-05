package com.example.prpam

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prpam.R
import com.example.prpam.ui.theme.PrPAMTheme

@Composable
fun MahasiswaListScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Judul Aplikasi
        Text(
            text = "Data Mahasiswa",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif, // ✨ Perubahan di sini
            modifier = Modifier.padding(bottom = 12.dp),
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Teknologi Informasi",
            fontSize = 26.sp,
            fontFamily = FontFamily.Serif, // ✨ Perubahan di sini
            modifier = Modifier.padding(bottom = 40.dp),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )

        // Data Mahasiswa 1
        MahasiswaCard(
            imageRes = R.drawable.foto,
            nama = "Muhammad Razzin Ayyuri",
            telp = "+6285896275771"
        )

        // Data Mahasiswa 2
        MahasiswaCard(
            imageRes = R.drawable.logo_umy,
            nama = "Agus Siswanto",
            telp = "+628765432456"
        )

        // Spacer yang mendorong teks copyright ke bawah
        Spacer(modifier = Modifier.weight(1f))

        // Copyright
        Text(
            text = "© 0121 MHDRzzn_",
            fontSize = 16.sp,
            fontFamily = FontFamily.Serif, // ✨ Perubahan di sini
            modifier = Modifier.padding(top = 50.dp),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
        )
    }
}

@Composable
fun MahasiswaCard(imageRes: Int, nama: String, telp: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Foto profil",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(32.dp))
        Column {
            Text(
                text = nama,
                fontSize = 28.sp,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.Serif, // ✨ Perubahan di sini
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Tlp n : $telp",
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif, // ✨ Perubahan di sini
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    PrPAMTheme {
        MahasiswaListScreen()
    }
}