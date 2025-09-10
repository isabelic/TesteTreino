package org.example.dao;

import com.mysql.cj.jdbc.PreparedStatementWrapper;
import org.example.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProdutoDAO {

        public boolean buscarProdutoExistenteCategoria(Produto produto){
            String sql = "SELECT nome FROM Produto WHERE nome = ? AND categoria = ?  ";

            try(Connection conn = Conexao.conectar();
                PreparedStatement st = conn.prepareStatement(sql)){

                    st.setString(1,produto.getNome());
                    st.setString(2,produto.getCategoria());

                ResultSet rt = st.executeQuery();
                if(rt.next()){
                    return true;
                }

            }catch (SQLException e){
                e.printStackTrace();
            }
            return false;
        }

        public void inserirProduto(Produto produto){
            String sql = "INSERT INTO Produto(nome,categoria) VALUES(?,?)";


            try(Connection conn = Conexao.conectar();
                PreparedStatement st = conn.prepareStatement(sql)){

                st.setString(1, produto.getNome());
                st.setString(2, produto.getCategoria());
                st.executeUpdate();

                System.out.println("Produto cadastrado com sucesso!");


            }catch (SQLException e){
                e.printStackTrace();
            }
        }
}
