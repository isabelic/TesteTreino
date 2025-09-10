package org.example;

import com.sun.security.jgss.GSSUtil;
import org.example.dao.*;
import org.example.model.Maquina;
import org.example.model.MateriaPrima;
import org.example.model.Produto;
import org.example.model.Setor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
     inicio();
    }

    private static void inicio() {
        boolean sair = false;


        System.out.println("///////////// PRODUÇÃO INDUSTRIAL /////////////\n " +
                "1 - Cadastrar Setor\n " +
                "2 - Cadastrar Máquina\n " +
                "3 - Cadastrar Produto\n " +
                "4-  Cadastrar Máteria-Prima\n " +

                "");
        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao){
            case 1 -> {
                cadastrarSetor();
            }
            case 2->{
                 cadastrarMaquina();
            }
            case 3 -> {
                cadastrarProduto();
            }
            case 4-> {
                cadastrarMateriaPrima();
            }
        }

    }

    private static void cadastrarMateriaPrima() {

        System.out.println("Digite o nome da máteria-prima: ");
        String nomeMateria = SC.nextLine();

        System.out.println("Qual a quantidade em estoque: ");
        double quantEstoque =  SC.nextDouble();
        SC.nextLine();


        if(!nomeMateria.isEmpty() && quantEstoque >=0){
            var materiaPrima = new MateriaPrima(nomeMateria,quantEstoque);
            var daoMP = new MateriaPrimaDAO();


            boolean materiaExiste = daoMP.materiaPrimaExiste(materiaPrima);

            if(!materiaExiste){
                daoMP.inserirMateriaPrima(materiaPrima);
            } else{
                System.out.println("Máteria-Prima já cadastrada no sistema!");

            }
        }else{
            System.out.println("ERRO. Insira dados válidos.");
        }
    }

    private static void cadastrarProduto() {
        System.out.println("Digite o nome do produto: ");
        String nomePro = SC.nextLine();

        System.out.println("Informe a categoria deste produto: ");
        String categoria = SC.nextLine();

        if(!nomePro.isEmpty() && !categoria.isEmpty()){
            var produto = new Produto(nomePro,categoria);
            var daoP = new ProdutoDAO();

            boolean produtoExiste = daoP.buscarProdutoExistenteCategoria(produto);

            if(!produtoExiste){
                daoP.inserirProduto(produto);

            } else{
                System.out.println("Produto já cadastrado no sistema!");
            }
        } else {
            System.out.println("ERRO. Insira dados válidos!");
            cadastrarProduto();
        }
    }

    private static void cadastrarMaquina() {
        System.out.println("----- CADASTRAR MÁQUINA -----\n");
        System.out.println("Digite o nome da máquina: ");
        String nomeMaquina = SC.nextLine();

        if(!nomeMaquina.isEmpty()){
            var daoS = new SetorDAO();
            List<Setor> setores = daoS.listarSetores();
            List<Integer> opcaoSetor = new ArrayList<>();

            for(Setor setor: setores){
                System.out.println("------ SETOR -------");
                System.out.println("ID: " + setor.getId());
                System.out.println("NOME: " + setor.getNome());

                opcaoSetor.add(setor.getId());
            }

            System.out.println("Informe o id do setor: ");
            int setorID = SC.nextInt();
            SC.nextLine();

            if(opcaoSetor.contains(setorID)){
                var maquina = new Maquina(nomeMaquina,setorID, "OPERACIONAL");
                var daoM = new MaquinaDAO();

                boolean maquinaExiste = daoM.existeMaquinaNoSetor(maquina);
                if(maquinaExiste == false){
                    daoM.inserirMaquina(maquina);
                    System.out.println("- NOME: " + maquina.getNome() + "\n" +
                            "- ID SETOR: " + maquina.getIdSetor() + "\n" +
                            "- STATUS: " + maquina.getStatus());

                } else{
                    System.out.println("Máquina já cadastrada no sistema!");
                }
            } else{
                System.out.println("ERRO. Insira dados válidos");
            }

            }else{
            System.out.println("O nome da máquina não pode ser vazio");
            cadastrarMaquina();
        }



    }

    private static void cadastrarSetor() {
        System.out.println("----- CADASTRAR SETOR -----\n");
        System.out.println("Informe o nome do setor: ");
        String nomeSetor = SC.nextLine();

        if(nomeSetor != null && !nomeSetor.trim().isEmpty()){
            Setor setor = new Setor(nomeSetor.trim());
            SetorDAO dao = new SetorDAO();

            boolean setorExiste = dao.existeSetor(setor);
            if(!setorExiste){
                dao.inserirSetor(setor);
            } else{
                System.out.println("Setor já cadastrado no sistema!");
            }
        } else {
            System.out.println("Insira dados válidos! setor incorreto");
        }
    }
}