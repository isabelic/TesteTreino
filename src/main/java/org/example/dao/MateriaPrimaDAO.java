package org.example.dao;

import org.example.model.MateriaPrima;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MateriaPrimaDAO {

    public boolean materiaPrimaExiste(MateriaPrima materiaPrima){
        String sql ="SELECT nome FROM MateriaPrima WHERE nome = ? ";

        try(Connection conn = Conexao.conectar();
            PreparedStatement st = conn.prepareStatement(sql)){

            st.setString(1,materiaPrima.getNome());

            ResultSet rt = st.executeQuery();

            if(rt.next()){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();

        }
        return false;
    }


    public void inserirMateriaPrima(MateriaPrima materiaPrima){
        String sql = "INSERT INTO MateriaPrima(nome,estoque) VALUES(?,?)";


        try(Connection conn = Conexao.conectar();
        PreparedStatement st = conn.prepareStatement(sql)){
            st.setString(1,materiaPrima.getNome());
            st.setDouble(2,materiaPrima.getEstoque());
            st.executeUpdate();


            System.out.println("Matéria-Prima cadastrada com sucesso! ");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
