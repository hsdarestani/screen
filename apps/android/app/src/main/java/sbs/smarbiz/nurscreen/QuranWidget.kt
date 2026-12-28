package sbs.smarbiz.nurscreen
import androidx.compose.ui.unit.*
import androidx.glance.*
import androidx.glance.appwidget.*
import androidx.glance.layout.*
import androidx.glance.text.*
import androidx.glance.unit.ColorProvider
class QuranWidget:GlanceAppWidget(){override suspend fun provideGlance(c:android.content.Context,id:GlanceId){val v=QuranRepository(c).daily();provideContent{Column(GlanceModifier.fillMaxSize().background(ColorProvider(android.graphics.Color.rgb(7,27,23))).padding(14.dp),verticalAlignment=Alignment.CenterVertically,horizontalAlignment=Alignment.CenterHorizontally){Text("NūrScreen",style=TextStyle(color=ColorProvider(android.graphics.Color.rgb(229,184,102)),fontSize=12.sp));Text(v.german,style=TextStyle(color=ColorProvider(android.graphics.Color.WHITE),fontSize=15.sp));Text("${v.surah}:${v.ayah}",style=TextStyle(color=ColorProvider(android.graphics.Color.rgb(229,184,102)),fontSize=11.sp))}}}}
