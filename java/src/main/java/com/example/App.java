package com.example;

import java.io.*;
import java.sql.*;
import java.util.Base64;
import javax.servlet.http.*;
import javax.xml.parsers.*;
import org.xml.sax.InputSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * GHAS デモ用 - 意図的に脆弱なコードを含むサーブレット
 * 教育・デモ目的のみ。本番環境では絶対に使用しないでください。
 */
public class App extends HttpServlet {

    private static final Logger logger = LogManager.getLogger(App.class);

    // -------------------------------------------------------
    // 脆弱性1: SQL Injection
    // ユーザー入力を直接SQLクエリに埋め込んでいる
    // -------------------------------------------------------
    protected void doGetUsers(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String username = request.getParameter("username");
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/demo", "root", "password123");
            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM users WHERE username = '" + username + "'";
            ResultSet rs = stmt.executeQuery(query);

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            while (rs.next()) {
                out.println("<p>" + rs.getString("username") + "</p>");
            }
            conn.close();
        } catch (SQLException e) {
            logger.error("Database error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------
    // 脆弱性2: Log4Shell (CVE-2021-44228)
    // ユーザー入力をログに記録 → JNDI Lookup が発動
    // -------------------------------------------------------
    protected void doGetSearch(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String searchTerm = request.getParameter("q");
        logger.info("User searched for: " + searchTerm);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Search Results for: " + searchTerm + "</h1>");
        out.println("</body></html>");
    }

    // -------------------------------------------------------
    // 脆弱性3: XXE (XML External Entity) Injection
    // 外部エンティティの解決を無効化していない
    // -------------------------------------------------------
    protected void doPostXml(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            org.w3c.dom.Document doc = builder.parse(
                new InputSource(request.getInputStream()));

            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.println("XML parsed successfully");
        } catch (Exception e) {
            logger.error("XML parsing error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------
    // 脆弱性4: Path Traversal
    // ユーザー入力でファイルパスを構築
    // -------------------------------------------------------
    protected void doGetFile(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String filename = request.getParameter("name");
        File file = new File("/data/uploads/" + filename);
        FileInputStream fis = new FileInputStream(file);

        response.setContentType("application/octet-stream");
        OutputStream out = response.getOutputStream();
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = fis.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }
        fis.close();
    }

    // -------------------------------------------------------
    // 脆弱性5: Insecure Deserialization
    // 信頼できないデータを ObjectInputStream で復元
    // -------------------------------------------------------
    protected void doPostDeserialize(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            ObjectInputStream ois = new ObjectInputStream(request.getInputStream());
            Object obj = ois.readObject();
            response.getWriter().println("Deserialized: " + obj.toString());
        } catch (ClassNotFoundException e) {
            logger.error("Deserialization error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------
    // 脆弱性6: XSS (Reflected Cross-Site Scripting)
    // ユーザー入力をサニタイズせずにHTMLに出力
    // -------------------------------------------------------
    protected void doGetGreet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String name = request.getParameter("name");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello, " + name + "!</h1>");
        out.println("</body></html>");
    }
}
