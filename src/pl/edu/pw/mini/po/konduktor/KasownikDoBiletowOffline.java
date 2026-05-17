package pl.edu.pw.mini.po.konduktor;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class KasownikDoBiletowOffline implements Kasownik {
    private List<Bilet> sprzedaneBilety = new LinkedList<>();
    private Set<Bilet> sprawdzoneBilety = new HashSet<>();
    public boolean walidujBilet(Bilet bilet) {
        if (sprzedaneBilety.contains(bilet)) {
            sprzedaneBilety.remove(bilet);
            sprawdzoneBilety.add(bilet);
            return true;
        }
        return false;
    }
    public void wgrajInformacjeOSprzedawanychBiletach(Sys sys) {
        sprzedaneBilety.clear();
        sprzedaneBilety.addAll(sys.getSprzedaneBilety());
    }
}
