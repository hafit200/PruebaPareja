/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modelo;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Asus
 */
public class Factura {
    private int id;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetalleFactura> items;

    public Factura() {
    }

    public Factura(int id, LocalDate fecha, Cliente cliente, List items) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.items = items;
    }
    
    
    
}

