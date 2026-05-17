package pl.edu.pw.mini.po.konduktor;

import com.sun.source.util.Trees;

import java.util.*;

public class Wagon {
    private Map<String, TreeSet<Podrozny>>
            stoliki = new HashMap<>();
    public Wagon(List<Podrozny> pasazerowie) {
            for (Stolik s : Stolik.values()) {
                stoliki.put(s.name(), new TreeSet<>());
            }
            for (Podrozny p : pasazerowie) {
                Stolik nazwa_stolika = p.getBilet().getNazwaStolika();
                if (stoliki.containsKey(nazwa_stolika.name())) {
                    stoliki.get(nazwa_stolika.name()).add(p);
                }
            }
    }
    public Set<String> getNazwyStolikow() {
        return stoliki.keySet();
    }
    public TreeSet<Podrozny> getPasazerowiePrzyStoliku(String nazwaStoliku) {
            return stoliki.get(nazwaStoliku);
    }
}
