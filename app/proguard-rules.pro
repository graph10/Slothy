# Add project specific ProGuard rules here.
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
-keep public class * extends java.lang.Exception

# Kotlin Serialization
-keepclassmembers class **$$serializer {
    *** INSTANCE;
    kotlinx.serialization.KSerializer serializer(...);
}
-if class **$$serializer {
    keep class <1>
}
-keepclassmembers class <1> {
    kotlinx.serialization.KSerializer serializer(...);
}

# Room
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# Retrofit
-keepattributes Signature
-keepattributes Exceptions
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Hilt
-keep class dagger.hilt.** { *; }
-dontwarn dagger.hilt.**

# Keep domain models
-keep class com.slothy.domain.model.** { *; }
-keep class com.slothy.core.network.dto.** { *; }
-keep class com.slothy.core.database.entity.** { *; }
