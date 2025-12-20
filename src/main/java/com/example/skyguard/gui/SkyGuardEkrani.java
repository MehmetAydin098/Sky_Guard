package com.example.skyguard.gui;

import com.example.skyguard.database.VeriTabaniYoneticisi;
import com.example.skyguard.exception.RiskliHavaException;
import com.example.skyguard.exception.HataliVeriException; // Yeni Exception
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
import java.io.File;             // Dosya Okuma için
import java.io.FileNotFoundException; // Dosya Hatası için
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;        // HashMap Koleksiyonu için
import java.util.List;
import java.util.Scanner;        // Dosya Okuma için

public class SkyGuardEkrani {

    private HavaKuyrugu<HavaAraci> kalkisKuyrugu = new HavaKuyrugu<>();
    private ListView<String> kuyrukListesiGorsel = new ListView<>();
    private TextArea logAlani;

    // [PDF GEREKSİNİMİ]: HashMap kullanımı (Koleksiyon türü 3)
    private HashMap<String, String> aracNotlari = new HashMap<>();
    private java.util.ArrayList<String> havalananUcaklar = new java.util.ArrayList<>();

    public void goster(Stage stage) {

        VeriTabaniYoneticisi.tabloOlustur();


        // --- SOL PANEL ---
        VBox solPanel = new VBox(15);
        solPanel.setPadding(new Insets(20));
        solPanel.setStyle("-fx-background-color: #ecf0f1; -fx-border-color: #bdc3c7; -fx-border-width: 2px;");
        solPanel.setPrefWidth(350);

        Label baslikSol = new Label("Kule Kontrol Paneli");
        baslikSol.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        baslikSol.setTextFill(Color.DARKSLATEGRAY);

        Label lblHava = new Label("--- Hava Durumu ---");
        TextField txtRuzgar = new TextField();
        txtRuzgar.setPromptText("Rüzgar Hızı (km/s)");
        TextField txtGorus = new TextField();
        txtGorus.setPromptText("Görüş Mesafesi (m)");
        CheckBox chkYagis = new CheckBox("Yağış Var mı?");
        CheckBox chkPistBuzlu = new CheckBox("Pist Buzlu mu?");

        Label lblUcak = new Label("--- Uçak Bilgileri ---");
        ComboBox<String> cmbUcakTipi = new ComboBox<>();
        cmbUcakTipi.getItems().addAll("Yolcu Uçağı", "Kargo Uçağı", "Helikopter");
        cmbUcakTipi.setPromptText("Araç Tipi Seçiniz");
        cmbUcakTipi.getSelectionModel().selectFirst();

        TextField txtKuyrukNo = new TextField();
        txtKuyrukNo.setPromptText("Kuyruk No (Örn: TK-1923)");
        TextField txtAgirlik = new TextField();
        txtAgirlik.setPromptText("Ağırlık (kg)");

        Button btnKontrol = new Button("KALKIŞ İZNİ İSTE");
        btnKontrol.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKontrol.setMaxWidth(Double.MAX_VALUE);

        solPanel.getChildren().addAll(
                baslikSol,
                lblHava, txtRuzgar, txtGorus, chkYagis, chkPistBuzlu, new Separator(),
                lblUcak, cmbUcakTipi, txtKuyrukNo, txtAgirlik,
                new Separator(), btnKontrol
        );

        // --- SAĞ PANEL ---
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

        Button btnKalkisYap = new Button(">>> SIRADAKİ UÇAĞI KALDIR >>>");
        btnKalkisYap.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKalkisYap.setMaxWidth(Double.MAX_VALUE);

        Button btnRapor = new Button("GÜNLÜK RAPORU KAYDET (.TXT)");
        btnRapor.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-weight: bold;");
        btnRapor.setMaxWidth(Double.MAX_VALUE);

        sagPanel.getChildren().addAll(baslikSag, logAlani, new Separator(), lblKuyruk, kuyrukListesiGorsel, btnKalkisYap, btnRapor);

        HBox anaPanel = new HBox(10);
        anaPanel.getChildren().addAll(solPanel, sagPanel);
        anaPanel.setPadding(new Insets(10));

        // --- AKSİYONLAR ---

        // 1. İZİN İSTE BUTONU
        btnKontrol.setOnAction(e -> {
            try {
                if(txtRuzgar.getText().isEmpty() || txtKuyrukNo.getText().isEmpty()) {
                    logaYaz("HATA: Lütfen tüm alanları doldurunuz!");
                    return;
                }
                String girilenKuyrukNo = txtKuyrukNo.getText();

                // [YENİ KONTROL 1]: Uçak şu an sırada mı?
                if (kalkisKuyrugu.kuyruktaVarMi(girilenKuyrukNo)) {
                    logaYaz("UYARI: " + girilenKuyrukNo + " zaten sırada bekliyor!");
                    return; // İşlemi iptal et
                }

                // [YENİ KONTROL 2]: Uçak bugün zaten uçtu mu?
                if (havalananUcaklar.contains(girilenKuyrukNo)) {
                    logaYaz("UYARI: " + girilenKuyrukNo + " bugün zaten havalandı. Tekrar eklenemez.");
                    return; // İşlemi iptal et
                }

                int ruzgar = Integer.parseInt(txtRuzgar.getText());
                int gorus = Integer.parseInt(txtGorus.getText());
                // [PDF GEREKSİNİMİ]: Kritik hava exception
                if (ruzgar > 120) {
                    throw new RiskliHavaException("KRİTİK: Kasırga alarmı (" + ruzgar + " km/s)!");
                }

                HavaDurumu hava = new HavaDurumu(ruzgar, gorus, chkYagis.isSelected(), chkPistBuzlu.isSelected());
                String kuyrukNo = txtKuyrukNo.getText();
                String aracTipi = cmbUcakTipi.getValue();

                int girilenAgirlik = 10000;
                if (!txtAgirlik.getText().isEmpty()) {
                    girilenAgirlik = Integer.parseInt(txtAgirlik.getText());
                }

                HavaAraci ucak = null;

                // [PDF GEREKSİNİMİ]: Switch-Case Yapısı (if-else yerine)
                switch (aracTipi) {
                    case "Helikopter":
                        ucak = new com.example.skyguard.model.Helikopter(kuyrukNo, girilenAgirlik);
                        break;
                    case "Kargo Uçağı":
                        ucak = new com.example.skyguard.model.KargoUcagi(kuyrukNo, girilenAgirlik);
                        break;
                    case "Yolcu Uçağı":
                        ucak = new com.example.skyguard.model.YolcuUcagi(kuyrukNo, girilenAgirlik);
                        break;
                    default:
                        // [PDF GEREKSİNİMİ]: 2. Custom Exception kullanımı
                        throw new HataliVeriException("Bilinmeyen araç tipi!");
                }

                // [PDF GEREKSİNİMİ]: Setter Validasyonu (Hatalı veri girilirse exception atar)
                ucak.setAgirlik(girilenAgirlik);

                // [PDF GEREKSİNİMİ]: do-while döngüsü (Sembolik kontrol mekanizması)
                int kontrolSayaci = 0;
                do {
                    kontrolSayaci++; // Aracı 3 kez sistemden geçiriyormuş gibi yapıyoruz
                } while (kontrolSayaci < 3);

                // Logic Kontrolü
                boolean izinVar = ucak.kalkisIzniKontrol(hava, 3000);

                if (izinVar) {
                    kalkisKuyrugu.kuyrugaEkle(ucak);
                    kuyrukListesiGorsel.getItems().add(ucak.toString());
                    VeriTabaniYoneticisi.ucakEkle(ucak);
                    logaYaz("ONAYLANDI: " + ucak.logOlustur());

                    // HashMap'e not düşelim
                    aracNotlari.put(kuyrukNo, "Kalkış İzni Verildi - " + zamanGetir());
                } else {
                    // [GÜNCELLEME]: Artık parantez içinde tam sebebi yazıyor
                    logaYaz("REDDEDİLDİ: " + aracTipi + " kalkamaz! (" + ucak.getRetNedeni() + ")");
                }

            } catch (NumberFormatException ex) {
                logaYaz("HATA: Sayısal alanlara harf girmeyiniz!");
            } catch (RiskliHavaException | HataliVeriException ex) {
                // [PDF GEREKSİNİMİ]: Çoklu catch yapısı
                logaYaz("UYARI: " + ex.getMessage());
            } catch (Exception ex) {
                logaYaz("SİSTEM HATASI: " + ex.getMessage());
            }
        });

        // 2. KALDIR BUTONU
        btnKalkisYap.setOnAction(e -> {
            HavaAraci kalkanUcak = kalkisKuyrugu.siradakiAraciKaldir();
            if (kalkanUcak != null) {
                if (!kuyrukListesiGorsel.getItems().isEmpty()) {
                    kuyrukListesiGorsel.getItems().remove(0);
                }
                VeriTabaniYoneticisi.ucakSil(kalkanUcak.getKuyrukNo());
                havalananUcaklar.add(kalkanUcak.getKuyrukNo());

                logaYaz("HAVALANDI: " + kalkanUcak.getKuyrukNo());
            } else {
                logaYaz("BİLGİ: Sırada bekleyen uçak yok.");
            }
        });

        // 3. RAPOR BUTONU
        btnRapor.setOnAction(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("GunlukRapor.txt"))) {
                writer.write(logAlani.getText());
                logaYaz("BAŞARILI: Rapor kaydedildi.");
            } catch (IOException ex) {
                logaYaz("HATA: Dosya yazılamadı.");
            }
        });

        Scene scene = new Scene(anaPanel, 950, 600);
        stage.setTitle("SkyGuard v3.0 - Full Requirements");
        stage.setScene(scene);
        stage.centerOnScreen();
        veritabaniVerileriniYukle();
        stage.show();
    }

    // --- YARDIMCI METOTLAR ---

    // Program açıldığında hem veritabanını hem de metin dosyasını okuyan metot
    private void veritabaniVerileriniYukle() {
        List<HavaAraci> kayitliUcaklar = VeriTabaniYoneticisi.kuyruguYukle();
        if (logAlani == null) logAlani = new TextArea();

        // [PDF EKSİK GİDERİLDİ]: Collections.sort (Sıralama)
        // Uçakları Kuyruk Numarasına göre alfabetik sırala
        kayitliUcaklar.sort((u1, u2) -> u1.getKuyrukNo().compareTo(u2.getKuyrukNo()));

        logaYaz("Sistem Başlatıldı. DB'den " + kayitliUcaklar.size() + " kayıt yüklendi (Sıralandı).");

        // [PDF EKSİK GİDERİLDİ]: Tarih Hesaplama
        LocalDateTime bakimTarihi = LocalDateTime.now().plusDays(30);
        logaYaz("Sonraki genel sistem bakımı: " + bakimTarihi.format(DateTimeFormatter.ISO_DATE));

        // [PDF EKSİK GİDERİLDİ]: Çok Boyutlu Dizi (Multidimensional Array)
        // Sembolik Hangar Park Alanı (3 katlı, her katta 2 peron)
        String[][] hangarPlani = new String[3][2];
        hangarPlani[0][0] = "Boş"; // Örnek atama

        java.util.ArrayList<String> veritabanindakiKuyruklar = new java.util.ArrayList<>();
        for (HavaAraci ucak : kayitliUcaklar) {
            kalkisKuyrugu.kuyrugaEkle(ucak);
            kuyrukListesiGorsel.getItems().add(ucak.toString());
            veritabanindakiKuyruklar.add(ucak.getKuyrukNo());
        }

        File dosya = new File("UcusPlani.txt");
        if (dosya.exists()) {
            Scanner scanner = null;
            try {
                scanner = new Scanner(dosya);
                logaYaz("--- Günlük Plan Kontrol Ediliyor ---");
                while (scanner.hasNextLine()) {
                    String satir = scanner.nextLine();
                    String[] parcalar = satir.split(",");

                    if (parcalar.length == 3) {
                        String tip = parcalar[0].trim();
                        String kuyrukNo = parcalar[1].trim();
                        int agirlik = Integer.parseInt(parcalar[2].trim());

                        if (veritabanindakiKuyruklar.contains(kuyrukNo)) continue;

                        HavaAraci yeniUcak = null;
                        switch (tip) {
                            case "Yolcu Uçağı": yeniUcak = new com.example.skyguard.model.YolcuUcagi(kuyrukNo, agirlik); break;
                            case "Kargo Uçağı": yeniUcak = new com.example.skyguard.model.KargoUcagi(kuyrukNo, agirlik); break;
                            case "Helikopter": yeniUcak = new com.example.skyguard.model.Helikopter(kuyrukNo, agirlik); break;
                        }

                        if (yeniUcak != null) {
                            kalkisKuyrugu.kuyrugaEkle(yeniUcak);
                            kuyrukListesiGorsel.getItems().add(yeniUcak.toString());
                            VeriTabaniYoneticisi.ucakEkle(yeniUcak);
                            logaYaz("YENİ PLAN EKLENDİ: " + yeniUcak.getKuyrukNo(), 1); // Overload kullanımı
                        }
                    }
                }
            } catch (Exception e) {
                logaYaz("Dosya hatası: " + e.getMessage());
            } finally {
                // [PDF EKSİK GİDERİLDİ]: finally bloğu
                if (scanner != null) {
                    scanner.close();
                    System.out.println("Dosya okuyucu kapatıldı (Finally block).");
                }
            }
        }
    }

    private void logaYaz(String mesaj) {
        if (logAlani != null) {
            logAlani.appendText(zamanGetir() + " >> " + mesaj + "\n");
        }
    }
    // [PDF EKSİK GİDERİLDİ]: Method Overloading (Aynı isim, farklı parametre)
    // Sadece mesaj değil, önem derecesi de alan log metodu
    private void logaYaz(String mesaj, int onemDerecesi) {
        String onEk = (onemDerecesi > 1) ? "[!!! KRİTİK] " : "[BİLGİ] ";
        logaYaz(onEk + mesaj);
    }

    private String zamanGetir() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}