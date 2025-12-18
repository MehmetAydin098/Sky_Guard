package com.example.skyguard.model;

import com.example.skyguard.interfaces.Loglanabilir;

public abstract class HavaAraci implements Loglanabilir {

    private String kuyrukNo;
    private int agirlik;

// Encapsulacition
   public HavaAraci(String kuyrukNo, int agirlik) {
       this.kuyrukNo = kuyrukNo;
       this.agirlik = agirlik;
   }
  //Getter Metotları
    public String getKuyrukNo() {
        return kuyrukNo;
    }

    public int getAgirlik() {
       return agirlik;
    }

    //Abstract Metot
    // Bunu her alt sınıf (Yolcu , Kargo, Helikopter) kendine göre doldurmak zorunda
    public abstract String getTipAdi();



}
