package M2L.model;

import java.io.Serializable;
import java.lang.classfile.instruction.IncrementInstruction;
import java.time.LocalDate;

public class Adherent implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idAdherent;
    private String nom;
    private String nomNaissance;       // optionnel
    private String prenom;
    private String genre;              // "M" ou "F"
    private LocalDate dateNaissance;
    private String paysNaissance;
    private String villeNaissance;
    private String nationalite;
    private String adresse;
    private String codePostal;
    private String ville;
    private String tel1;
    private String tel2;               // optionnel
    private String email;
    private String responsableLegal;   // si mineur
    private Categorie categorie;
    private Club club;
    private String arme;               // Fleuret, Épée, Sabre
    private String pratique;           // Loisir, Compétition
    private String lateralite;         // Droitier, Gaucher
    private double tarifAdhesion;

    private static int incrementation=1000;

    public Adherent(String nom, String prenom, Categorie categorie, Club club) {
        this.idAdherent = incrementation++;
        this.nom = nom;
        this.prenom = prenom;
        this.categorie = categorie;
        this.club = club;
        this.tarifAdhesion = categorie.getTarifBase();
    }

    // Getters / Setters
    public int getIdAdherent() { return idAdherent; }
    public void setIdAdherent(int idAdherent) { this.idAdherent = idAdherent; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getNomNaissance() { return nomNaissance; }
    public void setNomNaissance(String nomNaissance) { this.nomNaissance = nomNaissance; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getPaysNaissance() { return paysNaissance; }
    public void setPaysNaissance(String paysNaissance) { this.paysNaissance = paysNaissance; }

    public String getVilleNaissance() { return villeNaissance; }
    public void setVilleNaissance(String villeNaissance) { this.villeNaissance = villeNaissance; }

    public String getNationalite() { return nationalite; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getCodePostal() { return codePostal; }
    public void setCodePostal(String codePostal) { this.codePostal = codePostal; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getTel1() { return tel1; }
    public void setTel1(String tel1) { this.tel1 = tel1; }

    public String getTel2() { return tel2; }
    public void setTel2(String tel2) { this.tel2 = tel2; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getResponsableLegal() { return responsableLegal; }
    public void setResponsableLegal(String responsableLegal) { this.responsableLegal = responsableLegal; }

    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
        this.tarifAdhesion = categorie.getTarifBase();
    }

    public Club getClub() { return club; }
    public void setClub(Club club) { this.club = club; }

    public String getArme() { return arme; }
    public void setArme(String arme) { this.arme = arme; }

    public String getPratique() { return pratique; }
    public void setPratique(String pratique) { this.pratique = pratique; }

    public String getLateralite() { return lateralite; }
    public void setLateralite(String lateralite) { this.lateralite = lateralite; }

    public double getTarifAdhesion() { return tarifAdhesion; }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + categorie.getNom() + ")";
    }
}
