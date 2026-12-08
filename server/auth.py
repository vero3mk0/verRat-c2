import os
import datetime
from typing import Optional

import bcrypt
from jose import JWTError, jwt
from fastapi import Cookie, HTTPException

SECRET_KEY  = os.getenv("SECRET_KEY", "verrat-secret-change-me-in-production")
ALGORITHM   = "HS256"
EXPIRE_HOURS = 24

# ── بيانات المستخدمين ─────────────────────────────────────────────────────────────────
# FIX: use bcrypt directly — passlib 1.7.4 is incompatible with bcrypt 5.x
def _hash(password: str) -> bytes:
    return bcrypt.hashpw(password.encode(), bcrypt.gensalt())

def _verify(password: str, hashed: bytes) -> bool:
    try:
        return bcrypt.checkpw(password.encode(), hashed)
    except Exception:
        return False

USERS = {
    "admin":    {"hash": _hash("verrat2024"), "role": "admin"},
    "operator": {"hash": _hash("op2024"),     "role": "operator"},
    "viewer":   {"hash": _hash("view2024"),   "role": "viewer"},
}

# ── JWT ─────────────────────────────────────────────────────────────────────────────
def create_token(username: str, role: str) -> str:
    expire = datetime.datetime.utcnow() + datetime.timedelta(hours=EXPIRE_HOURS)
    return jwt.encode(
        {"sub": username, "role": role, "exp": expire},
        SECRET_KEY, algorithm=ALGORITHM
    )


def decode_token(token: str) -> Optional[dict]:
    try:
        return jwt.decode(token, SECRET_KEY, algorithms=[ALGORITHM])
    except JWTError:
        return None


def login_user(username: str, password: str) -> Optional[str]:
    user = USERS.get(username)
    if not user:
        return None
    if not _verify(password, user["hash"]):
        return None
    return create_token(username, user["role"])


def require_auth(token: Optional[str] = Cookie(default=None)) -> dict:
    if not token:
        raise HTTPException(status_code=302, headers={"Location": "/login"})
    payload = decode_token(token)
    if not payload:
        raise HTTPException(status_code=302, headers={"Location": "/login"})
    return payload


def require_admin(token: Optional[str] = Cookie(default=None)) -> dict:
    payload = require_auth(token)
    if payload.get("role") not in ("admin",):
        raise HTTPException(status_code=403, detail="غير مصرح")
    return payload
