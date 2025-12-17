package com.example.skyguard.db;

import java.sql.*;

public class VeritabaniYoneticisi {

    // Veritabanı dosyasının yolu (Proje ana dizininde olduğu için direkt adını yazıyoruz)
    private static final String URL = "jdbc:sqlite:skyguard.db";

    // 1. Veritabanına Bağlanma Metodu
    private static Connection baglan() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // 2. Kullanıcı Giriş Kontrolü (Login Logic)
    public static boolean girisYap(String kullaniciAdi, String sifre) {
        // SQL Sorgusu: Bu kullanıcı adı ve şifreye sahip biri var mı?
        String sql = "SELECT * FROM personel WHERE kullanici_adi = ? AND sifre = ?";

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Soru işaretlerinin yerine verileri koyuyoruz (Güvenlik için)
            pstmt.setString(1, kullaniciAdi);
            pstmt.setString(2, sifre);

            ResultSet rs = pstmt.executeQuery();

            // Eğer sonuç dönerse (rs.next() true ise) böyle bir kullanıcı var demektir
            if (rs.next()) {
                System.out.println("Giriş Başarılı! Yetki Seviyesi: " + rs.getInt("yetki_seviyesi"));
                return true;
            } else {
                System.out.println("Giriş Başarısız! Kullanıcı adı veya şifre yanlış.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Veritabanı Hatası: " + e.getMessage());
            return false;
        }
    }

    //  TEST METODU (Main)
    // Sadece bu sınıfın çalışıp çalışmadığını denemek için buraya yazdık.
    // Proje bitince silebiliriz.
    public static void main(String[] args) {
        System.out.println("Veritabanı Testi Başlıyor...");

        // TEST 1: Doğru bilgilerle deneme (admin - 1234)
        System.out.print("Test 1 (Doğru Bilgi): ");
        boolean sonuc1 = girisYap("admin", "1234");

        // TEST 2: Yanlış şifreyle deneme
        System.out.print("Test 2 (Yanlış Şifre): ");
        boolean sonuc2 = girisYap("admin", "yanlisSifre");

        // TEST 3: Olmayan kullanıcı
        System.out.print("Test 3 (Olmayan Kullanıcı): ");
        boolean sonuc3 = girisYap("mehmet", "1234");
    }
}