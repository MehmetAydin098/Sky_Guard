package com.example.skyguard.interfaces;

/**
 * Sistemdeki nesnelerin eylemlerinin ve durumlarının
 * metin tabanlı olarak kayıt altına alınabilmesini (Logging) sağlayan arayüz.
 * Bu arayüzü uygulayan sınıflar, log kayıtları için standart bir format üretmelidir.
 */
public interface Loglanabilir {

    /**
     * Nesneye ait işlem bilgisini veya durumunu içeren log metnini oluşturur.
     * Bu metin genellikle işlem raporlarında veya konsol çıktılarında kullanılır.
     *
     * @return Log kaydı olarak kullanılacak anlamlı bir metin (String).
     * (Örn: "TK-1923 sefer sayılı uçak iniş izni istedi.")
     */
    String logOlustur();
}