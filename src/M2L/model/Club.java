package M2L.model;

import java.io.Serializable;

public class Club implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idClub;
    private String nom;
    private String adresse;
    private String contact;
    private String tel;
    private String mail;
    private String siteWeb;

    public Club() {}

    public Club(int id, String nom, String adresse, String contact, String tel, String mail, String siteWeb) {
        this.idClub = id;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
        this.tel = tel;
        this.mail = mail;
        this.siteWeb = siteWeb;
    }

    // Getters / Setters
    public int getIdClub() { return idClub; }
    public void setIdClub(int idClub) { this.idClub = idClub; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }


    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }

    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }

    public String getSiteWeb() { return siteWeb; }
    public void setSiteWeb(String siteWeb) { this.siteWeb = siteWeb; }

    @Override
    public String toString() {
        return nom + " - " + adresse;
    }
}
