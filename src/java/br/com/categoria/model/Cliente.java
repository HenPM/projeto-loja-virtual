/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.model;

/**
 *
 * @author henri
 */
public class Cliente {
    private int idCliente;
    private String nomeCliente;
    private String telCliente;
    private String emailCliente;
    private String senhaCliente; 

   

    public Cliente(int idCliente, String nomeCliente, String telCliente, String emailCliente, String senhaCliente) {
        this.idCliente = idCliente;
        this.nomeCliente = nomeCliente;
        this.telCliente = telCliente;
        this.emailCliente = emailCliente;
        this.senhaCliente = senhaCliente;
    }
    
     public Cliente() {
        this.idCliente = 0;
        this.nomeCliente = "";
        this.telCliente = "";
        this.emailCliente = "";
        this.senhaCliente = "";
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getTelCliente() {
        return telCliente;
    }

    public void setTelCliente(String telCliente) {
        this.telCliente = telCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getSenhaCliente() {
        return senhaCliente;
    }

    public void setSenhaCliente(String senhaCliente) {
        this.senhaCliente = senhaCliente;
    }
    
    
}
