package pl.edu.pw.mini.po.konduktor;

import java.util.Random;

public class KasownikDoBiletowOnline<T> implements Kasownik {
    private Weryfikacja sys;
    private Random random = new Random();
    private final T alarm;
    public KasownikDoBiletowOnline(Weryfikacja system, T alarm) {
        this.sys = system;
        this.alarm = alarm;
    }

    @Override
    public boolean walidujBilet(Bilet bilet) throws Exception {
         if (random.nextInt(100) < 5) {
             throw new GsmConnectionException("Blad polaczenia GSM: " +
                     "Brak zasiegu!");
         }
         boolean czyWazny = sys.zweryfikujBilet(bilet);
         if (!czyWazny) {
             System.out.println(alarm.toString());
         }
         return czyWazny;
    }
}
