package model;

public class Hasta {

    private final int hastaNo;
    private final String adSoyad;
    private final int dogumYili;

    public Hasta(int hastaNo, String adSoyad, int dogumYili) {
        if (hastaNo < 100000 || hastaNo > 999999) {
            throw new IllegalArgumentException("Hasta numarası 6 haneli olmalıdır (100000-999999): " + hastaNo);
        }
        if (adSoyad == null || adSoyad.isBlank()) {
            throw new IllegalArgumentException("Hasta adı soyadı boş olamaz.");
        }
        if (dogumYili < 1900 || dogumYili > 2026) {
            throw new IllegalArgumentException("Doğum yılı 1900 ile 2026 arasında olmalıdır: " + dogumYili);
        }
        this.hastaNo = hastaNo;
        this.adSoyad = adSoyad;
        this.dogumYili = dogumYili;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    @Override
    public boolean equals(Object diger) {
        if (this == diger) {
            return true;
        }
        if (!(diger instanceof Hasta)) {
            return false;
        }
        Hasta digerHasta = (Hasta) diger;
        return hastaNo == digerHasta.hastaNo;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(hastaNo);
    }

    @Override
    public String toString() {
        return hastaNo + " - " + adSoyad + " (" + dogumYili + ")";
    }
}
