import java.util.Properties

plugins { id("com.android.application"); id("org.jetbrains.kotlin.android"); id("org.jetbrains.kotlin.plugin.compose") }

val quranAssetsDir = rootProject.file("../../packages/quran-data/parts")

val publisherKeyPropertiesFile = rootProject.file("../../android/key.properties")
val publisherKeyProperties = Properties()
if (publisherKeyPropertiesFile.isFile) {
    publisherKeyPropertiesFile.inputStream().use(publisherKeyProperties::load)
}

android {
 namespace="sbs.smarbiz.nurscreen"
 compileSdk=36
 defaultConfig {
   applicationId="sbs.smarbiz.nurscreen"
   minSdk=26
   targetSdk=36
   versionCode=(System.getenv("APP_BUILD_NUMBER") ?: "1").toInt()
   versionName=System.getenv("APP_VERSION_NAME") ?: "0.1.0"
 }
 signingConfigs {
   create("release") {
     if (publisherKeyPropertiesFile.isFile) {
       storeFile=rootProject.file("../../android/upload-keystore.jks")
       storePassword=publisherKeyProperties.getProperty("storePassword")
       keyPassword=publisherKeyProperties.getProperty("keyPassword")
       keyAlias=publisherKeyProperties.getProperty("keyAlias")
     }
   }
 }
 buildTypes {
   release {
     signingConfig=signingConfigs.getByName("release")
   }
 }
 compileOptions { sourceCompatibility=JavaVersion.VERSION_21; targetCompatibility=JavaVersion.VERSION_21 }
 sourceSets.getByName("main").assets.srcDir(quranAssetsDir)
 buildFeatures { compose=true }
 packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }
}
kotlin { jvmToolchain(21) }
dependencies { implementation("androidx.core:core-ktx:1.15.0"); implementation("androidx.activity:activity-compose:1.10.0"); implementation(platform("androidx.compose:compose-bom:2024.12.01")); implementation("androidx.compose.ui:ui"); implementation("androidx.compose.ui:ui-tooling-preview"); implementation("androidx.compose.material3:material3"); implementation("androidx.work:work-runtime-ktx:2.10.0"); implementation("androidx.glance:glance-appwidget:1.1.1"); implementation("androidx.glance:glance-material3:1.1.1") }

val verifyQuranAssets by tasks.registering {
    inputs.dir(quranAssetsDir)
    doLast {
        val parts = quranAssetsDir.listFiles { f -> f.isFile && f.name.matches(Regex("quran-part-[0-9]{2}\\.json")) }.orEmpty()
        check(parts.size == 13 && parts.all { it.length() > 0L }) { "Expected 13 nonempty offline Quran data parts in $quranAssetsDir" }
    }
}
tasks.named("preBuild").configure { dependsOn(verifyQuranAssets) }
