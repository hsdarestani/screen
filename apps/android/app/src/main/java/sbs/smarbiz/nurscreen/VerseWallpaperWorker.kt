package sbs.smarbiz.nurscreen
import android.app.WallpaperManager
import android.content.Context
import android.os.Build
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
class VerseWallpaperWorker(c:Context,p:WorkerParameters):CoroutineWorker(c,p){override suspend fun doWork():Result=runCatching{val b=WallpaperRenderer.render(QuranRepository(applicationContext).daily(),1080,1920);val w=WallpaperManager.getInstance(applicationContext);if(Build.VERSION.SDK_INT>=24)w.setBitmap(b,null,true,WallpaperManager.FLAG_LOCK)else w.setBitmap(b);b.recycle();Result.success()}.getOrElse{Result.retry()}}
