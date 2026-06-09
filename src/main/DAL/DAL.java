package main.DAL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import main.Tienda.Usuario;

public class DAL {

    Conexion conexion = new Conexion();

    public boolean agregarUsuario(Usuario emp) {

        try {

            Connection con = Conexion.getConexion();

            String sql
                    = "INSERT INTO usuarios(nombre, correo) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public boolean editarUsuario(Usuario emp) {

        try {

            Connection con = Conexion.getConexion();

            String sql
                    = "UPDATE usuarios SET nombre=?, correo=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());
            ps.setInt(3, emp.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public boolean eliminarUsuario(int id) {

        try {

            Connection con = Conexion.getConexion();

            String sql
                    = "DELETE FROM usuarios WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public ResultSet listarUsuarios() {

        try {

            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM usuarios";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return null;
        }
    }
}
