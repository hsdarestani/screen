package sbs.smarbiz.nurscreen
import android.app.WallpaperManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.*
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import java.time.LocalDate
class MainActivity:ComponentActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContent{Theme{Home(::setWallpaper)}}}private fun setWallpaper(){runCatching{val b=WallpaperRenderer.render(QuranRepository(this).daily(),1080,1920);val w=WallpaperManager.getInstance(this);w.setBitmap(b,null,true,WallpaperManager.FLAG_LOCK);b.recycle();WorkScheduler.schedule(this);Toast.makeText(this,"Sperrbildschirm aktualisiert",Toast.LENGTH_LONG).show()}.onFailure{Toast.makeText(this,"Wallpaper konnte nicht gesetzt werden",Toast.LENGTH_LONG).show()}}}
@Composable fun Theme(content:@Composable()->Unit)=MaterialTheme(colorScheme=darkColorScheme(primary=Color(0xFF66C9A6),background=Color(0xFF071B17),surface=Color(0xFF10342B)),content=content)
@Composable fun Home(onSet:()->Unit){val c=LocalContext.current;val v=remember{QuranRepository(c).daily(LocalDate.now())};Surface(Modifier.fillMaxSize(),color=Color(0xFF071B17)){Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.SpaceBetween){Column{Text("ن  NūrScreen",color=Color(0xFFE5B866),fontSize=24.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.height(36.dp));Text("Ein Vers.\nEin Moment.",color=Color.White,fontSize=44.sp,lineHeight=46.sp,fontWeight=FontWeight.SemiBold);Text("Dein Quran-Begleiter für den Sperrbildschirm.",color=Color(0xFFB8CDC4),fontSize=16.sp)}Card(Modifier.fillMaxWidth(),colors=CardDefaults.cardColors(containerColor=Color(0xFF10342B))){Column(Modifier.padding(24.dp),horizontalAlignment=Alignment.CenterHorizontally){Text("HEUTIGER VERS",color=Color(0xFFE5B866),fontSize=11.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.height(16.dp));Text(v.german,color=Color.White,fontSize=23.sp,textAlign=TextAlign.Center,fontWeight=FontWeight.SemiBold);Text("${v.surah}:${v.ayah}",color=Color(0xFFE5B866),fontWeight=FontWeight.Bold);Spacer(Modifier.height(14.dp));Text(v.arabic,color=Color(0xFFB8CDC4),fontSize=17.sp,textAlign=TextAlign.Center)} }Column{Button(onClick=onSet,Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Color(0xFF0C8B70))){Text("Als Sperrbildschirm setzen",fontWeight=FontWeight.Bold)}Spacer(Modifier.height(10.dp));OutlinedButton(onClick={},Modifier.fillMaxWidth()){Text("Widget hinzufügen")};Text("Android kann Aktualisierungen zum Akkusparen bündeln.",color=Color(0xFF829B91),fontSize=12.sp,textAlign=TextAlign.Center,modifier=Modifier.fillMaxWidth().padding(top=12.dp))}}}}
