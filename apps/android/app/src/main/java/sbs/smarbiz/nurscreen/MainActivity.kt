package sbs.smarbiz.nurscreen

import android.app.WallpaperManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Modifier
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NūrScreenTheme {
                Home(onSetWallpaper = ::setWallpaper)
            }
        }
    }

    private fun setWallpaper() {
        runCatching {
            val bitmap = WallpaperRenderer.render(
                QuranRepository(this).daily(),
                1080,
                1920
            )
            val wallpaperManager = WallpaperManager.getInstance(this)
            wallpaperManager.setBitmap(
                bitmap,
                null,
                true,
                WallpaperManager.FLAG_LOCK
            )
            bitmap.recycle()
            WorkScheduler.schedule(this)
            Toast.makeText(
                this,
                "Sperrbildschirm aktualisiert",
                Toast.LENGTH_LONG
            ).show()
        }.onFailure {
            Toast.makeText(
                this,
                "Wallpaper konnte nicht gesetzt werden",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}

@Composable
private fun NūrScreenTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF66C9A6),
            background = Color(0xFF071B17),
            surface = Color(0xFF10342B)
        ),
        content = content
    )
}

@Composable
private fun Home(onSetWallpaper: () -> Unit) {
    val context = LocalContext.current
    val verse = remember {
        QuranRepository(context).daily(LocalDate.now())
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF071B17)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "ن  NūrScreen",
                    color = Color(0xFFE5B866),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(36.dp))
                Text(
                    text = "Ein Vers.\\nEin Moment.",
                    color = Color.White,
                    fontSize = 44.sp,
                    lineHeight = 46.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Dein Quran-Begleiter für den Sperrbildschirm.",
                    color = Color(0xFFB8CDC4),
                    fontSize = 16.sp
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF10342B)
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "HEUTIGER VERS",
                        color = Color(0xFFE5B866),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = verse.german,
                        color = Color.White,
                        fontSize = 23.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "${verse.surah}:${verse.ayah}",
                        color = Color(0xFFE5B866),
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = verse.arabic,
                        color = Color(0xFFB8CDC4),
                        fontSize = 17.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Column {
                Button(
                    onClick = onSetWallpaper,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0C8B70)
                    )
                ) {
                    Text(
                        text = "Als Sperrbildschirm setzen",
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Widget hinzufügen")
                }
                Text(
                    text = "Android kann Aktualisierungen zum Akkusparen bündeln.",
                    color = Color(0xFF829B91),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                )
            }
        }
    }
}
