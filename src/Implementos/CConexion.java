package Implementos;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;

public class CConexion {

    private static final Properties props = cargarPropiedades();

    private static Properties cargarPropiedades() {
        Properties p = new Properties();
        try (InputStream in = CConexion.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) p.load(in);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo cargar db.properties: " + e.getMessage());
        }
        return p;
    }

    public static Connection estableceConexion() {
        Connection conectar = null;
        try {
            Class.forName(props.getProperty("db.driver"));
            conectar = DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
            );
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Problemas en la conexion: " + e.getMessage());
        }
        return conectar;
    }
}
