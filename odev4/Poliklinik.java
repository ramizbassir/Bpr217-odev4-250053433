import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Poliklinik {

    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        return kayitliHastalar.add(hasta);
    }

    public int kayitliHastaSayisi() {
        return kayitliHastalar.size();
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (!kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException(hasta.getAdSoyad() + " (" + hasta.getHastaNo() + ") kayıtlı değil, randevu verilemez.");
        }
        Randevu randevu = new Randevu(hasta, bolum, saat);
        randevular.add(randevu);
        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<>());
        }
        bekleyenler.get(bolum).ekle(randevu);
        return randevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum) || bekleyenler.get(bolum).bosMu()) {
            System.out.println(bolum + " bölümünde bekleyen hasta yok");
            return null;
        }
        Randevu randevu = bekleyenler.get(bolum).siradakiniAl();
        randevu.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(bolum + " bölümü sıradaki hasta: " + randevu.getHasta().getAdSoyad() + " (" + randevu.getSaat() + ")");
        return randevu;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> bekleyenSayilari = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            int sayi = 0;
            if (bekleyenler.containsKey(bolum)) {
                sayi = bekleyenler.get(bolum).boyut();
            }
            bekleyenSayilari.put(bolum, sayi);
        }
        return bekleyenSayilari;
    }

    public Bolum enKalabalikBolum() {
        Map<Bolum, Integer> bekleyenSayilari = bolumBazindaBekleyenSayisi();
        Bolum enKalabalik = null;
        int enBuyukSayi = 0;
        for (Bolum bolum : Bolum.values()) {
            int sayi = bekleyenSayilari.get(bolum);   // Integer otomatik olarak int'e açılır
            if (sayi > enBuyukSayi) {                // > olduğu için eşitlikte enum'da önce gelen kalır
                enBuyukSayi = sayi;
                enKalabalik = bolum;
            }
        }
        return enKalabalik;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum)) {
            return 0;
        }
        return bekleyenler.get(bolum).boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);
        for (Randevu randevu : kopya) {
            System.out.println("  " + randevu);
        }
    }

    public void durumOzetiYazdir() {
        Map<Bolum, Integer> bekleyenSayilari = bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            System.out.printf("  %-18s : %d bekleyen, tahmini bekleme %d dk%n",
                    bolum, bekleyenSayilari.get(bolum), tahminiBeklemeDakikasi(bolum));
        }
        Bolum enKalabalik = enKalabalikBolum();
        System.out.println("  En kalabalık bölüm: " + (enKalabalik == null ? "bekleyen yok" : enKalabalik));
    }
}
