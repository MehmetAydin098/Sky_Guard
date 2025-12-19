package com.example.skyguard;

import com.example.skyguard.gui.GirisEkrani;
import javafx.application.Application;
import javafx.stage.Stage;

// Main metodu içeren, projeyi başlatan ana sınıf
// JavaFX kullanıldığı için 'Application' sınıfından miras alır (extends)
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Giriş Ekranı nesnesini oluştur ve sahneyi başlat
            GirisEkrani giris = new GirisEkrani();
            giris.goster(primaryStage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // JavaFX uygulamasını başlatır
        launch(args);
    }
}