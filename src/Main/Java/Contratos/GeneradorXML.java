package Main.Java.Contratos;

import java.io.File;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class GeneradorXML {

    // Método para generar un archivo XML con los contratos desde la base de datos
    public static void generar(String rutaSalida) throws Exception {
        Connection con = ConexionBD.getConexion();
        Statement st = con.createStatement();
        // Ejecutar consulta para obtener todos los contratos
        ResultSet rs = st.executeQuery("SELECT * FROM contratos");

        // Configurar el documento XML
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.newDocument();

        // Crear el elemento raíz
        Element raiz = doc.createElement("contratos");
        doc.appendChild(raiz);

        // Recorrer los resultados y crear elementos XML
        while (rs.next()) {
            Element contrato = doc.createElement("contrato");

            // Añadir subelementos con los datos del contrato
            contrato.appendChild(crearElemento(doc, "nif", rs.getString("nif")));
            contrato.appendChild(crearElemento(doc, "adjudicatario", rs.getString("adjudicatario")));
            contrato.appendChild(crearElemento(doc, "objetoGenerico", rs.getString("objeto_generico")));
            contrato.appendChild(crearElemento(doc, "objeto", rs.getString("objeto")));
            contrato.appendChild(crearElemento(doc, "importe", rs.getString("importe")));
            contrato.appendChild(crearElemento(doc, "fechaAdjudicacion", rs.getString("fecha_adjudicacion")));


            raiz.appendChild(contrato);
        }

        // Transformar el documento DOM a un archivo XML
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File(rutaSalida)));

        con.close();
        System.out.println("✔ XML generado correctamente en " + rutaSalida);
    }

    // Método auxiliar para crear un elemento con texto
    private static Element crearElemento(Document doc, String nombre, String valor) {
        Element e = doc.createElement(nombre);
        e.appendChild(doc.createTextNode(valor != null ? valor : ""));
        return e;
    }
}
