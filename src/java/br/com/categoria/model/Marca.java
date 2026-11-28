/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.model;

/**
 *
 * @author henri
 */
public class Marca {
    
    private int id;
    private String nome;
    private String descricao;
    private String sede;
    private String numero;

    public Marca() {
        this.id = 0;
        this.nome = "";
        this.descricao = "";
        this.sede = "";
        this.numero = "";
    }

    public Marca(int id, String nome, String descricao, String sede, String numero) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
       
        this.sede = sede;
        this.numero = numero;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    
    

  

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    
    
}
