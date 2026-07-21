/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modelo;

/**
 *
 * @author Asus
 */
public class ClienteVip extends Cliente {
    private double porcentajeFidelidad;

    public ClienteVip() {
    }

    public ClienteVip(double porcentajeFidelidad) {
        this.porcentajeFidelidad = porcentajeFidelidad;
    }

    public ClienteVip(double porcentajeFidelidad, int id, String nombre, String email, String telefono) {
        super(id, nombre, email, telefono);
        this.porcentajeFidelidad = porcentajeFidelidad;
    }
    
    
    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * (porcentajeFidelidad / 100.0);
    }

    public double getPorcentajeFidelidad() { return porcentajeFidelidad; }

  
}
