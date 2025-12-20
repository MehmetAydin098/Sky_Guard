package com.example.skyguard.database;

import com.example.skyguard.model.HavaAraci;
import com.example.skyguard.model.Helikopter;
import com.example.skyguard.model.KargoUcagi;
import com.example.skyguard.model.YolcuUcagi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeriTabaniYoneticisi {

    // Veritabanı dosyasının adı (Proje klasöründe oluşur)
    private static final String DB_URL = "jdbc:sqlite:skyguard.db";

    // 1. Tabloyu Kur (Program ilk açıldığında çalışacak)
    public static void tabloOlustur() {
        String sql = "CREATE TABLE IF NOT EXISTS ucaklar (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tip TEXT NOT NULL," +
                "kuyruk_no TEXT NOT NULL," +
                "agirlik INTEGER" +
                ");";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Veritabanı bağlantısı ve tablo kontrolü başarılı.");
        } catch (SQLException e) {
            System.out.println("Veritabanı hatası: " + e.getMessage());
        }
    }

    // 2. Uçak Ekle (Kuyruğa giren uçağı kaydeder)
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

    // 3. Uçağı Sil (Kalkış yapan uçağı veritabanından siler)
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

    // 4. Eski Kayıtları Getir (Program açılınca eski listeyi yüklemek için)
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

                // Gelen veriye göre doğru nesneyi oluştur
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

    // ... (Diğer metotların altına ekle) ...

    // [YENİ] Kullanıcı Giriş Kontrolü (DB'den bakar)
    public static boolean girisYap(String kullaniciAdi, String sifre) {
        // Senin veritabanındaki sütun adlarına göre sorgu:
        String sql = "SELECT * FROM personel WHERE kullanici_adi = ? AND sifre = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, kullaniciAdi);
            pstmt.setString(2, sifre);

            ResultSet rs = pstmt.executeQuery();

            // Eğer kayıt varsa true döner (Giriş Başarılı)
            return rs.next();

        } catch (SQLException e) {
            System.out.println("Giriş hatası: " + e.getMessage());
            return false;
        }
    }
}










