/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.Login.dao;

import br.com.Login.model.modelLogin;
import br.com.categoria.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;


/**
 *
 * @author henri
 */
public class daoLoginRepository {

    private Connection conexao;
    public daoLoginRepository() {
        conexao = SingleConnection.getConnection();
    }
    
     
    
    public boolean ValidarAutenticacao(modelLogin modelLogin1) throws SQLException{
        
        String sql ="select * from cliente where emailCliente = ? and senhaCliente =?";
        
       PreparedStatement startment = conexao.prepareStatement(sql);
       startment.setString(1, modelLogin1.getLogin());
       startment.setString(2, modelLogin1.getSenha());
        ResultSet resutado = startment.executeQuery();
        
        while(resutado.next()){
            return true;
        }
       return false;
    }
    
}
