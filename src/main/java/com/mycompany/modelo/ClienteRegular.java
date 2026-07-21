/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modelo;

/**
 *
 * @author Asus
 */
public class ClienteRegular extends Cliente{

    public ClienteRegular() {
    }
    
    public void CalcularDescuento(){
        
    }
    
    //Metodo calcualar descuento
    @Override
    public double calcularDescuento(double subtotal) {
        if (subtotal > 1000.00) {
            return subtotal * 0.05;
        }
        return 0.0;
    }
}
