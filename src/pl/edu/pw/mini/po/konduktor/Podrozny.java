package pl.edu.pw.mini.po.konduktor;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Podrozny implements Comparable<Podrozny> {
      private final String imie, nazwisko;
      private final Bilet bilet;
      private int stopienWyglodzenia;
      private static List<String> imiona = Arrays.asList(
              "Cyprian", "Kamil", "Michal" , "Igor" , "Piotrek",
              "Jakub" , "Dawid" , "Pawel" , "Milosz" , "Stanislaw"
      );
      private static List<String> nazwiska = Arrays.asList(
              "Goclowki", "Kaminski", "Grzyio", "Czaplicki",
              "Filipkowski", "Beczek", "Marciniak", "Kliniewski",
              "Borda-Sieczkowski", "Zbrzezny"
      );
      private Random random = new Random();
      public Podrozny(Sprzedawca sys) {
            imie = imiona.get(random.nextInt(10));
            nazwisko = nazwiska.get(random.nextInt(10));
            stopienWyglodzenia = random.nextInt(10) + 1;
            Relacja relacja =
                    Relacja.values()[random.nextInt(2)];
            bilet = sys.sprzedajBilet(imie, nazwisko, relacja);
      }

      public Bilet getBilet() {
            return bilet;
      }
      @Override
      public String toString() {
            return imie + " " + nazwisko +
                    " (Głód: " + stopienWyglodzenia + ")";
      }

      @Override
      public int compareTo(Podrozny o) {
            if (this.stopienWyglodzenia > o.stopienWyglodzenia)
                  return -1;
            else if (this.stopienWyglodzenia < o.stopienWyglodzenia)
                  return 1;
            else
                  return Integer.compare(this.hashCode(), o.hashCode());

      }
}
