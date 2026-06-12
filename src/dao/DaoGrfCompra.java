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
import bean.GrfCompra;
import java.sql.Date;

public class DaoGrfCompra extends DaoAbstract {

    @Override
    public void insert(Object object) {

        GrfCompra grfCompra = (GrfCompra) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url, user, password;

            url = "jdbc:mysql://10.7.0.51:33062/db_nureen_centurion";
            user = "nureen_centurion";
            password = "nureen_centurion";

            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_compra values(?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfCompra.getGrfIdCompra());
            pst.setDate(2, null); // grfCompra.getGrfDataCompra()
            pst.setInt(3, grfCompra.getGrfCliente());
            pst.setDouble(4, grfCompra.getGrfTotal());
            pst.setInt(5, grfCompra.getGrfUsuario());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    @Override
    public void update(Object object) {

        GrfCompra grfCompra = (GrfCompra) object;

    }

    @Override
    public void delete(Object object) {

        GrfCompra grfCompra = (GrfCompra) object;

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

            url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            user = "gabrielly_feltrin";
            password = "gabrielly_feltrin";

            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password);

            String sql = "select * from grf_compra";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next() == true) {

                System.out.println("id: " + rs.getInt("grf_id_compra"));
                System.out.println("cliente: " + rs.getInt("grf_cliente"));

            }

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcGrfCrud.class.getName()).log(Level.SEVERE, null, ex);

        }

        return null;
    }
}