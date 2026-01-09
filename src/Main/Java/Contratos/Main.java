package Main.Java.Contratos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try {
            // Leer contratos desde el archivo XML e insertarlos en la base de datos
            ArrayList<Contrato> contratos = LectorXML.leerXML("xml/contratos_adjudicados_sep_24.xml");
            // Insertar contratos en la base de datos
            InsertarContratos.insertar(contratos);
            // Generar un archivo XML con los contratos desde la base de datos
            GeneradorXML.generar("xml/contratos_sin_tipo.xml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
