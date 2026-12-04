package br.edu.poo.m0016.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Locacao {

    private int idLocacao;

    private int idCliente;
    private int idVeiculo;

    private LocalDate dataInicio;
    private LocalDate dataFim;

    private BigDecimal valorTotal;

    private String status;

    public Locacao() {
    }

    public Locacao(int idCliente, int idVeiculo,
                   LocalDate dataInicio, LocalDate dataFim,
                   BigDecimal valorTotal) {

        this.idCliente = idCliente;
        this.idVeiculo = idVeiculo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorTotal = valorTotal;
        this.status = "ATIVA";
    }

    public int getIdLocacao() {
        return idLocacao;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public int getIdVeiculo() {
        return idVeiculo;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setIdLocacao(int idLocacao) {
        this.idLocacao = idLocacao;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setIdVeiculo(int idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
