package dao;

import bean.GrfFornecedores;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import testes.JdbcNrcCrud;

public class DaoGrfFornecedores extends DaoAbstract {

    @Override
    public void insert(Object object) {

        GrfFornecedores grfFornecedores = (GrfFornecedores) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_rivas";
            String password = "gabrielly_feltrin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_fornecedores values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfFornecedores.getGrfIdFornecedores());
            pst.setString(2, grfFornecedores.getGrfNome());
            pst.setString(3, grfFornecedores.getGrfCnpj());
            pst.setInt(4, grfFornecedores.getGrfCategoria());
            pst.setString(5, grfFornecedores.getGrfTelefone());
            pst.setString(6, grfFornecedores.getGrfEmail());
            pst.setString(7, grfFornecedores.getGrfBairro());
            pst.setString(9, grfFornecedores.getGrfNumero());
            pst.setString(10, grfFornecedores.getGrfCidade());
            pst.setString(11, grfFornecedores.getGrfEstado());
            pst.setString(12, grfFornecedores.getGrfCep());
            pst.setString(13, grfFornecedores.getGrfHorarioAtendimento());
            pst.setString(14, grfFornecedores.getGrfSite());
            pst.setInt(15, grfFornecedores.getGrfStatus());
            pst.setString(16, grfFornecedores.getGrfDiasEntrega());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    @Override
    public void update(Object object) {

        GrfFornecedores grfFornecedores = (GrfFornecedores) object;

    }

    @Override
    public void delete(Object object) {

        GrfFornecedores grfFornecedores = (GrfFornecedores) object;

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
            String user = "gabrielly_rivas";
            String password = "gabrielly_rivas";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "select * from grf_fornecedores";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("id: " + rs.getInt("grf_id_fornecedores"));
                System.out.println("nome: " + rs.getString("grf_nome"));

            }

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }

        return null;
    }
}