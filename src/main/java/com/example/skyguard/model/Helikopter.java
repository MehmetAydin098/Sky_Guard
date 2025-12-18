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
}