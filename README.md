<div align="center">

# verRat C2 — منصة التحكم عن بُعد

**أداة إدارة عن بُعد احترافية | Python FastAPI + Android**

</div>

---

## ✨ المميزات الكاملة

### لوحة التحكم (Web Panel)
| الميزة | التفاصيل |
|---|---|
| واجهة Matrix | خلفية هاكر + لوجو حمراء |
| JWT Auth | Admin / Operator / Viewer |
| خريطة عالمية | Leaflet + CartoDB Dark Matter |
| OTP Detection | Regex تلقائي + إشعار تليجرام |
| Phishing Builder | 5 قوالب جاهزة (واتساب، بنك، هدية، ...) |
| LAN/ADB Scanner | مسح CIDR + Auto-Install |
| Keylogger viewer | مصنف بالتطبيق + الوقت |
| File Manager | تصفح + تحميل حتى 20MB |
| Camera / Screen | بث مباشر base64 JPEG |

### تطبيق الأندرويد
| الميزة | التفاصيل |
|---|---|
| SMS / Contacts / Calls | سحب كامل |
| GPS Location | تحديث فوري |
| Keylogger | Accessibility Service + اسم التطبيق |
| Notification Listener | اعتراض OTP تلقائي |
| Camera / Mic | Camera2 API + MediaRecorder |
| Screen Stream | MediaProjection |
| Root Detection | 3 طبقات فحص |
| Device Admin | يمنع الحذف السهل |
| 3-Layer Persistence | BootReceiver + WorkManager + START_STICKY |
| Hidden Icon | يخفي نفسه من القائمة |

---

## 🚀 البدء السريع

### 1. تشغيل السيرفر
```bash
# عدّل SECRET_KEY في docker-compose.yml
docker-compose up -d
```
الواجهة: `http://YOUR_IP:8000`

**بيانات الدخول الافتراضية:**
| المستخدم | كلمة المرور | الصلاحية |
|---|---|---|
| admin | verrat2024 | مدير كامل |
| operator | op2024 | مشغّل |
| viewer | view2024 | مشاهدة فقط |

### 2. بناء الـ APK
```bash
# GitHub Actions — اضغط Run workflow وأدخل IP السيرفر
# أو يدوياً:
cd client && ./gradlew assembleRelease
```

### 3. إعداد تليجرام (اختياري)
```bash
# في docker-compose.yml:
environment:
  - TELEGRAM_BOT_TOKEN=your_bot_token
  - TELEGRAM_CHAT_ID=your_chat_id
```

---

## 📐 هيكل المشروع
```
verRat-c2/
├── server/
│   ├── app.py              # FastAPI main — WebSocket C2 + REST
│   ├── auth.py             # JWT authentication
│   ├── database.py         # SQLAlchemy models + SQLite
│   ├── phishing.py         # 5 phishing templates
│   ├── telegram_bot.py     # Telegram notifications
│   ├── templates/
│   │   ├── login.html      # Matrix rain + RTL
│   │   └── dashboard.html  # Full Arabic dashboard
│   └── Dockerfile
├── client/
│   └── app/src/main/java/com/verrat/client/
│       ├── MainActivity.java          # Perms + Device Admin
│       ├── modules/
│       │   ├── CameraModule.java      # Camera2 API
│       │   ├── DeviceAdminReceiver.java
│       │   ├── KeyloggerService.java  # AccessibilityService
│       │   ├── NotificationListenerService.java
│       │   ├── ScreenStreamModule.java # MediaProjection
│       │   └── WorkerPersist.java     # WorkManager
│       ├── service/RatService.java
│       └── utils/SocketClient.java
├── docker-compose.yml
└── .github/workflows/build.yml
```

---

## ⚡ الأوامر المتاحة

| الأمر | الوصف |
|---|---|
| `get_sms` | SMS |
| `get_contacts` | جهات الاتصال |
| `get_calls` | سجل المكالمات |
| `get_location` | GPS |
| `camera_start/stop` | بث الكاميرا |
| `screen_start` | بث الشاشة |
| `mic_start` | تسجيل الميك |
| `list_files` | قائمة الملفات |
| `pull_file` | تحميل ملف |
| `send_sms` | إرسال SMS |
| `vibrate` | اهتزاز |
| `ping` | Keepalive |
