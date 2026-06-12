/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

import java.util.Date;

/**
 *
 * 
 */
public class GrfCompra {
    private int GrfIdCompra;
    private Date grfData_compra;
    private int grfCliente;
    private double grfTotal;
    private int grfUsuario;

    public int getGrfIdCompra() {
        return GrfIdCompra;
    }

    public void setGrfIdCompra(int grfIdCompra) {
        this.GrfIdCompra = GrfIdCompra;
    }

    public Date getGrfData_compra() {
        return grfData_compra;
    }

    public void setGrfData_compra(Date grfData_compra) {
        this.grfData_compra = grfData_compra;
    }

    public int getGrfCliente() {
        return grfCliente;
    }

    public void setGrfCliente(int grfCliente) {
        this.grfCliente = grfCliente;
    }

    public double getGrfTotal() {
        return grfTotal;
    }

    public void setGrftotal(double grfTotal) {
        this.grfTotal = grfTotal;
    }

    public int getGrfUsuario() {
        return grfUsuario;
    }

    public void setGrfUsuario(int grfUsuario) {
        this.grfUsuario = grfUsuario;
    }

    public Object getGrfDataCompra() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

  
    
}
