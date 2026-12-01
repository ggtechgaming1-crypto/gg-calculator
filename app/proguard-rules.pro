# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Keep Kotlin metadata
-keep class kotlin.Metadata { *; }

# Keep Compose runtime
-keep class androidx.compose.runtime.** { *; }

# Keep our application classes referenced from the manifest
-keep class com.ggtech.calculator.GGApplication { *; }
-keep class com.ggtech.calculator.MainActivity { *; }

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
}
