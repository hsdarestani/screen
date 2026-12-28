package sbs.smarbiz.nurscreen
import android.content.Context
import org.json.JSONObject
import java.time.LocalDate
import java.security.MessageDigest
data class QuranVerse(val surah:Int,val ayah:Int,val arabic:String,val german:String)
class QuranRepository(private val context:Context){private val verses:List<QuranVerse> by lazy{load()};fun all()=verses
 private fun load():List<QuranVerse>{val names=context.assets.list("")?.filter{it.startsWith("quran-part-")&&it.endsWith(".json")}.orEmpty().sorted();return buildList{for(name in names){val a=JSONObject(context.assets.open(name).bufferedReader().use{it.readText()}).getJSONArray("verses");for(i in 0 until a.length()){val v=a.getJSONObject(i);add(QuranVerse(v.getInt("surah"),v.getInt("ayah"),v.getString("arabic"),v.getString("german")))}}}}
 fun daily(date:LocalDate=LocalDate.now()):QuranVerse{val d=MessageDigest.getInstance("SHA-256").digest("nur-screen:$date".toByteArray());val n=d.take(4).fold(0L){x,b->(x shl 8) or (b.toInt() and 255).toLong()};return verses[(n%verses.size).toInt()]}}
