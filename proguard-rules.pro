# Keep AppWidgetProviders & Icon Pack resources intact for Play Store release builds
-keep public class * extends android.appwidget.AppWidgetProvider
-keepclassmembers class * extends android.appwidget.AppWidgetProvider {
    public *;
}
