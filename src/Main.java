import pl.edu.pw.mini.po.konduktor.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SystemSprzedazyBiletow centrala = new SystemSprzedazyBiletow();
        SystemSprzedazyBiletow pustaBazaDanych = new SystemSprzedazyBiletow();
        List<Podrozny> tlumNaPeronie = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
              tlumNaPeronie.add(new Podrozny(centrala));
        }
        /*
        System.out.println(tlumNaPeronie.size());
        for (int i = 0; i < tlumNaPeronie.size(); i++) {
            System.out.println(tlumNaPeronie.get(i).toString());
        }
        */
        Wagon wagon = new Wagon(tlumNaPeronie);
        KasownikDoBiletowOnline<String> kasownikOnline =
                new KasownikDoBiletowOnline<>(pustaBazaDanych, "Zajac zlapany!");
        Konduktor konduktor = new Konduktor(kasownikOnline);
        konduktor.go(wagon);

    }
}

