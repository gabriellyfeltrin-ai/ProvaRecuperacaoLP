/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.GrfUsuarios;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import testes.JdbcNrcCrud;

public class DaoGrfUsuarios extends DaoAbstract {

    @Override
    public void insert(Object object) {

        GrfUsuarios grfUsuarios = (GrfUsuarios) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_usuarios values(?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfUsuarios.getGrfIdUsuarios());
            pst.setString(2, grfUsuarios.getGrfNome());
            pst.setString(3, grfUsuarios.getGrfLogin());
            pst.setString(4, grfUsuarios.getGrfSenha());
            pst.setString(5, grfUsuarios.getGrfPerfil());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void update(Object object) {

        GrfUsuarios grfUsuarios = (GrfUsuarios) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "update grf_usuarios set grf_nome=?, grf_login=?, grf_senha=?, grf_perfil=? where grf_id_usuario=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setString(1, grfUsuarios.getGrfNome());
            pst.setString(2, grfUsuarios.getGrfLogin());
            pst.setString(3, grfUsuarios.getGrfSenha());
            pst.setString(4, grfUsuarios.getGrfPerfil());
            pst.setInt(5, grfUsuarios.getGrfIdUsuarios());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(Object object) {

        GrfUsuarios grfUsuarios = (GrfUsuarios) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "delete from grf_usuarios where grf_id_usuario=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfUsuarios.getGrfIdUsuarios());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Object list(int id) {

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_feltrin";
            String password = "gabrielly_feltrin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "select * from grf_usuarios where grf_id_usuario=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                GrfUsuarios grfUsuarios = new GrfUsuarios();

                grfUsuarios.setGrfIdUsuarios(rs.getInt("grf_id_usuario"));
                grfUsuarios.setGrfNome(rs.getString("grf_nome"));
                grfUsuarios.setGrfLogin(rs.getString("grf_login"));
                grfUsuarios.setGrfSenha(rs.getString("grf_senha"));
                grfUsuarios.setGrfPerfil(rs.getString("grf_perfil"));

                return grfUsuarios;
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

        return null;
    }

    @Override
    public Object listAll() {

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_feltrin";
            String password = "gabrielly_feltrin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "select * from grf_usuarios";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("grf_id_usuario"));
                System.out.println("Nome: " + rs.getString("grf_nome"));
                System.out.println("Login: " + rs.getString("grf_login"));
                System.out.println("Senha: " + rs.getString("grf_senha"));
                System.out.println("Perfil: " + rs.getString("grf_perfil"));
                System.out.println("--------------------------------");

            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

        return null;
    }
}