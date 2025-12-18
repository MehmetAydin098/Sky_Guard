package com.example.skyguard.model;

import java.time.LocalDateTime;

public class Helikopter extends HavaAraci {

    public Helikopter(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik);
    }

    @Override
    public String getTipAdi() {
        return "Helikopter";
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") dikey iniş/kalkış yaptı.";
    }

    // YENİ EKLENEN KISIM: Kontrol Mantığı
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        // Helikopter pist durumundan (Buz vb.) etkilenmez çünkü dikey kalkar.
        // Ancak rüzgar çok tehlikelidir.
        if (havaDurumu.getRuzgarHizi() > 60) {
            System.out.println("RET: Helikopter için rüzgar çok şiddetli!");
            return false;
        }
        return true;
    }

    @Override
    public void kuleyeBilgiVer(String mesaj) { System.out.println("Helikopter Pilotu: " + mesaj); }
    @Override
    public String durumRaporuVer() { return "Pervaneler dönüyor."; }
}