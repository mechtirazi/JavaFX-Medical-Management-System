package model;

public class Personnel {
    private String cin;
    private String nom;
    private String prenom;
    private String login;
    private String password;
    private String fonction;

    public Personnel(String cin, String nom, String prenom, String login, String password, String fonction) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.password = password;
        this.fonction = fonction;
    }

    // Getters
    public String getCin() { return cin; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getLogin() { return login; }
    public String getPassword() { return password; }
    public String getFonction() { return fonction; }

    // Setters (optionnels pour modification)
    public void setCin(String cin) { this.cin = cin; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setLogin(String login) { this.login = login; }
    public void setPassword(String password) { this.password = password; }
    public void setFonction(String fonction) { this.fonction = fonction; }

    @Override
    public String toString() {
        return cin + " - " + nom + " - " + prenom + " - " + login + " - " + fonction;
    }
}
