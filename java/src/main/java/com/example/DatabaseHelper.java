package com.example;

import java.sql.*;

/**
 * GHAS デモ用 - SQL Injection の追加例
 * 教育・デモ目的のみ。
 */
public class DatabaseHelper {

    // -------------------------------------------------------
    // Secret Scanning デモ用
    // 以下のシークレットは意図的にハードコードされたダミーです
    // -------------------------------------------------------
    private static final String DB_URL = "jdbc:mysql://prod-db.example.com:3306/production";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "SuperSecretP@ssw0rd!2024";

    // AWS 認証情報（ダミー）
    private static final String AWS_ACCESS_KEY = "AKIAIOSFODNN7EXAMPLE";
    private static final String AWS_SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";

    // GitHub Token（ダミー）
    private static final String GITHUB_TOKEN = "ghp_ABCDEFGHIJKLMNOPQRSTUVWXYZabcdef12";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    // -------------------------------------------------------
    // 脆弱性: SQL Injection (複数パターン)
    // -------------------------------------------------------

    /**
     * ユーザー名で検索 - 文字列結合によるSQLインジェクション
     */
    public ResultSet findByUsername(String username) throws SQLException {
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(
            "SELECT * FROM users WHERE username = '" + username + "'");
    }

    /**
     * ユーザーIDで検索 - 文字列結合によるSQLインジェクション
     */
    public ResultSet findById(String id) throws SQLException {
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(
            "SELECT * FROM users WHERE id = " + id);
    }

    /**
     * ユーザー削除 - 文字列結合によるSQLインジェクション
     */
    public void deleteUser(String userId) throws SQLException {
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        stmt.executeUpdate("DELETE FROM users WHERE id = " + userId);
    }

    /**
     * 注文検索 - 文字列結合によるSQLインジェクション
     */
    public ResultSet searchOrders(String keyword) throws SQLException {
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(
            "SELECT * FROM orders WHERE description LIKE '%" + keyword + "%'");
    }
}
