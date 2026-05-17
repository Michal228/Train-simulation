package pl.edu.pw.mini.po.konduktor;

import java.util.Objects;

public class Bilet {
    private String imieNabywcy, nazwiskoNabywcy;
    private Relacja relacja;
    private Stolik nazwaStolika;
    private Boolean skasowany;
    private int kod_zabez;
    public Bilet(String imieNabywcy, String nazwiskoNabywcy ,
                 Relacja relacja, Stolik nazwaStolika,
                 Boolean skasowany) {
        this.imieNabywcy = imieNabywcy;
        this.nazwiskoNabywcy = nazwiskoNabywcy;
        this.relacja = relacja;
        this.nazwaStolika = nazwaStolika;
        this.skasowany = skasowany;
        this.kod_zabez = (imieNabywcy + nazwiskoNabywcy).hashCode();
    }
    void oznaczJakoSkasowany() {
        this.skasowany = Boolean.TRUE;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bilet bilet = (Bilet) o;
        return relacja == bilet.relacja &&
                Objects.equals(nazwaStolika, bilet.nazwaStolika);
    }

    @Override
    public int hashCode() {
        return Objects.hash(relacja, nazwaStolika);
    }

    public Stolik getNazwaStolika() {
        return nazwaStolika;
    }
}
