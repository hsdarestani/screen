plugins { id("com.android.application"); id("org.jetbrains.kotlin.android"); id("org.jetbrains.kotlin.plugin.compose") }
android { namespace="sbs.smarbiz.nurscreen"; compileSdk=35
 defaultConfig { applicationId="sbs.smarbiz.nurscreen"; minSdk=26; targetSdk=35; versionCode=1; versionName="0.1.0" }
 compileOptions { sourceCompatibility=JavaVersion.VERSION_21; targetCompatibility=JavaVersion.VERSION_21 }
 buildFeatures { compose=true }
 packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }
}
kotlin { jvmToolchain(21) }
dependencies { implementation("androidx.core:core-ktx:1.15.0"); implementation("androidx.activity:activity-compose:1.10.0"); implementation(platform("androidx.compose:compose-bom:2024.12.01")); implementation("androidx.compose.ui:ui"); implementation("androidx.compose.ui:ui-tooling-preview"); implementation("androidx.compose.material3:material3"); implementation("androidx.work:work-runtime-ktx:2.10.0"); implementation("androidx.glance:glance-appwidget:1.1.1"); implementation("androidx.glance:glance-material3:1.1.1") }

val copyQuranAssets by tasks.registering(Copy::class) { from("../../packages/quran-data/parts"); into("src/main/assets") }
tasks.named("preBuild").configure { dependsOn(copyQuranAssets) }
