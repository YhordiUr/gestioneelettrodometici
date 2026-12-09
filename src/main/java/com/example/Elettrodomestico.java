package com.example;

public class Elettrodomestico {

    String marca;
    String modello;
    double prezzo;
    int mesi_garanzia;

    public Elettrodomestico(String marca, String modello, double prezzo, int mesi_garanzia) {
        this.marca = marca;
        this.modello = modello;
        this.prezzo = prezzo;
        this.mesi_garanzia = mesi_garanzia;
    }

    public Elettrodomestico(Elettrodomestico o) {
        this.marca = o.marca;
        this.modello = o.modello;
        this.prezzo = o.prezzo;
        this.mesi_garanzia = o.mesi_garanzia;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public int getMesi_garanzia() {
        return mesi_garanzia;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public void setMesi_garanzia(int mesi_garanzia) {
        this.mesi_garanzia = mesi_garanzia;
    }


    @Override
    public String toString() {
        return marca + " " + modello + " " + prezzo+ " " + mesi_garanzia;
    }

}
