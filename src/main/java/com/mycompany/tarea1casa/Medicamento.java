/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tarea1casa;

/**
 *
 * @author Paul Granados
 */
public class Medicamento {
private Integer codigo ;
private String nombreMedicamento;
private String usoMedicamento;
private Integer stock;

    public Medicamento(Integer codigo, String nombreMedicamento, String usoMedicamento, Integer stock) {
        this.codigo = codigo;
        this.nombreMedicamento = nombreMedicamento;
        this.usoMedicamento = usoMedicamento;
        this.stock = stock;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public void setNombreMedicamento(String nombreMedicamento) {
        this.nombreMedicamento = nombreMedicamento;
    }

    public String getUsoMedicamento() {
        return usoMedicamento;
    }

    public void setUsoMedicamento(String usoMedicamento) {
        this.usoMedicamento = usoMedicamento;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
