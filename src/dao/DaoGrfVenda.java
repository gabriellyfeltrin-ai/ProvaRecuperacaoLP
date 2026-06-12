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
import bean.GrfVenda;
import java.sql.Date;

public class DaoGrfVenda extends DaoAbstract {

    @Override
    public void insert(Object object) {
        GrfVenda grfVenda = (GrfVenda) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_venda values(?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfVenda.getGrfIdVenda());
            pst.setInt(2, grfVenda.getGrfIdCliente());
            pst.setDate(3, (Date) grfVenda.getGrfDataVenda());
            pst.setDouble(4, grfVenda.getGrfValorTotal());
            pst.setString(5, grfVenda.getGrfFormaPagamento());
            pst.setString(6, grfVenda.getGrfStatus());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void update(Object object) {
        GrfVenda grfVenda = (GrfVenda) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_rivas";
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "update grf_venda set "
                    + "id_cliente=?, "
                    + "data_venda=?, "
                    + "valor_total=?, "
                    + "forma_pagamento=?, "
                    + "status=? "
                    + "where id_venda=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfVenda.getGrfIdCliente());
            pst.setDate(2, (Date) grfVenda.getGrfDataVenda());
            pst.setDouble(3, grfVenda.getGrfValorTotal());
            pst.setString(4, grfVenda.getGrfFormaPagamento());
            pst.setString(5, grfVenda.getGrfStatus());
            pst.setInt(6, grfVenda.getGrfIdVenda());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(Object object) {
        GrfVenda grfVenda = (GrfVenda) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_feltrin";
            String password = "gabrielly_feltin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "delete from grf_venda where id_venda=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfVenda.getGrfIdVenda());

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

            String sql = "select * from grf_venda where id_venda=?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                GrfVenda grfVenda = new GrfVenda();

                grfVenda.setGrfIdVenda(rs.getInt("id_venda"));
                grfVenda.setGrfIdCliente(rs.getInt("id_cliente"));
                grfVenda.setGrfDataVenda(rs.getDate("data_venda"));
                grfVenda.setGrfValorTotal(rs.getDouble("valor_total"));
                grfVenda.setGrfFormaPagamento(rs.getString("forma_pagamento"));
                grfVenda.setGrfStatus(rs.getString("status"));

                return grfVenda;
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

            String sql = "select * from grf_venda";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id_venda"));
                System.out.println("ID Cliente: " + rs.getInt("id_cliente"));
                System.out.println("Data Venda: " + rs.getDate("data_venda"));
                System.out.println("Valor Total: " + rs.getDouble("valor_total"));
                System.out.println("Forma Pagamento: " + rs.getString("forma_pagamento"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("-------------------------");
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

        return null;
    }
}