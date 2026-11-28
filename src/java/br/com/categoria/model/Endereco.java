/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.model;

/**
 *
 * @author henri
 */
public class Endereco {
    
private int idEndereco ;
 private String nomeRua ;
private String lougradouro; 
private String numero ;
private String bairro;
private String cep ;
private String cidade; 
private String estado ;
private String tipoLougradouro ;
private String localizacaoGps ;
 private Cliente cliente;

    public Endereco(int idEndereco, String nomeRua, String lougradouro, String numero, String bairro, String cep, String cidade, String estado, String tipoLougradouro, String localizacaoGps, Cliente cliente) {
        this.idEndereco = idEndereco;
        this.nomeRua = nomeRua;
        this.lougradouro = lougradouro;
        this.numero = numero;
        this.bairro = bairro;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
        this.tipoLougradouro = tipoLougradouro;
        this.localizacaoGps = localizacaoGps;
        this.cliente = cliente;
    }
 
 

    public Endereco() {
        this.idEndereco = 0;
        this.nomeRua = "";
        this.lougradouro = "";
        this.numero = "";
        this.bairro = "";
        this.cep = "";
        this.cidade = "";
        this.estado = "";
        this.tipoLougradouro = "";
        this.localizacaoGps = "";
        this.cliente = new Cliente();
    }

    public int getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(int idEndereco) {
        this.idEndereco = idEndereco;
    }

    public String getNomeRua() {
        return nomeRua;
    }

    public void setNomeRua(String nomeRua) {
        this.nomeRua = nomeRua;
    }

    public String getLougradouro() {
        return lougradouro;
    }

    public void setLougradouro(String lougradouro) {
        this.lougradouro = lougradouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoLougradouro() {
        return tipoLougradouro;
    }

    public void setTipoLougradouro(String tipoLougradouro) {
        this.tipoLougradouro = tipoLougradouro;
    }

    public String getLocalizacaoGps() {
        return localizacaoGps;
    }

    public void setLocalizacaoGps(String localizacaoGps) {
        this.localizacaoGps = localizacaoGps;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
 
    
 
}
