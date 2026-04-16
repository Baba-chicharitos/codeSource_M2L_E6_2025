package M2L.Gestion;

import M2L.model.Categorie;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GestionCategories {
    private List<Categorie> categories = new ArrayList<>();

    // Charger les catégories depuis un fichier XML
    public void chargerDepuisXML(String cheminFichier) {
        try {
            File xmlFile = new File(cheminFichier);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("categorie");

            for (int i = 0; i < nList.getLength(); i++) {
                Node node = nList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) node;

                    int id = Integer.parseInt(elem.getAttribute("id"));
                    String nom = elem.getElementsByTagName("nom").item(0).getTextContent();
                    String code = elem.getElementsByTagName("code").item(0).getTextContent();
                    int anneeMin = Integer.parseInt(elem.getElementsByTagName("annee_min").item(0).getTextContent());
                    int anneeMax = Integer.parseInt(elem.getElementsByTagName("annee_max").item(0).getTextContent());


                    Categorie c = new Categorie(id, nom, code, anneeMin, anneeMax, 0);
                    categories.add(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Categorie> getCategories() {
        return categories;
    }
}
