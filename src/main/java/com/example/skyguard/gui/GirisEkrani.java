package com.example.skyguard.gui;

import com.example.skyguard.personel.KuleGorevlisi;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GirisEkrani {

    // JavaFX ile basit GUI kullanımı
    public void goster(Stage stage) {

        // 1. DÜZEN (Layout): Elemanları alt alta dizen kutu (VBox)
        VBox kokPanel = new VBox(15); // Elemanlar arası 15px boşluk
        kokPanel.setPadding(new Insets(40)); // Kenarlardan 40px boşluk
        kokPanel.setAlignment(Pos.CENTER);   // Her şeyi ortala
        kokPanel.setStyle("-fx-background-color: #f4f6f7;"); // Açık gri arka plan

        // 2. BAŞLIK
        Label baslikLabel = new Label("SkyGuard Kule Giriş");
        baslikLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        baslikLabel.setTextFill(Color.DARKBLUE);

        // 3. KULLANICI ADI GİRİŞİ
        TextField kullaniciAdiField = new TextField();
        kullaniciAdiField.setPromptText("Kullanıcı Adı (Örn: admin)");
        kullaniciAdiField.setMaxWidth(250); // Kutucuk çok uzamasın

        // 4. ŞİFRE GİRİŞİ
        PasswordField sifreField = new PasswordField();
        sifreField.setPromptText("Şifre");
        sifreField.setMaxWidth(250);

        // 5. GİRİŞ BUTONU
        Button girisButton = new Button("Sisteme Giriş Yap");
        // CSS benzeri stil tanımlama (Yeşil buton, beyaz yazı)
        girisButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        girisButton.setPrefWidth(250);

        // 6. MESAJ ALANI (Hata veya Başarı mesajı için)
        Label mesajLabel = new Label();

        // 7. BUTON AKSİYONU (Mantık Kısmı)
        // Kullanıcıdan seçim/giriş alma ve fonksiyon tetikleme
        girisButton.setOnAction(e -> {
            String kAd = kullaniciAdiField.getText();
            String sifre = sifreField.getText();

            // Basit doğrulama (İleride burayı veritabanına bağlayabiliriz)
            if (kAd.equals("admin") && sifre.equals("123")) {
                mesajLabel.setTextFill(Color.GREEN);
                mesajLabel.setText("Giriş Başarılı! Yönlendiriliyorsunuz...");

                // Model katmanındaki KuleGorevlisi sınıfını kullanıyoruz
                KuleGorevlisi aktifKullanici = new KuleGorevlisi("Ahmet", "Yılmaz", 101, "08:00-16:00", 2);

                // Ana Ekrana Geçiş
                SkyGuardEkrani anaEkran = new SkyGuardEkrani();
                anaEkran.goster(stage); // Mevcut pencereyi (stage) ana ekrana çevirir
                System.out.println("Giriş yapan personel: " + aktifKullanici.getTamAd()); // Konsol kontrolü

            } else {
                mesajLabel.setTextFill(Color.RED);
                mesajLabel.setText("Hatalı Kullanıcı Adı veya Şifre!");
            }
        });

        // 8. Elemanları Panele Ekleme
        kokPanel.getChildren().addAll(baslikLabel, new Label("Kullanıcı Adı:"), kullaniciAdiField, new Label("Şifre:"), sifreField, girisButton, mesajLabel);

        // 9. Sahneyi Oluştur ve Göster
        Scene sahne = new Scene(kokPanel, 400, 450);
        stage.setTitle("SkyGuard v1.0 - Giriş");
        stage.setScene(sahne);
        stage.show();
    }
}