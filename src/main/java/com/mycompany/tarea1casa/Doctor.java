/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tarea1casa;

/**
 *
 * @author Paul Granados
 */
public class Doctor {
     protected Integer codigo;
    protected String nombreDoctor;
    protected String telefonoDoctor;
    protected String especialidad;

    public Doctor(Integer codigo, String nombreDoctor, String telefonoDoctor, String especialidad) {
        this.codigo = codigo;
        this.nombreDoctor = nombreDoctor;
        this.telefonoDoctor = telefonoDoctor;
        this.especialidad = especialidad;
    }
}
