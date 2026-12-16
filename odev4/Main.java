import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.BolumVeSaateGoreKarsilastirici;
import siralama.SaateGoreKarsilastirici;
import yapi.Yardimci;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // 1. Başlık
        System.out.println("BPR217 Ödev 4 | Ramiz Başir | 250053433");
        System.out.println();

        // 2. Bölümler
        System.out.println("--- Bölümler ---");
        for (Bolum bolum : Bolum.values()) {
            System.out.println("  " + bolum.name() + " → " + bolum + ", muayene " + bolum.getMuayeneDakikasi() + " dk");
        }
        System.out.println();

        // 3. Hasta kaydı
        Poliklinik poliklinik = new Poliklinik();
        Hasta ayse = new Hasta(104512, "Ayşe Yılmaz", 1985);
        Hasta mehmet = new Hasta(209877, "Mehmet Demir", 1972);
        Hasta zeynep = new Hasta(315640, "Zeynep Kaya", 1999);
        Hasta mustafa = new Hasta(428301, "Mustafa Çelik", 1958);
        Hasta elif = new Hasta(530219, "Elif Şahin", 2004);
        Hasta hasan = new Hasta(612744, "Hasan Öztürk", 1966);
        List<Hasta> hastalar = new ArrayList<>();
        hastalar.add(ayse);
        hastalar.add(mehmet);
        hastalar.add(zeynep);
        hastalar.add(mustafa);
        hastalar.add(elif);
        hastalar.add(hasan);

        System.out.println("--- Hasta kaydı ---");
        for (Hasta hasta : hastalar) {
            System.out.println("  " + hasta + " kaydedildi: " + poliklinik.hastaKaydet(hasta));
        }
        Hasta ayniNumaraliHasta = new Hasta(104512, "Ayşe Yılmaz", 1985);
        boolean ikinciKayitSonucu = poliklinik.hastaKaydet(ayniNumaraliHasta);
        System.out.println("  Aynı numaralı yeni Hasta nesnesi kaydedildi mi: " + ikinciKayitSonucu);
        System.out.println("  Kayıtlı hasta sayısı (küme boyutu): " + poliklinik.kayitliHastaSayisi());
        System.out.println();

        // 4. Randevular (3 bölüm, 10 randevu)
        System.out.println("--- Randevular ---");
        List<Randevu> olusturulanRandevular = new ArrayList<>();
        olusturulanRandevular.add(poliklinik.randevuOlustur(ayse, Bolum.DAHILIYE, "08:15"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(mehmet, Bolum.ORTOPEDI, "08:50"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(zeynep, Bolum.GOZ, "09:00"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(mustafa, Bolum.DAHILIYE, "08:45"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(elif, Bolum.GOZ, "11:20"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(hasan, Bolum.ORTOPEDI, "09:10"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(zeynep, Bolum.DAHILIYE, "10:40"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(ayse, Bolum.ORTOPEDI, "13:30"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(mehmet, Bolum.DAHILIYE, "14:00"));
        olusturulanRandevular.add(poliklinik.randevuOlustur(hasan, Bolum.GOZ, "13:10"));
        System.out.println("  " + olusturulanRandevular.size() + " randevu oluşturuldu.");

        Hasta kayitsizHasta = new Hasta(777001, "Kemal Arslan", 1990);
        try {
            poliklinik.randevuOlustur(kayitsizHasta, Bolum.KBB, "15:00");
        } catch (IllegalArgumentException hata) {
            System.out.println("  Hata yakalandı: " + hata.getMessage());
        }
        System.out.println();

        // 5. Bekleyen sayıları
        System.out.println("--- Bekleme durumu ---");
        poliklinik.durumOzetiYazdir();
        System.out.println();

        // 6. Hasta çağırma ve durum güncelleme
        System.out.println("--- Hasta çağırma ---");
        Randevu dahiliyeRandevusu = poliklinik.siradakiniCagir(Bolum.DAHILIYE);
        Randevu ortopediRandevusu = poliklinik.siradakiniCagir(Bolum.ORTOPEDI);
        poliklinik.siradakiniCagir(Bolum.KBB);
        dahiliyeRandevusu.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        ortopediRandevusu.durumGuncelle(RandevuDurumu.GELMEDI);
        System.out.println("  " + dahiliyeRandevusu);
        System.out.println("  " + ortopediRandevusu);
        try {
            dahiliyeRandevusu.durumGuncelle(RandevuDurumu.MUAYENEDE);
        } catch (IllegalStateException hata) {
            System.out.println("  Hata yakalandı: " + hata.getMessage());
        }
        System.out.println();
        System.out.println("--- Bekleme durumu (çağrılardan sonra) ---");
        poliklinik.durumOzetiYazdir();
        System.out.println();

        // 7. İki karşılaştırıcıyla sıralama
        System.out.println("--- Randevular saate göre ---");
        poliklinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());
        System.out.println("--- Randevular bölüme ve saate göre ---");
        poliklinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());
        System.out.println();

        // 8. Generic yardımcı metot
        Yardimci.listeyiYazdir("--- Hasta listesi ---", hastalar);
        Yardimci.listeyiYazdir("--- Randevu listesi (oluşturulma sırası) ---", olusturulanRandevular);
    }
}
