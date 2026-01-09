package Main.Java.Contratos;

import java.io.File;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;


// Clase para leer contratos desde un archivo XML
public class LectorXML {

    // Método para leer el archivo XML y devolver una lista de contratos
    public static ArrayList<Contrato> leerXML(String ruta) throws Exception {
        ArrayList<Contrato> lista = new ArrayList<>();

        // Configurar el parser XML
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(new File(ruta));
        doc.getDocumentElement().normalize();

        // Obtener todos los nodos de contrato
        NodeList nodos = doc.getElementsByTagName("contrato");

        // Recorrer los nodos y extraer la información
        for (int i = 0; i < nodos.getLength(); i++) {
            Element e = (Element) nodos.item(i);

            // Extraer valores de cada campo
            String nif = getValor(e, "nif");
            String adjudicatario = getValor(e, "adjudicatario");
            String objetoGenerico = getValor(e, "objetoGenerico");
            String objeto = getValor(e, "objeto");
            String fecha = getValor(e, "fechaAdjudicacion");

            // Limpiar importe: quitar € y reemplazar coma por punto
            String importeStr = getValor(e, "importe").replace("€","").trim().replace(",", ".");
            double importe = importeStr.isEmpty() ? 0.0 : Double.parseDouble(importeStr);

            // Crear objeto Contrato y añadirlo a la lista
            Contrato c = new Contrato(nif, adjudicatario, objetoGenerico, objeto, importe, fecha);
            lista.add(c);
        }

        return lista;
    }

    // Método auxiliar para obtener el valor de un tag dentro de un elemento
    private static String getValor(Element e, String tag) {
        Node nodo = e.getElementsByTagName(tag).item(0);
        return nodo != null ? nodo.getTextContent() : "";
    }
}
