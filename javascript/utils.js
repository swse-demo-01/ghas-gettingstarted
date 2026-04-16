// -------------------------------------------------------
// Secret Scanning デモ用
// 以下のシークレットは意図的にハードコードされたダミーです
// -------------------------------------------------------

module.exports = {
    // AWS アクセスキー（ダミー）
    aws: {
        accessKeyId: 'AKIAIOSFODNN7EXAMPLE',
        secretAccessKey: 'wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY',
        region: 'ap-northeast-1'
    },

    // データベース接続設定
    database: {
        host: 'prod-db.example.com',
        port: 3306,
        username: 'admin',
        password: 'SuperSecretP@ssw0rd!2024',
        database: 'production'
    },

    // GitHub Personal Access Token（ダミー）
    github: {
        token: 'ghp_ABCDEFGHIJKLMNOPQRSTUVWXYZabcdef12'
    },

    // Slack Webhook URL（ダミー）
    slack: {
        webhookUrl: 'https://hooks.slack.com/services/T00000000/B00000000/XXXXXXXXXXXXXXXXXXXXXXXX'
    },

    // SendGrid API Key（ダミー）
    email: {
        apiKey: 'SG.XXXXXXXXXXXXXXXXXXXX.XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX'
    },

    // JWT シークレット
    jwt: {
        secret: 'my-super-secret-jwt-key-12345'
    }
};
