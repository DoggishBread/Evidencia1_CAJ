package com.mycompany.dao;

import com.mycompany.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios_iac (nombre, edad, sexo, estatura_m, peso_kg, cadera_cm, iac_calculado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setInt(2, usuario.getEdad());
            ps.setString(3, usuario.getSexo());
            ps.setDouble(4, usuario.getEstatura());
            ps.setDouble(5, usuario.getPeso());
            ps.setDouble(6, usuario.getCadera());
            ps.setDouble(7, usuario.getIac());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }
}