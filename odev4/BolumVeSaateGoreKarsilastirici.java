package siralama;

import model.Randevu;

import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {

    @Override
    public int compare(Randevu birinci, Randevu ikinci) {
        int bolumKarsilastirmasi = birinci.getBolum().compareTo(ikinci.getBolum());
        if (bolumKarsilastirmasi != 0) {
            return bolumKarsilastirmasi;
        }
        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}
