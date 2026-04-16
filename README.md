# GHAS Getting Started Demo 🔒

GitHub Advanced Security (GHAS) の機能をデモするためのリポジトリです。

> ⚠️ **注意**: このリポジトリには**意図的に脆弱なコード**が含まれています。教育・デモ目的のみで使用してください。本番環境では絶対に使用しないでください。

## デモ対象のGHAS機能

### 1. Code Scanning (CodeQL)
コード内のセキュリティ脆弱性を自動検出します。

| 言語 | 脆弱性の例 |
|------|-----------|
| JavaScript | SQLインジェクション、XSS、パストラバーサル |
| Python | SQLインジェクション、コマンドインジェクション、安全でないデシリアライゼーション |
| Java | SQLインジェクション、Log4Shell、XXE |

### 2. Secret Scanning
コード内にハードコードされた認証情報・シークレットを検出します。

- AWS アクセスキー
- GitHub Personal Access Token
- データベース接続文字列
- APIキー

### 3. Dependabot
依存関係の既知の脆弱性を検出し、自動的にPRを作成します。

| 言語 | パッケージマネージャ | 脆弱な依存関係の例 |
|------|---------------------|-------------------|
| JavaScript | npm | lodash, jsonwebtoken |
| Python | pip | Django, PyYAML, Jinja2 |
| Java | Maven | Log4j, Commons Collections |

## リポジトリ構成

```
.
├── .github/
│   ├── workflows/
│   │   └── codeql.yml          # CodeQL Code Scanning 設定
│   └── dependabot.yml          # Dependabot 設定
├── javascript/
│   ├── package.json            # 脆弱な npm 依存関係
│   ├── app.js                  # 脆弱な Express アプリ
│   └── utils.js                # ハードコードされたシークレット
├── python/
│   ├── requirements.txt        # 脆弱な pip 依存関係
│   ├── app.py                  # 脆弱な Flask アプリ
│   └── config.py               # ハードコードされたシークレット
└── java/
    ├── pom.xml                 # 脆弱な Maven 依存関係
    └── src/main/java/com/example/
        ├── App.java            # 脆弱な Java アプリ
        └── DatabaseHelper.java # SQLインジェクション例
```

## セットアップ方法

1. このリポジトリを Organization にプッシュ
2. リポジトリの Settings > Code security で GHAS 機能を有効化:
   - **Code scanning**: CodeQL の「Set up」をクリック（またはActions が自動実行）
   - **Secret scanning**: 「Enable」をクリック
   - **Dependabot alerts**: 「Enable」をクリック
   - **Dependabot security updates**: 「Enable」をクリック
3. Security タブでアラートを確認

## デモの進め方

### Step 1: Security Overview の確認
Organization の Security タブで全体のセキュリティ状況を確認します。

### Step 2: Code Scanning アラートの確認
- Repository > Security > Code scanning alerts
- アラートの詳細、データフロー、修正提案を確認

### Step 3: Secret Scanning アラートの確認
- Repository > Security > Secret scanning alerts
- 検出されたシークレットの種類と場所を確認

### Step 4: Dependabot アラートの確認
- Repository > Security > Dependabot alerts
- 脆弱な依存関係の一覧と修正PRを確認

### Step 5: 修正のデモ
- Dependabot が自動作成した PR をマージ
- Code Scanning のアラートを修正し、PR で再スキャン
