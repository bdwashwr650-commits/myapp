#!/usr/bin/env python3
# بيلزق إعدادات محرر عبدو على مشروع Capacitor بعد npx cap add android
import os, re, shutil, sys

PKG = "com.abdo.abdoapp9cb9r"
NAME = "لعبة تخمين الرقم"
VER_NAME = "1.0"
VER_CODE = "8"
ORIENT = ""
PERMS = ["INTERNET","ACCESS_NETWORK_STATE","ACCESS_WIFI_STATE","ACCESS_FINE_LOCATION","ACCESS_COARSE_LOCATION","READ_MEDIA_VIDEO","READ_MEDIA_IMAGES","RECORD_AUDIO","CAMERA","READ_EXTERNAL_STORAGE","WRITE_EXTERNAL_STORAGE"]
PDF = False
BG = "#FFFFFF"

HERE = os.path.dirname(os.path.abspath(__file__))
AND = os.path.join(os.path.dirname(HERE), "android")

def die(m):
    print("ERR:", m); sys.exit(1)

if not os.path.isdir(AND):
    die("مفيش مجلد android — شغّل npx cap add android الأول")

# 1) الأيقونات وألوان شاشة البداية
src_res = os.path.join(HERE, "res")
dst_res = os.path.join(AND, "app", "src", "main", "res")
for root, dirs, files in os.walk(src_res):
    rel = os.path.relpath(root, src_res)
    target = os.path.join(dst_res, rel)
    os.makedirs(target, exist_ok=True)
    for f in files:
        shutil.copy(os.path.join(root, f), os.path.join(target, f))

# 2) MainActivity
java = os.path.join(AND, "app", "src", "main", "java", *PKG.split("."), "MainActivity.java")
os.makedirs(os.path.dirname(java), exist_ok=True)
shutil.copy(os.path.join(HERE, "MainActivity.java"), java)

# 3) المانيفست: أذونات + اتجاه الشاشة + ثيم شاشة البداية
man = os.path.join(AND, "app", "src", "main", "AndroidManifest.xml")
s = open(man, encoding="utf-8").read()
for p in PERMS:
    tag = "android.permission." + p
    if tag not in s:
        s = s.replace("<application", "    <uses-permission android:name=\"%s\" />\n    <application" % tag, 1)
if ORIENT:
    if "android:screenOrientation" in s:
        s = re.sub(r"android:screenOrientation=\"[^\"]*\"", "android:screenOrientation=\"" + ORIENT + "\"", s)
    else:
        s = s.replace("<activity", "<activity\n            android:screenOrientation=\"" + ORIENT + "\"", 1)
open(man, "w", encoding="utf-8").write(s)

# 4) رقم الإصدار واسم التطبيق في gradle و strings
gradle = os.path.join(AND, "app", "build.gradle")
g = open(gradle, encoding="utf-8").read()
g = re.sub(r"versionCode\s+\d+", "versionCode " + VER_CODE, g)
g = re.sub(r"versionName\s+\"[^\"]*\"", "versionName \"" + VER_NAME + "\"", g)
open(gradle, "w", encoding="utf-8").write(g)

strings = os.path.join(dst_res, "values", "strings.xml")
os.makedirs(os.path.dirname(strings), exist_ok=True)
open(strings, "w", encoding="utf-8").write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n    <string name="app_name">' + NAME.replace("&", "&amp;").replace("<", "&lt;") + '</string>\n    <string name="title_activity_main">' + NAME + '</string>\n    <string name="package_name">' + PKG + '</string>\n    <string name="custom_url_scheme">' + PKG + '</string>\n</resources>\n')

# 5) ألوان النظام
colors = os.path.join(dst_res, "values", "colors.xml")
open(colors, "w", encoding="utf-8").write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n    <color name="colorPrimary">' + BG + '</color>\n    <color name="colorPrimaryDark">' + BG + '</color>\n    <color name="colorAccent">#7C3AED</color>\n</resources>\n')

print("تم لزق الإعدادات على مشروع أندرويد:", PKG, VER_NAME, "(" + VER_CODE + ")")
