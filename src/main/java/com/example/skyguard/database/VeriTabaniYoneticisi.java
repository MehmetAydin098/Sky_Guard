package com.example.skyguard.database;

import com.example.skyguard.model.HavaAraci;
import com.example.skyguard.model.Helikopter;
import com.example.skyguard.model.KargoUcagi;
import com.example.skyguard.model.YolcuUcagi;
import com.example.skyguard.personel.KuleGorevlisi; // Bunu eklemeyi unutma!

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeriTabaniYoneticisi {

    private static final String DB_URL = "jdbc:sqlite:skyguard.db";

    public static void tabloOlustur() {
        // Uçaklar tablosu
        String sqlUcak = "CREATE TABLE IF NOT EXISTS ucaklar (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tip TEXT NOT NULL," +
                "kuyruk_no TEXT NOT NULL," +
                "agirlik INTEGER" +
                ");";

        // Personel tablosu (Eğer yoksa oluşturur, varsa dokunmaz)
        String sqlPersonel = "CREATE TABLE IF NOT EXISTS personel (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "kullanici_adi TEXT," +
                "sifre TEXT," +
                "ad_soyad TEXT," +
                "yetki_seviyesi INTEGER" +
                ");";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUcak);
            stmt.execute(sqlPersonel);
            // System.out.println("Veritabanı tabloları kontrol edildi.");
        } catch (SQLException e) {
            System.out.println("Veritabanı hatası: " + e.getMessage());
        }
    }

    public static void ucakEkle(HavaAraci arac) {
        String sql = "INSERT INTO ucaklar(tip, kuyruk_no, agirlik) VALUES(?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, arac.getTipAdi());
            pstmt.setString(2, arac.getKuyrukNo());
            pstmt.setInt(3, arac.getAgirlik());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Kayıt eklenemedi: " + e.getMessage());
        }
    }

    public static void ucakSil(String kuyrukNo) {
        String sql = "DELETE FROM ucaklar WHERE kuyruk_no = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kuyrukNo);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public static List<HavaAraci> kuyruguYukle() {
        List<HavaAraci> liste = new ArrayList<>();
        String sql = "SELECT * FROM ucaklar";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String tip = rs.getString("tip");
                String kNo = rs.getString("kuyruk_no");
                int agirlik = rs.getInt("agirlik");

                if (tip.equals("Helikopter")) {
                    liste.add(new Helikopter(kNo, agirlik));
                } else if (tip.equals("Kargo Uçağı")) {
                    liste.add(new KargoUcagi(kNo, agirlik));
                } else {
                    liste.add(new YolcuUcagi(kNo, agirlik));
                }
            }
        } catch (SQLException e) {
            System.out.println("Veri okuma hatası: " + e.getMessage());
        }
        return liste;
    }

    // --- [YENİ VE ÖNEMLİ METOT] ---
    // Kullanıcı adı ve şifreyi kontrol eder.
    // Doğruysa veritabanındaki bilgilerle bir 'KuleGorevlisi' nesnesi oluşturup döndürür.
    // Yanlışsa 'null' döndürür.
    public static KuleGorevlisi kullaniciGetir(String kAdi, String sifre) {
        String sql = "SELECT * FROM personel WHERE kullanici_adi = ? AND sifre = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, kAdi);
            pstmt.setString(2, sifre);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Veritabanından verileri çekiyoruz
                int id = rs.getInt("id");
                String tamAd = rs.getString("ad_soyad"); // Örn: "Ahmet Yılmaz"
                int yetki = rs.getInt("yetki_seviyesi");

                // İsim ve Soyismi ayırma işlemi (Constructor ayrı istiyor)
                String[] isimler = tamAd.split(" ", 2);
                String ad = isimler[0];
                String soyad = (isimler.length > 1) ? isimler[1] : "";

                // Gerçek verilerle nesneyi oluşturup döndürüyoruz
                return new KuleGorevlisi(ad, soyad, id, "08:00-18:00", yetki);
            }

        } catch (SQLException e) {
            System.out.println("Kullanıcı sorgulama hatası: " + e.getMessage());
        }
        return null; // Kullanıcı bulunamadı
    }
}