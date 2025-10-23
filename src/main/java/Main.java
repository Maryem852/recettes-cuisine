import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Schema;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathConstants;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class Main {
    public static void main(String[] args) {
        try {
            File xmlFile = new File("src/main/resources/recettes.xml");
            File xsdFile = new File("src/main/resources/recette.xsd");

            SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
            Schema schema = schemaFactory.newSchema(xsdFile);
            Validator validator = schema.newValidator();
            validator.validate(new javax.xml.transform.stream.StreamSource(xmlFile));

            System.out.println(" XML valide selon le XSD !");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);

            XPath xpath = XPathFactory.newInstance().newXPath();

           
            XPathExpression exprNoms = xpath.compile("//recette/nom/text()");
            NodeList noms = (NodeList) exprNoms.evaluate(doc, XPathConstants.NODESET);
            System.out.println(" Liste des recettes :");
            for (int i = 0; i < noms.getLength(); i++) {
                System.out.println(" - " + noms.item(i).getNodeValue());
            }


            XPathExpression exprItalie = xpath.compile("//recette[origine='Italie']/nom/text()");
            NodeList italie = (NodeList) exprItalie.evaluate(doc, XPathConstants.NODESET);
            System.out.println("\n Recettes d'Italie :");
            for (int i = 0; i < italie.getLength(); i++) {
                System.out.println(" - " + italie.item(i).getNodeValue());
            }


            XPathExpression exprRapide = xpath.compile("//recette[tempsPreparation<30]/nom/text()");
            NodeList rapides = (NodeList) exprRapide.evaluate(doc, XPathConstants.NODESET);
            System.out.println("\n Recettes rapides (<30 min) :");
            for (int i =0; i < rapides.getLength(); i++) {
                System.out.println(" - " + rapides.item(i).getNodeValue());
            }

        } catch (Exception e) {
            System.out.println(" Erreur : " + e.getMessage());
        }
    }
}
