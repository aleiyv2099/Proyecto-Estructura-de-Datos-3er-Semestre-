package Implementos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class CLogin {

    public String buscar_Usuario;
    public String user3;
    public static ResultSet resultado;
    public static PreparedStatement sentencia_preparada;
    public static int resultado_numero = 0;

    public String validaUsuario(JTextField ingresoCorreo, JPasswordField ingresoContrasenia) {
        String consul = null;
        Connection conexion = null;
        try {
            conexion = CConexion.estableceConexion();
            String valida_usuario = "SELECT * FROM Usuarios WHERE ingresoCorreo = ? AND ingresoContrasenia = ?";
            sentencia_preparada = conexion.prepareStatement(valida_usuario);
            sentencia_preparada.setString(1, ingresoCorreo.getText());
            sentencia_preparada.setString(2, new String(ingresoContrasenia.getPassword()));
            resultado = sentencia_preparada.executeQuery();

            if (resultado.next()) {
                JOptionPane.showMessageDialog(null, "El usuario es correcto");
                consul = "El usuario es correcto";
                Inicio.MenuProyecto menu = new Inicio.MenuProyecto();
                menu.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese las credenciales nuevamente");
                consul = "Ingrese las credenciales nuevamente";
                Inicio.IniciodeSesionbonito iniciarSes = new Inicio.IniciodeSesionbonito();
                iniciarSes.setVisible(true);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage());
        } finally {
            try {
                if (sentencia_preparada != null) sentencia_preparada.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error al cerrar conexion: " + e.getMessage());
            }
        }
        return consul;
    }

    public int guardarUsuario(JTextField ingresoUsuario, JPasswordField ingresoContrasenia, JTextField ingresoCorreo) {
        int resultado = 0;
        String sentencia_guardar = "INSERT INTO Usuarios(ingresoUsuario, ingresoContrasenia, ingresoCorreo) VALUES (?, ?, ?)";
        try (Connection conexion = CConexion.estableceConexion();
             PreparedStatement ps = conexion.prepareStatement(sentencia_guardar)) {
            ps.setString(1, ingresoUsuario.getText());
            ps.setString(2, new String(ingresoContrasenia.getPassword()));
            ps.setString(3, ingresoCorreo.getText());
            resultado = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Guardado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudo guardar: " + e.getMessage());
        }
        return resultado;
    }
}
