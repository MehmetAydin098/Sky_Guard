package com.example.skyguard.model;
import com.example.skyguard.interfaces.Loglanabilir;

import java.time.LocalDateTime;
public  class YolcuUcagi extends HavaAraci {

    // Yapıcı metot
    public YolcuUcagi(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik); // Atadaki değişkenleri doldurur
    }

    // Override (Polimorfizm)
    @Override
    public String getTipAdi() {
        return "Yolcu Uçağı";
    }

    //Interface Metodu (Loglanabilir'den geliyor)
    @Override
    public String logOlustur() {
          //Örn Çıktı:  "2023-12-14T10:30 - Yolcu Uçağı (TK-1923) işlem gördü."
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") işlem gördü.";
    }



}
