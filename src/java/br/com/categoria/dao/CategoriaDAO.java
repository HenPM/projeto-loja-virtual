/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.dao;

import br.com.categoria.model.Categoria;
import java.util.List;
import java.sql.Connection;
import br.com.categoria.utils.SingleConnection;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author henri
 */
public class CategoriaDAO implements GenericDAO {

    private Connection conexao;
    
    public CategoriaDAO() throws Exception{
        conexao= SingleConnection.getConnection();
    }
    
    @Override
    public Boolean cadastrar(Object objeto) {
       Categoria aCategoria = (Categoria) objeto;
       Boolean retorno=null;
       if(aCategoria.getIdCategoria()==0){
           retorno = this.inserir(aCategoria);
           
       }else{
           retorno=this.alterar(aCategoria);
       }
       return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
         Categoria aCategoria = (Categoria) objeto;
         PreparedStatement stmt = null;
         String sql = "insert into categoria(nomecategoria, imagem) values(?,?)";
         
         try{
             stmt = conexao.prepareStatement(sql);
             stmt.setString(1, aCategoria.getNomeCategoria());
             stmt.setString(2, aCategoria.getImagemCategoria());
             stmt.execute();
             conexao.commit();
             return true;
         }catch(Exception ex){
            try{
                 System.out.println("Problemas ao cadastrar Categoria! Erro" +ex.getMessage());
             ex.printStackTrace();
             conexao.rollback();
            }catch(SQLException e){
                System.out.println("Erro" +e.getMessage());
                e.printStackTrace();
            }
             return false;
      }
         
         
         
    }

    @Override
    public Boolean alterar(Object objeto) {
     Categoria aCategoria = (Categoria) objeto;
     PreparedStatement stmt = null;
     String sql = "update categoria set nomecategoria=?, imagem=? where idcategoria=?";
     try{
        stmt = conexao.prepareStatement(sql);
        stmt.setString(1, aCategoria.getNomeCategoria());
        stmt.setString(2, aCategoria.getImagemCategoria());
        stmt.setInt(3, aCategoria.getIdCategoria());
        stmt.execute();
        conexao.commit(); 
        return true;
    }catch(Exception ex){
        try{
            System.out.println("Problemas ao alterar a Categoria! Erro" +ex.getMessage());
            ex.printStackTrace();
            conexao.rollback();
        }catch(SQLException e){
            System.out.println("Erro:" +e.getMessage());
            e.printStackTrace();
        }
        return false;
        }
    }

    @Override
    public Boolean excluir(int numero) {
    int idCategoria = numero;
    PreparedStatement  stmt=null;
    
    String sql ="delete from categoria where idcategoria=?";
    try{
        stmt= conexao.prepareStatement(sql);
        stmt.setInt(1, idCategoria);
        stmt.execute();
        conexao.commit();
        return true;
    }catch(Exception ex){
        System.out.println("Poblems ao excluir a Categoria! Erro:" +ex.getMessage());
        try{
            conexao.rollback();
        }catch(SQLException e){
            System.out.println("Erro rolback" +e.getMessage());
            e.printStackTrace();
            
    }
        return false;
    }
   }

    @Override
    public Object carregar(int numero) {
    int idCategoria = numero;
    PreparedStatement stmt = null;
    Categoria aCategoria = null;
    ResultSet rs=null;
    String sql ="select *from categoria where idcategoria=?";
    
    try{
        stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, idCategoria);
        rs=stmt.executeQuery();
        while(rs.next()){
            aCategoria = new Categoria();
            aCategoria.setIdCategoria(rs.getInt("idCategoria"));
            aCategoria.setNomeCategoria(rs.getString("nomecategoria"));
            aCategoria.setImagemCategoria(rs.getString("imagem"));    
        }
        return aCategoria;
    }catch(Exception ex){
        System.out.println("Problemas ao carregar Categoria! Erro" +ex.getMessage());
        ex.printStackTrace();
    }
    
    return false;
    }

    @Override
    public List<Object> listar() {
       List<Object> resultado = new ArrayList<>();
       PreparedStatement stmt = null;
       ResultSet rs =null;
       String sql ="Select *from categoria order by idCategoria";
       try{
           stmt=conexao.prepareStatement(sql);
           rs=stmt.executeQuery();
           while(rs.next()){
               Categoria aCategoria = new Categoria();
               aCategoria.setIdCategoria(rs.getInt("idCategoria"));
               aCategoria.setNomeCategoria(rs.getString("nomecategoria"));
               aCategoria.setImagemCategoria(rs.getString("imagem"));
               resultado.add(aCategoria);
       }
    }catch(SQLException ex){
           System.out.println("Problemas ao Listar Categoria! Erro:" +ex.getMessage());
           
    }
    return resultado;
        
    }
}
