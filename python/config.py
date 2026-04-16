# -------------------------------------------------------
# Secret Scanning デモ用
# 以下のシークレットは意図的にハードコードされたダミーです
# -------------------------------------------------------

# AWS 認証情報（ダミー）
AWS_ACCESS_KEY_ID = "AKIAIOSFODNN7EXAMPLE"
AWS_SECRET_ACCESS_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY"

# データベース接続文字列（ダミー）
DATABASE_URL = "postgresql://admin:SuperSecretP@ssw0rd@prod-db.example.com:5432/production"

# GitHub Personal Access Token（ダミー）
GITHUB_TOKEN = "ghp_ABCDEFGHIJKLMNOPQRSTUVWXYZabcdef12"

# Stripe API Key（ダミー）
STRIPE_SECRET_KEY = "sk_live_XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

# Azure Storage Account Key（ダミー）
AZURE_STORAGE_KEY = "AbCdEfGhIjKlMnOpQrStUvWxYz0123456789+/AbCdEfGhIjKlMnOpQrStUvWxYz0123456789+/1234=="

# Google Cloud API Key（ダミー）
GOOGLE_API_KEY = "AIzaSyA-XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

# Mailgun API Key（ダミー）
MAILGUN_API_KEY = "key-XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

# Twilio Auth Token（ダミー）
TWILIO_AUTH_TOKEN = "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6"

config = {
    "secret_key": "flask-secret-key-should-not-be-here",
    "jwt_secret": "jwt-secret-key-12345",
    "encryption_key": "my-encryption-key-never-share-this",
}
