# ── Socket.IO client ──────────────────────────────────────────────────────────
-keep class io.socket.** { *; }
-keep interface io.socket.** { *; }
-keepclassmembers class io.socket.** { *; }

# ── Engine.IO (transitive via socket.io-client) ───────────────────────────────
-keep class io.engineio.** { *; }
-keep interface io.engineio.** { *; }
-keepclassmembers class io.engineio.** { *; }

# ── OkHttp / Okio ─────────────────────────────────────────────────────────────
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-keepclassmembers class okhttp3.** { *; }
-keep class okio.** { *; }
-keep interface okio.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**

# ── JSON (org.json bundled with Android, excluded from socket.io dep) ─────────
-keep class org.json.** { *; }
-dontwarn org.json.**

# ── Suppress known harmless warnings from transitive deps ─────────────────────
-dontwarn javax.annotation.**
-dontwarn javax.inject.**
-dontwarn sun.misc.Unsafe
-dontwarn dalvik.system.**

# ── App attributes ────────────────────────────────────────────────────────────
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
-keepattributes Signature
-keepattributes Exceptions

# ── Generic exception preservation ────────────────────────────────────────────
-keep public class * extends java.lang.Exception
