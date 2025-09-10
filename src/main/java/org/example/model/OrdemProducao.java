package org.example.model;
import java.util.Date;

public class OrdemProducao {
    private int id;
    private int idProduto;
    private int idMaquina;
    private double quantidadeProduzir;
    private Date dataSolicitacao;
    private String status; // PENDENTE / EM_EXECUCAO / CONCLUIDA

    public OrdemProducao() {}

    public OrdemProducao(int id, int idProduto, int idMaquina, double quantidadeProduzir, Date dataSolicitacao, String status) {
        this.id = id;
        this.idProduto = idProduto;
        this.idMaquina = idMaquina;
        this.quantidadeProduzir = quantidadeProduzir;
        this.dataSolicitacao = dataSolicitacao;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }

    public int getIdMaquina() { return idMaquina; }
    public void setIdMaquina(int idMaquina) { this.idMaquina = idMaquina; }

    public double getQuantidadeProduzir() { return quantidadeProduzir; }
    public void setQuantidadeProduzir(double quantidadeProduzir) { this.quantidadeProduzir = quantidadeProduzir; }

    public Date getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(Date dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
