import os
import datetime
from passlib.context import CryptContext
from jose import JWTError, jwt
from fastapi import Depends, HTTPException, status, Cookie
from fastapi.security import OAuth2PasswordBearer
from typing import Optional

SECRET_KEY  = os.getenv("SECRET_KEY", "change_me_in_production_32chars!!")
ALGORITHM   = "HS256"
ACCESS_TOKEN_EXPIRE_MINUTES = 1440  # 24h

pwd_context = CryptContext(schemes=["bcrypt"], deprecated="auto")

# Default admin — hash of "verrat2024"
ADMIN_HASH = pwd_context.hash("verrat2024")

USERS = {
    "admin":    {"hash": ADMIN_HASH, "role": "admin"},
    "operator": {"hash": pwd_context.hash("op2024"),  "role": "operator"},
    "viewer":   {"hash": pwd_context.hash("view2024"),"role": "viewer"},
}


def verify_password(plain: str, hashed: str) -> bool:
    return pwd_context.verify(plain, hashed)


def create_access_token(data: dict) -> str:
    to_encode = data.copy()
    expire = datetime.datetime.utcnow() + datetime.timedelta(minutes=ACCESS_TOKEN_EXPIRE_MINUTES)
    to_encode["exp"] = expire
    return jwt.encode(to_encode, SECRET_KEY, algorithm=ALGORITHM)


def decode_token(token: str) -> Optional[dict]:
    try:
        return jwt.decode(token, SECRET_KEY, algorithms=[ALGORITHM])
    except JWTError:
        return None


def login_user(username: str, password: str) -> Optional[str]:
    user = USERS.get(username)
    if not user:
        return None
    if not verify_password(password, user["hash"]):
        return None
    return create_access_token({"sub": username, "role": user["role"]})


def require_auth(token: Optional[str] = Cookie(default=None, alias="token")):
    if not token:
        raise HTTPException(status_code=302, headers={"Location": "/login"})
    payload = decode_token(token)
    if not payload:
        raise HTTPException(status_code=302, headers={"Location": "/login"})
    return payload


def require_admin(user=Depends(require_auth)):
    if user.get("role") != "admin":
        raise HTTPException(status_code=403, detail="Admin only")
    return user
