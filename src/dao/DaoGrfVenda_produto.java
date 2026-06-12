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
import bean.GrfVenda_produto;

public class DaoGrfVenda_produto extends DaoAbstract {

    @Override
    public void insert(Object object) {
        GrfVenda_produto grfVenda_produto = (GrfVenda_produto) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_felrin";
            String password = "gabrielly_feltrin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_venda_produto values(?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfVenda_produto.getGrfIdVendaProduto());
            pst.setInt(2, grfVenda_produto.getGrfIdProduto());
            pst.setInt(3, grfVenda_produto.getGrfIdVenda());
            pst.setInt(4, grfVenda_produto.getGrfQuantidade());
            pst.setDouble(5, grfVenda_produto.getGrfPreco());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void update(Object object) {
        GrfVenda_produto grfVenda_produto = (GrfVenda_produto) object;
    }

    @Override
    public void delete(Object object) {
        GrfVenda_produto grfVenda_produto = (GrfVenda_produto) object;
    }

    @Override
    public Object list(int id) {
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

            String sql = "select * from grf_venda_produto";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println("ID Venda Produto: " + rs.getInt("id_venda_produto"));
                System.out.println("ID Produto: " + rs.getInt("id_produto"));
                System.out.println("ID Venda: " + rs.getInt("id_venda"));
                System.out.println("Quantidade: " + rs.getInt("quantidade"));
                System.out.println("Preço: " + rs.getDouble("preco"));
                System.out.println("----------------------");
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

        return null;
    }
}