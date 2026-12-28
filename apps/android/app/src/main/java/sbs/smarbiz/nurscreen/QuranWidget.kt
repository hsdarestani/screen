package sbs.smarbiz.nurscreen
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.glance.*
import androidx.glance.appwidget.*
import androidx.glance.layout.*
import androidx.glance.text.*
import androidx.glance.unit.ColorProvider
class QuranWidget:GlanceAppWidget(){override suspend fun provideGlance(c:android.content.Context,id:GlanceId){val v=QuranRepository(c).daily();provideContent{Column(GlanceModifier.fillMaxSize().background(ColorProvider(Color(0xFF071B17))).padding(14.dp),verticalAlignment=Alignment.CenterVertically,horizontalAlignment=Alignment.CenterHorizontally){Text("NūrScreen",style=TextStyle(color=ColorProvider(Color(0xFFE5B866)),fontSize=12.sp));Text(v.german,style=TextStyle(color=ColorProvider(Color.White),fontSize=15.sp));Text("${v.surah}:${v.ayah}",style=TextStyle(color=ColorProvider(Color(0xFFE5B866)),fontSize=11.sp))}}}}
