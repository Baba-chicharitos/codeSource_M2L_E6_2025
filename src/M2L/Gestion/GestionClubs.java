package M2L.Gestion;

import M2L.model.Club;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GestionClubs {
    private List<Club> clubs = new ArrayList<>();

    // Charger les clubs depuis un fichier XML
    public void chargerDepuisXML(String cheminFichier) {
        try {
            File xmlFile = new File(cheminFichier);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("club");

            for (int i = 0; i < nList.getLength(); i++) {
                Node node = nList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) node;

                    int id = Integer.parseInt(elem.getAttribute("id"));
                    String nom = elem.getElementsByTagName("nom").item(0).getTextContent();
                    String adresse = elem.getElementsByTagName("adresse").item(0).getTextContent();
                    String contact = elem.getElementsByTagName("contact").item(0).getTextContent();
                    String tel = elem.getElementsByTagName("tel").item(0).getTextContent();
                    String mail = elem.getElementsByTagName("mail").item(0).getTextContent();
                    String site = elem.getElementsByTagName("site").item(0).getTextContent();

                    Club c = new Club(id, nom, adresse, contact, tel, mail, site);
                    clubs.add(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Club> getClubs() {
        return clubs;
    }
}
