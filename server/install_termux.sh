#!/data/data/com.termux/files/usr/bin/bash
# تثبيت سريع على Termux — يتجنب Rust packages

echo "[•] تثبيت المكتبات..."
pip install \
  "fastapi==0.104.1" \
  "uvicorn==0.24.0" \
  "websockets==12.0" \
  "jinja2==3.1.4" \
  "python-multipart==0.0.9" \
  "aiofiles==23.2.1" \
  "sqlalchemy==2.0.30" \
  "alembic==1.13.1" \
  "python-jose[cryptography]==3.3.0" \
  "passlib[bcrypt]==1.7.4" \
  "httpx==0.25.2" \
  "requests==2.31.0" \
  "anyio==3.7.1" \
  "sniffio==1.3.0"

echo "[✔] تم التثبيت"
echo ""
echo "تشغيل السيرفر:"
echo "  python -m uvicorn app:app --host 0.0.0.0 --port 8000"
