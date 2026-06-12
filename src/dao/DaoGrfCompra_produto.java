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
import testes.JdbcGrfCrud;
import bean.GrfCompra_produto;

/**
 *
 * @author u71744222177
 */
public class DaoGrfCompra_produto extends DaoAbstract{

    @Override
    public void insert(Object object) {
       GrfCompra_produto nrcCompra_produto = (GrfCompra_produto) object;
       try {
            Class.forName("com.mysql.jdbc.Driver");
            String url, user, password;
            url="jdbc:mysql://10.7.0.51:33062/db_feltrin_feltrin";
            user="nureen_centurion";
            password="gabrielly_feltrin";
            
            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password); 
            
            GrfCompra_produto grfCompra_produto = (GrfCompra_produto) object;

            String sql = "insert into grf_compra_produto values(?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfCompra_produto.getGrfIdCompraProduto());
            pst.setInt(2, grfCompra_produto.getGrfProduto());
            pst.setInt(3, grfCompra_produto.getGrfCompra());
            pst.setInt(4, grfCompra_produto.getGrfQuantidade());
            pst.setDouble(5, grfCompra_produto.getGrfPreco());

            pst.executeUpdate();
            
                                        
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void update(Object object) {
       GrfCompra_produto grfCompra_produto = (GrfCompra_produto) object; 
    }

    @Override
    public void delete(Object object) {
       GrfCompra_produto grfCompra_produto = (GrfCompra_produto) object; 
    }

    @Override
    public Object list(int id) {
        return null;
    }

    @Override
    public Object listAll() {
       try {
            Class.forName("com.mysql.jdbc.Driver");
            String url, user, password;
            url="jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            user="gabrielly_feltrin";
            password="gabrielly_feltrin";
            
            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password); 
            

            String sql = "select * from nrc_compra_produto";
            PreparedStatement pst = cnt.prepareStatement(sql);    
            ResultSet rs = pst.executeQuery();
            while (rs.next()== true){
                System.out.println("id:" + rs.getInt("grf_id_compra_produto"));
                
            }
            
                                        
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
       return null;
    }
    
}
