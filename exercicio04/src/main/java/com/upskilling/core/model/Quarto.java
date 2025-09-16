package com.upskilling.core.model;

public class Quarto {
    private int numero;
    private String tipo;
    private StatusEnum status;

    public Quarto(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.status = StatusEnum.DISPONIVEL;
    }

    public Quarto(int numero, String tipo, StatusEnum status) {
        this.numero = numero;
        this.tipo = tipo;
        this.status = status;
    }

    public void reservarQuarto(Quarto quarto) {
        if(quarto.status.equals(StatusEnum.OCUPADO))
            throw new RuntimeException("Quarto já reservado");

        quarto.status = StatusEnum.OCUPADO;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public static enum StatusEnum {
        DISPONIVEL,
        OCUPADO
    }

    @Override
    public String toString() {
        return "Quarto: " + numero + " | Tipo: " + tipo + " | Status: " + status;
    }
}
