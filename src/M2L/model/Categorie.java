package M2L.model;

import java.io.Serializable;

public class Categorie implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idCategorie;
    private String nom;       // Ex: "Eveil"
    private String code;      // Ex: "M5"
    private int anneeMin;
    private int anneeMax;
    private double prixBase = 20;
    public Categorie() {}

    @Override
    public String toString() {
        return nom; // ou getNom()
    }


    public Categorie(int id, String nom, String code, int anneeMin, int anneeMax, double tarifBase) {
        this.idCategorie = id;
        this.nom = nom;
        this.code = code;
        this.anneeMin = anneeMin;
        this.anneeMax = anneeMax;

    }

    // Getters / Setters
    public int getIdCategorie() { return idCategorie; }
    public void setIdCategorie(int idCategorie) { this.idCategorie = idCategorie; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public int getAnneeMin() { return anneeMin; }
    public void setAnneeMin(int anneeMin) { this.anneeMin = anneeMin; }

    public int getAnneeMax() { return anneeMax; }
    public void setAnneeMax(int anneeMax) { this.anneeMax = anneeMax; }

    public double getTarifBase(){return prixBase ;}
    public void setPrixBase(double prixBase) {
        this.prixBase = prixBase;
    }
}
