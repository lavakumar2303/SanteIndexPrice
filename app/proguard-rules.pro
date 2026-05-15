# Sante Price Index — ProGuard rules

# Keep Firebase model classes
-keep class com.sante.priceindex.data.model.** { *; }

# Keep Room entities
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *

# MPAndroidChart
-keep class com.github.mikephil.charting.** { *; }

# Kotlin serialization
-keepattributes *Annotation*
-keepclassmembers class ** {
    @com.google.gson.annotations.SerializedName <fields>;
}
