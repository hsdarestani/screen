package sbs.smarbiz.nurscreen
import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit
object WorkScheduler{fun schedule(c:Context){val r=PeriodicWorkRequestBuilder<VerseWallpaperWorker>(15,TimeUnit.MINUTES).setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.NOT_REQUIRED).build()).build();WorkManager.getInstance(c).enqueueUniquePeriodicWork("nurscreen-wallpaper",ExistingPeriodicWorkPolicy.UPDATE,r)}}
