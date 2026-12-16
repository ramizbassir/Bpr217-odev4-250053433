package model;

public class Randevu {

    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || bolum == null) {
            throw new IllegalArgumentException("Randevunun hastası ve bölümü olmalıdır.");
        }
        if (!saatGecerliMi(saat)) {
            throw new IllegalArgumentException("Saat \"SS:DD\" biçiminde olmalıdır (ör. 09:30): " + saat);
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

 
    private boolean saatGecerliMi(String saat) {
        if (saat == null || saat.length() != 5 || saat.charAt(2) != ':') {
            return false;
        }
        for (int i = 0; i < 5; i++) {
            if (i != 2 && !Character.isDigit(saat.charAt(i))) {
                return false;
            }
        }
        int saatKismi = Integer.parseInt(saat.substring(0, 2));
        int dakikaKismi = Integer.parseInt(saat.substring(3, 5));
        return saatKismi <= 23 && dakikaKismi <= 59;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (durum.kapandiMi()) {
            throw new IllegalStateException(hasta.getAdSoyad() + " randevusu " + durum + " olarak kapanmış; durumu "
                    + yeniDurum + " yapılamaz.");
        }
        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return String.format("%s | %-18s | %-20s | %s", saat, bolum, hasta.getAdSoyad(), durum);
    }
}
