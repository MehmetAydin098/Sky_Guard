package com.example.skyguard.gui;

import com.example.skyguard.database.VeriTabaniYoneticisi;
import com.example.skyguard.personel.KuleGorevlisi;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class GirisEkrani {

    public void goster(Stage stage) {

        // --- ANA DÜZEN (StackPane ile Katmanlı Yapı) ---
        StackPane kokPanel = new StackPane();

        // --- 1. KATMAN: ARKA PLAN RESMİ ---
        Region arkaPlanKatmani = new Region();
        try {
            FileInputStream input = new FileInputStream("kule_bg.jpg");
            Image image = new Image(input);

            BackgroundImage bgImage = new BackgroundImage(
                    image,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(1.0, 1.0, true, true, false, false)
            );
            arkaPlanKatmani.setBackground(new Background(bgImage));
        } catch (FileNotFoundException e) {
            System.out.println("Arka plan resmi bulunamadı.");
            arkaPlanKatmani.setStyle("-fx-background-color: linear-gradient(to bottom, #1c2e4a, #2c3e50);");
        }

        // --- 2. KATMAN: ARAYÜZ (AnchorPane ile Serbest Yerleşim) ---
        AnchorPane arayuzKatmani = new AnchorPane();

        // --- A) KAPATMA BUTONU (SOL ÜST) ---
        Button kapatButonu = new Button("X");
        kapatButonu.setStyle(
                "-fx-background-color: rgba(0,0,0,0.3); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 16px; " +
                        "-fx-cursor: hand; " +
                        "-fx-background-radius: 5;"
        );

        kapatButonu.setOnMouseEntered(e -> kapatButonu.setStyle("-fx-background-color: rgba(231, 76, 60, 0.9); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 5; -fx-cursor: hand;"));
        kapatButonu.setOnMouseExited(e -> kapatButonu.setStyle("-fx-background-color: rgba(0,0,0,0.3); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 5;"));

        kapatButonu.setOnAction(e -> {
            Platform.exit();
            System.exit(0);
        });

        // X butonunu sol üste sabitle (Soldan 20px, Üstten 20px)
        AnchorPane.setTopAnchor(kapatButonu, 20.0);
        AnchorPane.setLeftAnchor(kapatButonu, 20.0);


        // --- B) GİRİŞ PANELİ (SAĞA YASLI & GENİŞ) ---
        VBox girisPaneli = new VBox(25); // Elemanlar arası boşluk
        girisPaneli.setPadding(new Insets(60)); // İçeriden boşluk
        girisPaneli.setAlignment(Pos.CENTER_LEFT); // İçerikler sola yaslı ortada

        // [GÜNCELLEME]: Saydamlık 0.95 -> 0.75 yapıldı (Daha şeffaf)
        // [GÜNCELLEME]: Genişlik artırıldı (550px)
        girisPaneli.setPrefWidth(550);

        girisPaneli.setStyle(
                "-fx-background-color: rgba(20, 30, 50, 0.75); " + // Daha saydam lacivert
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 20, 0, -10, 0);" // Gölge
        );

        // BAŞLIK
        Label baslikLabel = new Label("Havalimanı\nYönetim Sistemi\nGiriş");
        baslikLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 40)); // Font biraz büyüdü
        baslikLabel.setTextFill(Color.WHITE);
        baslikLabel.setWrapText(true);

        // Form Elemanları
        String fieldStyle = "-fx-background-color: rgba(52, 73, 94, 0.9); -fx-text-fill: white; -fx-prompt-text-fill: #bdc3c7; -fx-font-size: 15px; -fx-padding: 15px; -fx-background-radius: 0;";

        Label lblKad = new Label("KULLANICI ADI");
        lblKad.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblKad.setTextFill(Color.web("#ecf0f1"));

        TextField kullaniciAdiField = new TextField();
        kullaniciAdiField.setPromptText("Admin / Personel ID");
        kullaniciAdiField.setStyle(fieldStyle);

        Label lblSifre = new Label("ŞİFRE");
        lblSifre.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblSifre.setTextFill(Color.web("#ecf0f1"));

        PasswordField sifreField = new PasswordField();
        sifreField.setPromptText("••••••");
        sifreField.setStyle(fieldStyle);

        Button girisButton = new Button("GİRİŞ YAP");
        girisButton.setStyle(
                "-fx-background-color: #3498db; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 16px; " +
                        "-fx-cursor: hand; " +
                        "-fx-background-radius: 0;"
        );
        girisButton.setPrefWidth(Double.MAX_VALUE);
        girisButton.setPrefHeight(55);

        girisButton.setOnMouseEntered(e -> girisButton.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-cursor: hand; -fx-background-radius: 0;"));
        girisButton.setOnMouseExited(e -> girisButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-cursor: hand; -fx-background-radius: 0;"));

        Hyperlink hesabimYokLink = new Hyperlink("Hesabım Yok / Şifremi Unuttum");
        hesabimYokLink.setStyle("-fx-text-fill: #aed6f1; -fx-font-size: 13px; -fx-underline: true;");

        Label mesajLabel = new Label();
        mesajLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        // --- AKSİYONLAR ---
        girisButton.setOnAction(e -> {
            String kAd = kullaniciAdiField.getText();
            String sifre = sifreField.getText();

            if (VeriTabaniYoneticisi.girisYap(kAd, sifre)) {
                mesajLabel.setTextFill(Color.LIGHTGREEN);
                mesajLabel.setText("Giriş Başarılı!");

                stage.setFullScreen(false);
                KuleGorevlisi aktifKullanici = new KuleGorevlisi(kAd, "Personel", 101, "08:00-16:00", 1);
                SkyGuardEkrani anaEkran = new SkyGuardEkrani();
                anaEkran.goster(stage);
            } else {
                mesajLabel.setTextFill(Color.SALMON);
                mesajLabel.setText("Hatalı Kullanıcı Adı veya Şifre!");
            }
        });

        hesabimYokLink.setOnAction(e -> {
            Alert bilgi = new Alert(Alert.AlertType.INFORMATION);
            bilgi.setTitle("Personel Bilgilendirme - DHMİ");
            bilgi.setHeaderText("Erişim Yetkisi Hakkında");
            bilgi.setContentText("Güvenlik protokolleri gereği dışarıdan hesap oluşturulamaz.\n\n" +
                    "Lütfen giriş bilgilerinizi;\n" +
                    "Devlet Hava Meydanları İşletmesi (DHMİ)\n" +
                    "Bilgi İşlem Daire Başkanlığı'ndan resmi yazı ile talep ediniz.");
            bilgi.showAndWait();
        });

        girisPaneli.getChildren().addAll(
                baslikLabel,
                new Separator(),
                new Label(""),
                lblKad, kullaniciAdiField,
                lblSifre, sifreField,
                new Label(""),
                girisButton,
                hesabimYokLink,
                mesajLabel
        );

        // [GÜNCELLEME]: AnchorPane ile paneli Sağa, Üste ve Alta yapıştırıyoruz (0px boşluk)
        AnchorPane.setRightAnchor(girisPaneli, 0.0);
        AnchorPane.setTopAnchor(girisPaneli, 0.0);
        AnchorPane.setBottomAnchor(girisPaneli, 0.0);

        // Paneli ve butonu katmana ekle
        arayuzKatmani.getChildren().addAll(girisPaneli, kapatButonu);

        // --- SAHNE OLUŞTURMA ---
        kokPanel.getChildren().addAll(arkaPlanKatmani, arayuzKatmani);

        Scene sahne = new Scene(kokPanel);
        stage.setTitle("SkyGuard v3.0 - Güvenli Giriş");
        stage.setScene(sahne);

        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.setResizable(false);
        stage.show();
    }
}