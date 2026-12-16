package yapi;

import java.util.ArrayList;
import java.util.List;

/** İlk giren ilk çıkar mantığıyla çalışan, her türden nesneyi tutabilen generic kuyruk. */
public class Kuyruk<T> {

    private List<T> elemanlar = new ArrayList<>();

    public void ekle(T eleman) {
        elemanlar.add(eleman);
    }

    public T siradakiniAl() {
        if (elemanlar.isEmpty()) {
            throw new IllegalStateException("Kuyruk boş: sıradaki eleman alınamaz.");
        }
        return elemanlar.remove(0);
    }

    public T ilkineBak() {
        if (elemanlar.isEmpty()) {
            return null;
        }
        return elemanlar.get(0);
    }

    public boolean bosMu() {
        return elemanlar.isEmpty();
    }

    public int boyut() {
        return elemanlar.size();
    }
}
