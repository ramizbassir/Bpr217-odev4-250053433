package model;

public enum RandevuDurumu {
    BEKLIYOR,
    MUAYENEDE,
    TAMAMLANDI,
    GELMEDI;

    /** Tamamlanan ya da gelinmeyen randevu kapanmıştır; durumu artık değiştirilemez. */
    public boolean kapandiMi() {
        return this == TAMAMLANDI || this == GELMEDI;
    }
}
