# لعبة تخمين الرقم

مشروع أندرويد معمول بمحرر عبدو.

## الرفع والبناء على GitHub (من غير كمبيوتر)
1. اعمل ريبو جديد على GitHub وارفع كل الملفات دي جواه.
2. افتح تبويب Actions واضغط على `build-apk` ثم `Run workflow`.
3. بعد ما يخلص، نزّل `app-debug` من Artifacts — جواه `app-debug.apk`.

## البناء على جهازك
```
npm install
npx cap add android
python3 patch/apply.py
cd android && ./gradlew assembleDebug
```

## الإعدادات اللي اتزرعت
- الباكدج: `com.abdo.abdoapp9cb9r` · الإصدار: 1.0 (8)
- الاتجاه: حسب الجهاز
- الأذونات: INTERNET, ACCESS_NETWORK_STATE, ACCESS_WIFI_STATE, ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION, READ_MEDIA_VIDEO, READ_MEDIA_IMAGES, RECORD_AUDIO, CAMERA, READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE
- الأيقونة: افتراضية
- المخرج: APK

> التوقيع: المشروع ده بيطلع نسخة موقّعة بمفتاح ديبج. لو هتنشر على Play لازم مفتاح توقيع خاص بيك.
