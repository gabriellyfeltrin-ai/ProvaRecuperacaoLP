/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.GrfProdutos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import testes.JdbcNrcCrud;

public class DaoGrfProdutos extends DaoAbstract {

    @Override
    public void insert(Object object) {

        GrfProdutos grfProdutos = (GrfProdutos) object;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_gabrielly_feltrin";
            String user = "gabrielly_feltrin";
            String password = "gabrielly_feltrin";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into grf_produtos values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, grfProdutos.getGrfIdProdutos());
            pst.setString(2, grfProdutos.getGrfNome());
            pst.setString(3, grfProdutos.getGrfDescricao());
            pst.setString(4, grfProdutos.getGrfTipo());
            pst.setString(5, grfProdutos.getGrfCategoria());
            pst.setString(6, grfProdutos.getGrfMaterial());
            pst.setString(7, grfProdutos.getGrfCor());
            pst.setDouble(8, grfProdutos.getGrfPeso());
            pst.setString(9, grfProdutos.getGrfTamanho());
            pst.setDouble(10, grfProdutos.getGrfPrecoCusto());
            pst.setDouble(11, grfProdutos.getGrfPrecoVenda());
            pst.setDouble(12, grfProdutos.getGrfMargemLucro());
            pst.setInt(13, grfProdutos.getGrfQuantidadeEstoque());
            pst.setString(14, grfProdutos.getGrfCodigoBarras());
            pst.setInt(15, grfProdutos.getGrfIdFornecedor());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @Override
    public void update(Object object) {

        GrfProdutos grfProdutos = (GrfProdutos) object;

    }

    @Override
    public void delete(Object object) {

        GrfProdutos grfProdutos = (GrfProdutos) object;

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

            String sql = "select * from grf_produtos";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("grf_id_produtos"));
                System.out.println("Nome: " + rs.getString("grf_nome"));
                System.out.println("Descrição: " + rs.getString("grf_descricao"));
                System.out.println("Tipo: " + rs.getString("grf_tipo"));
                System.out.println("Categoria: " + rs.getString("grf_categoria"));
                System.out.println("Material: " + rs.getString("grf_material"));
                System.out.println("Cor: " + rs.getString("grf_cor"));
                System.out.println("Peso: " + rs.getDouble("grf_peso"));
                System.out.println("Tamanho: " + rs.getString("grf_tamanho"));
                System.out.println("Preço Custo: " + rs.getDouble("grf_preco_custo"));
                System.out.println("Preço Venda: " + rs.getDouble("grf_preco_venda"));
                System.out.println("Margem Lucro: " + rs.getDouble("grf_margem_lucro"));
                System.out.println("Quantidade Estoque: " + rs.getInt("grf_quantidade_estoque"));
                System.out.println("Código Barras: " + rs.getString("grf_codigo_barras"));
                System.out.println("ID Fornecedor: " + rs.getInt("grf_id_fornecedor"));

            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcNrcCrud.class.getName()).log(Level.SEVERE, null, ex);
        }

        return null;
    }
}