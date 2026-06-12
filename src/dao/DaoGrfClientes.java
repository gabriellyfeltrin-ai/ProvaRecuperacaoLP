/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import testes.JdbcNrcCrud;
import bean.GrfClientes;
import java.sql.Date;

/**
 *
 * @author u07084839178
 */
public class DaoGrfClientes extends DaoAbstract{

 @Override
    
public void insert(Object object) {

    GrfClientes cliente = (GrfClientes) object;

    try {
        Class.forName("com.mysql.jdbc.Driver");

        String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltri";
        String user = "gabrielly_rivas";
        String password = "gabrielly_rivas";

        Connection cnt = DriverManager.getConnection(url, user, password);

        String sql = "INSERT INTO grf_clientes VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        PreparedStatement pst = cnt.prepareStatement(sql);

        pst.setInt(1, cliente.getGrfIdClientes());
        pst.setString(2, cliente.getGrfNome());
        pst.setString(3, cliente.getGrfCpf());
        pst.setString(4, cliente.getGrfRg());

        pst.setDate(5,
                new java.sql.Date(
                        cliente.getGrfDataNascimento().getTime()));

        pst.setString(6, cliente.getGrfSexo());
        pst.setString(7, cliente.getGrfTelefone());
        pst.setString(8, cliente.getGrfCelular());
        pst.setString(9, cliente.getGrfEmail());
        pst.setString(10, cliente.getGrfEndereco());
        pst.setString(11, cliente.getGrfNumero());
        pst.setString(12, cliente.getGrfBairro());
        pst.setString(13, cliente.getGrfCidade());
        pst.setString(14, cliente.getGrfEstado());

        pst.setDate(15,
                new java.sql.Date(
                        cliente.getGrfDataCadastro().getTime()));

        pst.executeUpdate();

        pst.close();
        cnt.close();

    } catch (ClassNotFoundException | SQLException ex) {
        Logger.getLogger(DaoGrfClientes.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
    
    @Override
    public void update(Object object) {
       GrfClientes nrcClientes = (GrfClientes) object; 
    }

    @Override
    public void delete(Object object) {
       GrfClientes nrcClientes = (GrfClientes) object; 
    }

    @Override
    public Object list(int id) {
        return null;
    }

    @Override
    
   public Object listAll() {
    try {
        Class.forName("com.mysql.jdbc.Driver");

        String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
        String user = "gabrielly_rivs";
        String password = "gabrielly_rivas";

        Connection cnt = DriverManager.getConnection(url, user, password);

        String sql = "SELECT * FROM grf_clientes";

        PreparedStatement pst = cnt.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id_cliente"));
            System.out.println("Nome: " + rs.getString("nome"));
            System.out.println("CPF: " + rs.getString("cpf"));
            System.out.println("---------------------");
        }

        rs.close();
        pst.close();
        cnt.close();

    } catch (ClassNotFoundException | SQLException ex) {
        Logger.getLogger(DaoGrfClientes.class.getName())
                .log(Level.SEVERE, null, ex);
    }

    return null;
}
    
}
