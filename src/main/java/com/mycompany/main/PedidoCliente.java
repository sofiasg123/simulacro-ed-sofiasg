/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author sofiasg
 */
public class PedidoCliente {

    /**
     * @return the cliente
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * @param cliente the cliente to set
     */
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    /**
     * @return the importeBase
     */
    public double getImporteBase() {
        return importeBase;
    }

    /**
     * @param importeBase the importeBase to set
     */
    public void setImporteBase(double importeBase) {
        this.importeBase = importeBase;
    }

    /**
     * @return the cantidad
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad the cantidad to set
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    private String cliente;
    private double importeBase;
    private int cantidad;

    public PedidoCliente(String c, double i, int ca) {
        cliente = c;
        importeBase = i;
        cantidad = ca;
    }

    public double calculaTotal() {
        double iva = this.getImporteBase() * IVA;
        return this.getImporteBase() + iva;
    }
    public static final double IVA = 0.21;

    public void muestra() {
        System.out.println("Cliente: " + getCliente() + " Total: " + this.calculaTotal());
    }

}
