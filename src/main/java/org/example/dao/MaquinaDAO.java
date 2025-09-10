package org.example.dao;

import org.example.model.Maquina;
import org.example.model.Setor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MaquinaDAO {

    public boolean existeMaquinaNoSetor(Maquina maquina){
        String sql =" SELECT nome FROM Maquina WHERE nome = ? AND idSetor = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement st = conn.prepareStatement(sql)){

            st.setString(1,maquina.getNome());
            st.setInt(2,maquina.getIdSetor());

            ResultSet rt = st.executeQuery();

            if(rt.next()){
                return true;

            }
        } catch(SQLException e){
            e.printStackTrace();
        }
         return false;

    }



    public void inserirMaquina(Maquina maquina){
        String sql = "INSERT INTO Maquina(nome,idSetor,status) VALUES(?,?,?)";


        try (Connection conn = Conexao.conectar();
        PreparedStatement st = conn.prepareStatement(sql)){

            st.setString(1,maquina.getNome());
            st.setInt(2,maquina.getIdSetor());
            st.setString(3,maquina.getStatus());
            st.executeUpdate();

            System.out.println("Máquina cadastrada com sucesso!");

        } catch(SQLException e){
            e.printStackTrace();
        }
    }

}
