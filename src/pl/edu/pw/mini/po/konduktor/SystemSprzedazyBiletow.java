package pl.edu.pw.mini.po.konduktor;

import java.util.*;

public class SystemSprzedazyBiletow implements Sprzedawca, Sys,
Weryfikacja {
    private Set<Bilet> sprzedaneBilety = new LinkedHashSet<>();
    private Random random = new Random();
    private final List<Stolik> dostepneStoliki =
            Arrays.asList(Stolik.values());
    @Override
    public Bilet sprzedajBilet(String imie, String nazwisko, Relacja relacja) {
            Stolik stolik =
                    dostepneStoliki.get(random.nextInt(8));
            Bilet bilet = new Bilet(imie, nazwisko, relacja, stolik,
                    Boolean.FALSE);
            sprzedaneBilety.add(bilet);
            return bilet;
    }

    @Override
    public boolean zweryfikujBilet(Bilet bilet) {
        if (sprzedaneBilety.contains(bilet)) {
            bilet.oznaczJakoSkasowany();
            return true;
        }
        return false;
    }

    @Override
    public Set<Bilet> getSprzedaneBilety() {
        return new LinkedHashSet<>(sprzedaneBilety);
        // return Collections.unmodifiableSet(sprzedaneBilety)
    }
}
