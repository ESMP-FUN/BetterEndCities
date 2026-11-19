# =============================================================================
# Better End Cities ProGuard configuration
# Shrink and optimize only. Names stay as they are, so error reports stay
# readable and no mapping file is needed.
# =============================================================================
-dontobfuscate
-optimizations !class/merging/*

# Plugin entry point, named in paper-plugin.yml.
-keep class com.esmpfun.betterend.BetterEnd { public *; }

# Adapters are created by name only (ServerAdapters), so nothing else would keep them.
-keep class * implements com.esmpfun.betterend.adapter.ServerAdapter { public <init>(); }

# Bukkit finds event handlers by reflection.
-keepclassmembers class * implements org.bukkit.event.Listener {
    @org.bukkit.event.EventHandler <methods>;
}

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Libraries that find their own parts by reflection, ServiceLoader, JNI or field
# updaters. Kept whole so the database, update checks and metrics behave exactly
# as they were written.
-keep class org.sqlite.** { *; }
-keep class com.mysql.** { *; }
-keep class com.esmpfun.betterend.hikari.** { *; }
-keep class com.esmpfun.betterend.pluginpulse.** { *; }
-keep class com.esmpfun.betterend.faststats.** { *; }
-keep class kotlinx.coroutines.** { *; }

-keepattributes Exceptions, InnerClasses, Signature, EnclosingMethod, *Annotation*, SourceFile, LineNumberTable

# The server provides these, and the libraries above name optional parts we do not ship.
-dontwarn org.bukkit.**
-dontwarn io.papermc.**
-dontwarn com.destroystokyo.**
-dontwarn net.kyori.**
-dontwarn net.md_5.**
-dontwarn org.slf4j.**
-dontwarn org.apache.logging.**
-dontwarn com.mysql.**
-dontwarn org.sqlite.**
-dontwarn com.esmpfun.betterend.hikari.**
-dontwarn com.esmpfun.betterend.pluginpulse.**
-dontwarn com.esmpfun.betterend.faststats.**
-dontwarn com.google.**
-dontwarn kotlinx.coroutines.**
-dontwarn org.jetbrains.annotations.**
-dontwarn org.jspecify.**
-dontwarn kotlin.**
-dontwarn javax.**
-dontwarn java.**
-dontwarn jdk.**
-dontwarn sun.**
-dontnote
