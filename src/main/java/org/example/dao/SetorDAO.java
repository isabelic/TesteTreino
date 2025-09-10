package org.example.dao;

import org.example.model.Setor;

import java.io.PipedInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SetorDAO {

    public boolean existeSetor(Setor setor) {
        String sql = "SELECT nome FROM Setor WHERE nome = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, setor.getNome());

            ResultSet rt = st.executeQuery();
            if (rt.next()) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public void inserirSetor(Setor setor) {
        String sql = "INSERT INTO Setor(nome) VALUES(?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, setor.getNome());
            st.executeUpdate();

            System.out.println("Setor cadastrado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<Setor> listarSetores(){
        List<Setor> setores = new ArrayList<>();


        String sql = "SELECT id,nome FROM Setor";

        try(Connection conn = Conexao.conectar();
        PreparedStatement st = conn.prepareStatement(sql)){

            ResultSet rt = st.executeQuery();

            while(rt.next()){
                int idS = rt.getInt("id");
                String nomeS = rt.getString("nome");

                var setor = new Setor(idS,nomeS);
                setores.add(setor);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return setores;
    }
}


