package com.example;

public class Lavatrice {

    double kg;
    int giri_minuti;
    String classe;

    public Lavatrice(double kg, int giri_minuti, String classe) {
        this.kg = kg;
        this.giri_minuti = giri_minuti;
        this.classe = classe;
    }

    public double getKg() {
        return kg;
    }

    public int getGiri_minuti() {
        return giri_minuti;
    }

    public String getClasse() {
        return classe;
    }

    public void setKg(double kg) {
        this.kg = kg;
    }

    public void setGiri_minuti(int giri_minuti) {
        this.giri_minuti = giri_minuti;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

}
