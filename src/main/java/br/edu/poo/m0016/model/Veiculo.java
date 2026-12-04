package br.edu.poo.m0016.model;

import java.math.BigDecimal;

public class Veiculo {

    private int idVeiculo;

    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private String cor;

    private BigDecimal valorDiaria;

    private boolean disponivel;

    public Veiculo() {
    }

    public Veiculo(String marca, String modelo, int ano,
                   String placa, String cor, BigDecimal valorDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.cor = cor;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    public int getIdVeiculo() {
        return idVeiculo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public String getPlaca() {
        return placa;
    }

    public String getCor() {
        return cor;
    }

    public BigDecimal getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setIdVeiculo(int idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setValorDiaria(BigDecimal valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
