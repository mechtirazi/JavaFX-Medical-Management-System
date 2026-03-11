package model;

public class Medicament {
    private String ref;
    private String libelle;
    private double prix;

    public Medicament(String ref, String libelle, double prix) {
        this.ref = ref;
        this.libelle = libelle;
        this.prix = prix;
    }

    // Getters
    public String getRef() {
        return ref;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getPrix() {
        return prix;
    }

    // Setters
    public void setRef(String ref) {
        this.ref = ref;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return libelle + " (" + ref + ")";
    }
}
