import os
import subprocess
import sqlite3
import pickle
import yaml
from flask import Flask, request, render_template_string, redirect, send_file

app = Flask(__name__)

# データベース接続
def get_db():
    conn = sqlite3.connect('demo.db')
    return conn


# -------------------------------------------------------
# 脆弱性1: SQL Injection
# ユーザー入力を直接SQLクエリに埋め込んでいる
# -------------------------------------------------------
@app.route('/users')
def get_users():
    username = request.args.get('username', '')
    conn = get_db()
    cursor = conn.cursor()
    query = "SELECT * FROM users WHERE username = '" + username + "'"
    cursor.execute(query)
    results = cursor.fetchall()
    conn.close()
    return str(results)


# -------------------------------------------------------
# 脆弱性2: Server-Side Template Injection (SSTI)
# ユーザー入力をテンプレートとして直接レンダリング
# -------------------------------------------------------
@app.route('/greet')
def greet():
    name = request.args.get('name', 'World')
    template = '<h1>Hello ' + name + '!</h1>'
    return render_template_string(template)


# -------------------------------------------------------
# 脆弱性3: Command Injection
# ユーザー入力をシェルコマンドに直接渡している
# -------------------------------------------------------
@app.route('/lookup')
def dns_lookup():
    domain = request.args.get('domain', '')
    result = subprocess.check_output('nslookup ' + domain, shell=True)
    return result


# -------------------------------------------------------
# 脆弱性4: Insecure Deserialization (pickle)
# 信頼できないデータを pickle で復元
# -------------------------------------------------------
@app.route('/load', methods=['POST'])
def load_data():
    data = request.get_data()
    obj = pickle.loads(data)
    return str(obj)


# -------------------------------------------------------
# 脆弱性5: Unsafe YAML Loading
# yaml.load() を FullLoader 以外で使用
# -------------------------------------------------------
@app.route('/parse-yaml', methods=['POST'])
def parse_yaml():
    content = request.get_data(as_text=True)
    data = yaml.load(content)
    return str(data)


# -------------------------------------------------------
# 脆弱性6: Path Traversal
# ユーザー入力でファイルパスを制御
# -------------------------------------------------------
@app.route('/download')
def download_file():
    filename = request.args.get('file', '')
    file_path = os.path.join('/data/uploads', filename)
    return send_file(file_path)


# -------------------------------------------------------
# 脆弱性7: Open Redirect
# ユーザー入力をリダイレクト先として使用
# -------------------------------------------------------
@app.route('/redirect')
def open_redirect():
    url = request.args.get('url', '/')
    return redirect(url)


# -------------------------------------------------------
# 脆弱性8: Hardcoded Password
# パスワードがコード内にハードコードされている
# -------------------------------------------------------
@app.route('/admin-login', methods=['POST'])
def admin_login():
    password = request.form.get('password', '')
    if password == 'admin123!':
        return 'Welcome, admin!'
    return 'Access denied', 401


if __name__ == '__main__':
    app.run(debug=True, host='0.0.0.0')
