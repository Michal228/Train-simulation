package pl.edu.pw.mini.po.konduktor;

import java.util.*;

public class Konduktor {
    private Map<Podrozny, Bilet> zlapaniOszusci
            = new HashMap<>();
    private final Kasownik urzadzenie;
    public Konduktor(Kasownik urzadzenie) {
        this.urzadzenie = urzadzenie;
    }
    public void go(Wagon wagon) {
        Set<String> nazwyStolikow = wagon.getNazwyStolikow();
        for (String nazwaStoliku : nazwyStolikow) {
            TreeSet<Podrozny> pasazerowie =
                    wagon.getPasazerowiePrzyStoliku(nazwaStoliku);
            for (Iterator<Podrozny> it = pasazerowie.iterator();
                 it.hasNext(); ) {
                 Podrozny pasazer = it.next();
                 Bilet bilet = pasazer.getBilet();
                 try {
                     boolean czyWazny = urzadzenie.walidujBilet(bilet);
                     if (!czyWazny) {
                         System.out.println("Zlapano oszusta! Bilet niewazny");
                         zlapaniOszusci.put(pasazer, bilet);
                         it.remove();
                     }
                 } catch (Exception e) {
                     System.out.println("Blad kasownika przy " + pasazer +
                             ": " + e.getMessage());
                 }
            }
        }
        System.out.println("Kontrola zakonczona. " +
                        "Lacznie wyrzucono: " + zlapaniOszusci.size());
    }
}
