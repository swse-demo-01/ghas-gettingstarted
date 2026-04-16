const express = require('express');
const mysql = require('mysql');
const path = require('path');
const { exec } = require('child_process');
const fs = require('fs');

const app = express();
app.use(express.urlencoded({ extended: true }));
app.use(express.json());

const db = mysql.createConnection({
    host: 'localhost',
    user: 'root',
    password: 'password123',
    database: 'demo'
});

// -------------------------------------------------------
// 脆弱性1: SQL Injection
// ユーザー入力を直接SQLクエリに埋め込んでいる
// -------------------------------------------------------
app.get('/users', (req, res) => {
    const username = req.query.username;
    const query = "SELECT * FROM users WHERE username = '" + username + "'";
    db.query(query, (err, results) => {
        if (err) {
            res.status(500).send('Database error');
            return;
        }
        res.json(results);
    });
});

// -------------------------------------------------------
// 脆弱性2: Cross-Site Scripting (XSS)
// ユーザー入力をサニタイズせずにHTMLに埋め込んでいる
// -------------------------------------------------------
app.get('/search', (req, res) => {
    const searchTerm = req.query.q;
    res.send(`
        <html>
        <body>
            <h1>Search Results</h1>
            <p>You searched for: ${searchTerm}</p>
        </body>
        </html>
    `);
});

// -------------------------------------------------------
// 脆弱性3: Command Injection
// ユーザー入力をシェルコマンドに直接渡している
// -------------------------------------------------------
app.get('/ping', (req, res) => {
    const host = req.query.host;
    exec('ping -c 3 ' + host, (error, stdout, stderr) => {
        res.send(`<pre>${stdout}</pre>`);
    });
});

// -------------------------------------------------------
// 脆弱性4: Path Traversal
// ユーザー入力でファイルパスを構築している
// -------------------------------------------------------
app.get('/file', (req, res) => {
    const filename = req.query.name;
    const filePath = path.join('/data/uploads', filename);
    fs.readFile(filePath, 'utf8', (err, data) => {
        if (err) {
            res.status(404).send('File not found');
            return;
        }
        res.send(data);
    });
});

// -------------------------------------------------------
// 脆弱性5: Open Redirect
// ユーザー入力をリダイレクト先として使用している
// -------------------------------------------------------
app.get('/redirect', (req, res) => {
    const url = req.query.url;
    res.redirect(url);
});

// -------------------------------------------------------
// 脆弱性6: Insecure JWT
// アルゴリズムを "none" で許可、弱い秘密鍵
// -------------------------------------------------------
const jwt = require('jsonwebtoken');
const SECRET = 'secret';

app.post('/login', (req, res) => {
    const { username, password } = req.body;
    // 認証を省略（デモ用）
    const token = jwt.sign({ user: username, role: 'admin' }, SECRET);
    res.json({ token });
});

app.get('/admin', (req, res) => {
    const token = req.headers.authorization;
    try {
        const decoded = jwt.verify(token, SECRET, { algorithms: ['HS256', 'none'] });
        res.json({ message: 'Welcome admin', user: decoded });
    } catch (e) {
        res.status(401).send('Unauthorized');
    }
});

app.listen(3000, () => {
    console.log('Server running on port 3000');
});
