package Main.Java.Contratos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class InsertarContratos {

    // Método para insertar una lista de contratos en la base de datos
    public static void insertar(ArrayList<Contrato> contratos) {
        try {
            // Obtener conexión a la base de datos
            Connection con = ConexionBD.getConexion();
            con.setAutoCommit(true); // Guardar automáticamente

            // Sentencia SQL para insertar un contrato
            String sql = "INSERT INTO contratos (nif, adjudicatario, objeto_generico, objeto, importe, fecha_adjudicacion) VALUES (?,?,?,?,?,?)";
            // Preparar la sentencia
            PreparedStatement ps = con.prepareStatement(sql);

            // Recorrer la lista de contratos e insertarlos uno a uno
            for (Contrato c : contratos) {
                ps.setString(1, c.getNif());
                ps.setString(2, c.getAdjudicatario());
                ps.setString(3, c.getObjetoGenerico());
                ps.setString(4, c.getObjeto());
                ps.setDouble(5, c.getImporte());
                ps.setString(6, c.getFechaAdjudicacion().substring(0,10)); // solo YYYY-MM-DD
                ps.executeUpdate();
                System.out.println("Insertado: " + c.getNif());
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
