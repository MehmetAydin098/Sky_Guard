package com.example.skyguard;

import com.example.skyguard.gui.GirisEkrani;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    // Bu değişken, o an sisteme kimin girdiğini tutacak.
    public static com.example.skyguard.personel.KuleGorevlisi aktifKullanici;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Giriş ekranı arayüzünü oluştur ve sahneye bağla
            GirisEkrani giris = new GirisEkrani();
            giris.goster(primaryStage);
        } catch (Exception e) {
            // Başlatma sırasında oluşabilecek hataları konsola yazdır
            System.err.println("Uygulama başlatılırken hata oluştu:");
            e.printStackTrace();
        }
    }
}