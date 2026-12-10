
package cl.duoc.estudiomusicalvyl_sound.conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/vyl_sound";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";
    public static Connection obtenerConnexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

}
