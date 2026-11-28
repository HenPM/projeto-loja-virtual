/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.model;

/**
 *
 * @author henri
 */
public class Produto {
    
    private int id;
    private String nome;
    private String imagem;
    private String descricao; 
    private double preco;
    private String dataIn; 
    private String unidade;
    private String situacao;
    private Categoria categoria;
    private Marca marca;

    public Produto() {
        this.id = 0;
        this.nome = "";
        this.imagem = "";
        this.descricao = "";
        this.preco = 0;
        this.dataIn = "";
        this.unidade = "";
        this.situacao ="";
        this.categoria = new Categoria();
        this.marca = new Marca();
        
    }

    public Produto(int id, String nome, String imagem, String descricao, double preco, String dataIn, String unidade, String situacao, Categoria categoria, Marca marca) {
        this.id = id;
        this.nome = nome;
        this.imagem = imagem;
        this.descricao = descricao;
        this.preco = preco;
        this.dataIn = dataIn;
        this.unidade = unidade;
        this.situacao= situacao;
        this.categoria = categoria;
        this.marca = marca;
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

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getDataIn() {
        return dataIn;
    }

    public void setDataIn(String dataIn) {
        this.dataIn = dataIn;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }
    
      public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    
    
            
    
}
