package com.example.skyguard;

import com.example.skyguard.gui.GirisEkrani;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * SkyGuard Uygulaması Ana Giriş Sınıfı.
 * JavaFX yaşam döngüsünü başlatır ve giriş ekranını yükler.
 */
public class Main extends Application {

    // Bu değişken, o an sisteme kimin girdiğini tutacak.
    public static com.example.skyguard.personel.KuleGorevlisi aktifKullanici;

    /**
     * JavaFX uygulamasının başlangıç noktası.
     * @param primaryStage Uygulamanın ana sahnesi (penceresi).
     */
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

    /**
     * Programın main metodu.
     * @param args Komut satırı argümanları.
     */
    public static void main(String[] args) {
        // JavaFX çalışma zamanını (runtime) tetikler
        launch(args);
    }
}