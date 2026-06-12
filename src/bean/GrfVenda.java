/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

import java.util.Date;


/**
 *
 * @author u07084839178
 */

public class GrfVenda {

    private int GrfIdVenda;
    private int grfIdCliente;
    private Date grfDataVenda;
    private double grfValorTotal;
    private String grfFormaPagamento;
    private String grfStatus;

    public int getGrfIdVenda() {
        return GrfIdVenda;
    }

    public void setGrfIdVenda(int GrfIdVenda) {
        this.GrfIdVenda = GrfIdVenda;
    }

    public int getGrfIdCliente() {
        return grfIdCliente;
    }

    public void setGrfIdCliente(int grfIdCliente) {
        this.grfIdCliente = grfIdCliente;
    }

    public Date getGrfDataVenda() {
        return grfDataVenda;
    }

    public void setGrfDataVenda(Date grfDataVenda) {
        this.grfDataVenda = grfDataVenda;
    }

    public double getGrfValorTotal() {
        return grfValorTotal;
    }

    public void setGrfValorTotal(double grfValorTotal) {
        this.grfValorTotal = grfValorTotal;
    }

    public String getGrfFormaPagamento() {
        return grfFormaPagamento;
    }

    public void setGrfFormaPagamento(String grfFormaPagamento) {
        this.grfFormaPagamento = grfFormaPagamento;
    }

    public String getGrfStatus() {
        return grfStatus;
    }

    public void setGrfStatus(String grfStatus) {
        this.grfStatus = grfStatus;
    }
}