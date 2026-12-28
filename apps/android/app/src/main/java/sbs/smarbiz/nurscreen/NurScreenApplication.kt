package sbs.smarbiz.nurscreen
import android.app.Application
class NurScreenApplication:Application(){override fun onCreate(){super.onCreate();WorkScheduler.schedule(this)}}
