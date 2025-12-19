package com.example.skyguard.gui;

import com.example.skyguard.database.VeriTabaniYoneticisi; // Veritabanı Sınıfımız
import com.example.skyguard.exception.RiskliHavaException;
import com.example.skyguard.model.HavaAraci;
import com.example.skyguard.model.HavaDurumu;
import com.example.skyguard.util.HavaKuyrugu;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SkyGuardEkrani {

    // --- DEĞİŞKENLER ---
    // Generics kullanımı: Mantıksal kuyruk (RAM'de yaşar)
    private HavaKuyrugu<HavaAraci> kalkisKuyrugu = new HavaKuyrugu<>();

    // Görsel Listesi: Ekranda göreceğimiz kuyruk
    private ListView<String> kuyrukListesiGorsel = new ListView<>();

    // Log alanı
    private TextArea logAlani;

    public void goster(Stage stage) {

        // --- 1. AÇILIŞ İŞLEMLERİ (Veritabanı Başlatma) ---
        VeriTabaniYoneticisi.tabloOlustur(); // Tablo yoksa oluşturur
        veritabaniVerileriniYukle(); // Eski kayıtları geri getirir

        // --- 2. SOL PANEL: Veri Giriş Kısmı ---
        VBox solPanel = new VBox(15);
        solPanel.setPadding(new Insets(20));
        solPanel.setStyle("-fx-background-color: #ecf0f1; -fx-border-color: #bdc3c7; -fx-border-width: 2px;");
        solPanel.setPrefWidth(350);

        Label baslikSol = new Label("Kule Kontrol Paneli");
        baslikSol.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        baslikSol.setTextFill(Color.DARKSLATEGRAY);

        // Hava Durumu
        Label lblHava = new Label("--- Hava Durumu ---");
        TextField txtRuzgar = new TextField();
        txtRuzgar.setPromptText("Rüzgar Hızı (km/s)");
        TextField txtGorus = new TextField();
        txtGorus.setPromptText("Görüş Mesafesi (m)");
        CheckBox chkYagis = new CheckBox("Yağış Var mı?");
        CheckBox chkPistBuzlu = new CheckBox("Pist Buzlu mu?");

        // Uçak Bilgileri
        Label lblUcak = new Label("--- Uçak Bilgileri ---");
        ComboBox<String> cmbUcakTipi = new ComboBox<>();
        cmbUcakTipi.getItems().addAll("Yolcu Uçağı", "Kargo Uçağı", "Helikopter");
        cmbUcakTipi.setPromptText("Araç Tipi Seçiniz");
        cmbUcakTipi.getSelectionModel().selectFirst();

        TextField txtKuyrukNo = new TextField();
        txtKuyrukNo.setPromptText("Kuyruk No (Örn: TK-1923)");
        TextField txtAgirlik = new TextField();
        txtAgirlik.setPromptText("Ağırlık (kg)");

        // Buton: İzin İste
        Button btnKontrol = new Button("KALKIŞ İZNİ İSTE");
        btnKontrol.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
        btnKontrol.setMaxWidth(Double.MAX_VALUE);

        solPanel.getChildren().addAll(
                baslikSol,
                lblHava, txtRuzgar, txtGorus, chkYagis, chkPistBuzlu, new Separator(),
                lblUcak, cmbUcakTipi, txtKuyrukNo, txtAgirlik,
                new Separator(), btnKontrol
        );

        // --- 3. SAĞ PANEL: Kuyruk ve Loglar ---
        VBox sagPanel = new VBox(10);
        sagPanel.setPadding(new Insets(20));
        sagPanel.setPrefWidth(500);

        Label baslikSag = new Label("Uçuş Logları ve Kuyruk");
        baslikSag.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        logAlani = new TextArea();
        logAlani.setEditable(false);
        logAlani.setPrefHeight(200);

        Label lblKuyruk = new Label("Kalkış Bekleyen Uçaklar (DB):");
        kuyrukListesiGorsel.setPrefHeight(150);

        // Buton: Uçak Kaldır
        Button btnKalkisYap = new Button(">>> SIRADAKİ UÇAĞI KALDIR >>>");
        btnKalkisYap.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKalkisYap.setMaxWidth(Double.MAX_VALUE);

        // Buton: Rapor Kaydet (File I/O)
        Button btnRapor = new Button("GÜNLÜK RAPORU KAYDET (.TXT)");
        btnRapor.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-weight: bold;");
        btnRapor.setMaxWidth(Double.MAX_VALUE);

        sagPanel.getChildren().addAll(baslikSag, logAlani, new Separator(), lblKuyruk, kuyrukListesiGorsel, btnKalkisYap, btnRapor);

        // --- 4. ANA DÜZEN ---
        HBox anaPanel = new HBox(10);
        anaPanel.getChildren().addAll(solPanel, sagPanel);
        anaPanel.setPadding(new Insets(10));

        // --- 5. AKSİYONLAR (EVENT HANDLERS) ---

        // A. Kalkış İzni İste (Ekleme + DB Kayıt)
        btnKontrol.setOnAction(e -> {
            try {
                if(txtRuzgar.getText().isEmpty() || txtKuyrukNo.getText().isEmpty()) {
                    logaYaz("HATA: Lütfen tüm alanları doldurunuz!");
                    return;
                }

                int ruzgar = Integer.parseInt(txtRuzgar.getText());
                int gorus = Integer.parseInt(txtGorus.getText());
                boolean yagis = chkYagis.isSelected();
                boolean buz = chkPistBuzlu.isSelected();

                // Exception Handling: Kritik Hava
                if (ruzgar > 120) {
                    throw new RiskliHavaException("KRİTİK: Kasırga alarmı (" + ruzgar + " km/s)! Tüm uçuşlar durduruldu.");
                }

                HavaDurumu hava = new HavaDurumu(ruzgar, gorus, yagis, buz);
                String kuyrukNo = txtKuyrukNo.getText();
                String aracTipi = cmbUcakTipi.getValue();

                // Polymorphism: Doğru nesneyi üret
                HavaAraci ucak;
                int varsayilanAgirlik = 10000;
                if (!txtAgirlik.getText().isEmpty()) {
                    varsayilanAgirlik = Integer.parseInt(txtAgirlik.getText());
                }

                if (aracTipi.equals("Helikopter")) {
                    ucak = new com.example.skyguard.model.Helikopter(kuyrukNo, varsayilanAgirlik);
                } else if (aracTipi.equals("Kargo Uçağı")) {
                    ucak = new com.example.skyguard.model.KargoUcagi(kuyrukNo, varsayilanAgirlik);
                } else {
                    ucak = new com.example.skyguard.model.YolcuUcagi(kuyrukNo, varsayilanAgirlik);
                }

                // Logic Kontrolü
                boolean izinVar = ucak.kalkisIzniKontrol(hava, 3000);

                if (izinVar) {
                    // 1. RAM'deki kuyruğa ekle
                    kalkisKuyrugu.kuyrugaEkle(ucak);
                    // 2. Görsel listeye ekle
                    kuyrukListesiGorsel.getItems().add(ucak.toString());
                    // 3. Veritabanına Ekle (Kalıcılık)
                    VeriTabaniYoneticisi.ucakEkle(ucak);

                    // Uçağın kendi özel log mesajını kullanıyoruz
                    logaYaz("ONAYLANDI: " + ucak.logOlustur());
                } else {
                    logaYaz("REDDEDİLDİ: " + aracTipi + " şartları sağlamıyor.");
                }

            } catch (NumberFormatException ex) {
                logaYaz("HATA: Sayısal alanlara harf girmeyiniz!");
            } catch (RiskliHavaException ex) {
                logaYaz("GÜVENLİK UYARISI: " + ex.getMessage());
            } catch (Exception ex) {
                logaYaz("BEKLENMEYEN HATA: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // B. Sırada Bekleyeni Kaldır (Silme + DB Silme)
        btnKalkisYap.setOnAction(e -> {
            HavaAraci kalkanUcak = kalkisKuyrugu.siradakiAraciKaldir();

            if (kalkanUcak != null) {
                // Görsel listeden sil
                if (!kuyrukListesiGorsel.getItems().isEmpty()) {
                    kuyrukListesiGorsel.getItems().remove(0);
                }

                // Veritabanından Sil
                VeriTabaniYoneticisi.ucakSil(kalkanUcak.getKuyrukNo());

                logaYaz("HAVALANDI: " + kalkanUcak.getKuyrukNo() + " pistten ayrıldı. Veritabanından düşüldü.");
            } else {
                logaYaz("BİLGİ: Sırada bekleyen uçak yok.");
            }
        });

        // C. Rapor Kaydet (File I/O)
        btnRapor.setOnAction(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("GunlukRapor.txt"))) {
                writer.write(logAlani.getText());
                logaYaz("BAŞARILI: Rapor 'GunlukRapor.txt' dosyasına yazıldı.");
            } catch (IOException ex) {
                logaYaz("HATA: Dosya oluşturulamadı! " + ex.getMessage());
            }
        });

        Scene scene = new Scene(anaPanel, 950, 600);
        stage.setTitle("SkyGuard v2.0 - Final");
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    // --- YARDIMCI METOTLAR ---

    // Program açıldığında veritabanındaki eski uçakları listeye geri yükler
    private void veritabaniVerileriniYukle() {
        List<HavaAraci> kayitliUcaklar = VeriTabaniYoneticisi.kuyruguYukle();
        if (kayitliUcaklar.isEmpty()) return;

        logAlani = new TextArea(); // Hata almamak için erken init
        logAlani.appendText("Sistem Başlatıldı. Veritabanından " + kayitliUcaklar.size() + " kayıt yüklendi.\n");

        for (HavaAraci ucak : kayitliUcaklar) {
            kalkisKuyrugu.kuyrugaEkle(ucak);
            kuyrukListesiGorsel.getItems().add(ucak.toString());
        }
    }

    private void logaYaz(String mesaj) {
        if (logAlani != null) {
            logAlani.appendText(zamanGetir() + " >> " + mesaj + "\n");
        }
    }

    private String zamanGetir() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        return LocalDateTime.now().format(dtf);
    }
}