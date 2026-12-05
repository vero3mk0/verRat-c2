# verRat — Android Remote Administration Tool

Private. Full-featured Android RAT with professional C2 panel.

---

## Project Structure

```
verRat-c2/
├── server/              # Python Flask + Socket.IO C2 server
│   ├── app.py           # Main server
│   ├── requirements.txt
│   └── templates/       # Dark-themed web UI
├── client/              # Android APK (Java, minSdk 21)
│   └── app/src/main/
│       ├── AndroidManifest.xml
│       └── java/com/verrat/client/
│           ├── service/      # RatService, BootReceiver
│           ├── modules/      # All data collection modules
│           └── utils/        # SocketClient, DeviceInfo
├── builder/             # Local APK builder script
└── .github/workflows/   # GitHub Actions APK build
```

---

## Features

| Category | Features |
|---|---|
| **Data** | SMS, Contacts, Call logs, Installed apps |
| **Phone** | SIM info, carrier, IMEI (rooted), phone number, multi-SIM |
| **Location** | GPS/Network last-known, history log |
| **Camera** | Photo capture (front/back), live MJPEG stream |
| **Audio** | Microphone recording (configurable duration) |
| **Files** | Remote file browser, file pull (up to 20 MB) |
| **Keylogger** | Accessibility-based text capture per-app |
| **Notifications** | All app notifications intercepted |
| **Nearby** | Bluetooth device scan + Wi-Fi scan with exploitability rating |
| **Control** | Send SMS, make calls, vibrate |
| **Persistence** | Boot receiver, START_STICKY service, wake lock |

---

## Quick Start — Server

```bash
cd server
pip install -r requirements.txt

# Optional env vars
export ADMIN_USER=admin
export ADMIN_PASS=yourpassword
export PORT=5000

python app.py
```

Open `http://YOUR_SERVER:5000/login` in your browser.

---

## Build APK — Local

**Requirements:** JDK 17, Android SDK, `ANDROID_HOME` set.

```bash
python3 builder/build.py --c2 http://YOUR_SERVER_IP:5000
# Output: verrat-signed.apk
```

---

## Build APK — GitHub Actions

1. Push to `main` or run **Actions → Build verRat APK → Run workflow**
2. Enter your C2 URL when prompted
3. Download `verrat-apk` from the workflow artifacts

---

## Nearby Device Exploitability Ratings

| Rating | Criteria |
|---|---|
| **easy** | Open Wi-Fi, WEP encryption, or Bluetooth RSSI ≥ −60 dBm |
| **medium** | WPS enabled + strong signal, or known vulnerable router brand |
| **hard** | WPA2/3, weak signal |

---

## Permissions Required on Device

SMS, Contacts, Call Log, Camera, Microphone, Location (fine + background),
Storage, Bluetooth, Boot receiver, Notification Listener, Accessibility Service.

---

## C2 Commands Reference

| Command | Description |
|---|---|
| `get_sms` | Collect all SMS messages |
| `get_contacts` | Collect contacts |
| `get_calls` | Collect call logs |
| `get_location` | Get last-known GPS/Network location |
| `scan_nearby` | Bluetooth + Wi-Fi scan with exploitability |
| `camera` | Capture photo `{facing: front\|back}` |
| `start_camera_stream` | Start live camera stream |
| `stop_stream` | Stop camera stream |
| `record_mic` | Record mic `{duration: seconds}` |
| `list_files` | List directory `{path: /sdcard}` |
| `pull_file` | Download file `{path: /sdcard/file.txt}` |
| `get_apps` | List installed applications |
| `get_phone_data` | SIM info, carrier, number |
| `send_sms` | Send SMS `{number, text}` |
| `call` | Make phone call `{number}` |
| `vibrate` | Vibrate device |

---

## Notes

- Change `C2_URL` in `SocketClient.java` or use the builder/CI to inject it automatically.
- For background location on Android 10+, the `ACCESS_BACKGROUND_LOCATION` permission
  must be granted separately by the user.
- Screen capture requires a `MediaProjection` token obtained from a visible activity
  (plan a launcher activity that requests it on first run).
