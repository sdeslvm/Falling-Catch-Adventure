# This is a configuration file for ProGuard.
# http://proguard.sourceforge.net/index.html#manual/usage.html

-dontusemixedcaseclassnames
-verbose

# Preserve line numbers for debugging stack traces
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep our interfaces so they can be used by other ProGuard rules.
-keep,allowobfuscation interface com.example.catchfalling.**

# Enums
-keepclassmembers enum com.example.catchfalling.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Preserve some common patterns
-keepclasseswithmembernames class * {
    native <methods>;
}

-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
}
