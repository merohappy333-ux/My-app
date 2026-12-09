# تطبيق مهامي للأندرويد (مشروع أصلي متكامل)

هذا المشروع يحوّل تطبيق الويب `index.html` إلى تطبيق أندرويد حقيقي يعمل بمنبهات نظام أندرويد الأصلية (`AlarmManager.setAlarmClock` + `ForegroundService` + `BootReceiver`) بحيث يرن المنبه حتى لو أغلقت التطبيق ومسحته من الخلفية أو أعدت تشغيل الهاتف.

## طرق تحويل المشروع إلى ملف APK:

### الطريقة 1: عبر Android Studio (على الكمبيوتر)
1. فك الضغط عن الملف وافتح مجلد `MahamyAndroid` في **Android Studio**.
2. انتظر حتى ينتهي Gradle Sync.
3. من القائمة العلوية اختر: `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
4. انقل ملف `app-debug.apk` إلى هاتفك وثبّته.

### الطريقة 2: عبر GitHub Actions (بدون تثبيت أي برامج)
1. ارفع محتويات مجلد `MahamyAndroid` إلى مستودع (Repository) على GitHub.
2. افتح تبويب **Actions** ثم شغّل **Build Mahamy Android APK**.
3. بعد ثوانٍ ستجد ملف `Mahamy-Debug-APK` جاهزاً للتحميل وتثبيته على هاتفك مباشرة.
