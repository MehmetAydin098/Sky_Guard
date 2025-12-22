package com.example.skyguard.model;

import com.example.skyguard.interfaces.Loglanabilir;
import com.example.skyguard.interfaces.KontrolEdilebilir;
import com.example.skyguard.exception.HataliVeriException;

public abstract class HavaAraci implements Loglanabilir, KontrolEdilebilir {

    private String kuyrukNo;
    private int agirlik;

    // [PDF GEREKSİNİMİ]: Primitive veri tipi çeşitliliği (byte kullanımı)
    // Hocanın istediği "farklı veri tipleri kullanın" şartı için eklendi.
    protected byte personelSayisi = 2; // Varsayılan pilot sayısı

    // Alt sınıflar (Helikopter vb.) ret nedenini buraya yazabilsin diye 'protected' yaptık
    protected String retNedeni = "";

    // Kurucu Metot (Constructor)
    public HavaAraci(String kuyrukNo, int agirlik) {
        this.kuyrukNo = kuyrukNo;
        this.agirlik = agirlik;
    }

    // Ağırlığı güncellerken kontrol yapıyoruz (Negatif olamaz!)
    public void setAgirlik(int agirlik) throws HataliVeriException {
        if (agirlik < 0) {
            throw new HataliVeriException("HATA: Ağırlık negatif olamaz!");
        }
        this.agirlik = agirlik;
    }

    // --- GETTER & SETTER METOTLARI ---

    public String getKuyrukNo() { return kuyrukNo; }
    public int getAgirlik() { return agirlik; }

    // [EKLENDİ]: Helikopter sınıfındaki 'Cannot resolve method' hatasını çözen kısım burası!
    public void setRetNedeni(String retNedeni) {
        this.retNedeni = retNedeni;
    }

    // Neden reddedildiğini öğrenmek için okuma metodu
    public String getRetNedeni() { return retNedeni; }

    // [EKLENDİ]: Byte veri tipi (personelSayisi) için metodlar
    public byte getPersonelSayisi() { return personelSayisi; }
    public void setPersonelSayisi(byte sayi) { this.personelSayisi = sayi; }

    // Bu metodu her araç kendi içinde DOLDURMAK ZORUNDA (Abstract)
    public abstract String getTipAdi();

    @Override
    public String toString() {
        return getTipAdi() + " [" + kuyrukNo + "]";
    }
}