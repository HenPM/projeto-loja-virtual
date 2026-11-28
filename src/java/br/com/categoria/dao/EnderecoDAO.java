/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.dao;

import br.com.categoria.model.Cliente;
import br.com.categoria.model.Endereco;
import br.com.categoria.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author henri
 */
public class EnderecoDAO implements GenericDAO{

     private Connection conexao;
   
    public EnderecoDAO() throws Exception{
        conexao= SingleConnection.getConnection();
    }
    @Override
    public Boolean cadastrar(Object objeto) {
      Endereco oEndereco = (Endereco) objeto;
     Boolean retorno = null;
     if(oEndereco.getIdEndereco()==0){
         retorno = this.inserir(oEndereco);
     }else{
         retorno = this.alterar(oEndereco);
     }
     return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
    Endereco oEndereco = (Endereco) objeto;
    PreparedStatement stmt = null;
    String sql = "insert into endereco (nomerua,lougradouro,numero,bairro,cidade,estado,idcliente)values(?,?,?,?,?,?,?)";
   try{
       stmt = conexao.prepareStatement(sql);
       stmt.setString(1,oEndereco.getNomeRua());
       stmt.setString(2,oEndereco.getLougradouro());
       stmt.setString(3,oEndereco.getNumero());
       stmt.setString(4,oEndereco.getBairro());
        stmt.setString(5,oEndereco.getEstado());
         stmt.setString(6,oEndereco.getBairro());
       stmt.setInt(7,oEndereco.getCliente().getIdCliente());
       stmt.execute();
       conexao.commit();
       return true;
   }catch(Exception ex){
       try{
           System.out.println("Problemas ao cadasstrar a Cidade!" +ex.getMessage());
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
     Endereco oEndereco = (Endereco) objeto;
      PreparedStatement stmt = null;
      String sql = "update endereco set nomerua=?,lougradouro=?,numero=?,bairro=?,cidade=?,estado=?,idcliente=? where idendereco=?";
      
      try{
          stmt = conexao.prepareStatement(sql);
         stmt.setString(1,oEndereco.getNomeRua());
       stmt.setString(2,oEndereco.getLougradouro());
       stmt.setString(3,oEndereco.getNumero());
       stmt.setString(4,oEndereco.getBairro());
       stmt.setString(5,oEndereco.getCidade());
       stmt.setString(6,oEndereco.getEstado());
       stmt.setInt(7,oEndereco.getCliente().getIdCliente());
       stmt.setInt(8,oEndereco.getIdEndereco());
          stmt.execute();
          conexao.commit();
          return true;
      }catch(Exception ex){
          try{
              System.out.println("Problemas ao alter o Enderec! Erro:" +ex.getMessage());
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
       int idEndereco = numero;
      PreparedStatement stmt =null;
      
      String sql ="delete from endereco where idendereco=?";
      try{
          stmt =conexao.prepareStatement(sql);
          stmt.setInt(1, idEndereco);
          stmt.execute();
          conexao.commit();
          return true;
      }catch(Exception ex){
          System.out.println("Problemas ao excluir a Endereço! Erro:" +ex.getMessage());
          try{
              conexao.rollback();
          }catch(SQLException e){
              System.out.println("Erro rolback" +e.getMessage());
          }
          return false;
      }
    }

    @Override
    public Object carregar(int numero) {
       int idEndereco = numero;
        PreparedStatement stmt = null;
        ResultSet rs= null;
        Endereco oEndereco = null;
        String sql= "select *from endereco where idEndereco=?";
        
        try{
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1,idEndereco);
            rs= stmt.executeQuery();
            while(rs.next()){
                oEndereco = new Endereco();
                 oEndereco.setIdEndereco(rs.getInt("idEndereco"));
                oEndereco.setNomeRua(rs.getString("nomerua"));
                oEndereco.setLougradouro(rs.getString("lougradouro"));
                oEndereco.setNumero(rs.getString("numero"));
                oEndereco.setBairro(rs.getString("bairro"));
                oEndereco.setCep(rs.getString("cep"));
                oEndereco.setCidade(rs.getString("cidade"));
                oEndereco.setEstado(rs.getString("estado"));
               
                
                ClienteDAO oClienteDAO = null;
                try{
                    oClienteDAO = new ClienteDAO();
                }catch(Exception ex){
                    System.out.println("Problemas em carregar Cliente!" +ex.getMessage());
                    ex.printStackTrace();
                }
                oEndereco.setCliente((Cliente) oClienteDAO.carregar(rs.getInt("idcliente")));
            }
           return oEndereco;
        }catch(Exception ex){
            System.out.println("Problemas ao carregar Endereço!Erro" +ex.getMessage());
        return false;
        }
        
                
    }

    @Override
    public List<Object> listar() {
       List<Object> resultado =new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        String sql = "Select *from endereco order by idEndereco";
        try{
            stmt = conexao.prepareStatement(sql);
            rs=stmt.executeQuery();
            while(rs.next()){
                Endereco oEndereco = new Endereco();
                oEndereco.setIdEndereco(rs.getInt("idEndereco"));
                oEndereco.setNomeRua(rs.getString("nomerua"));
                oEndereco.setLougradouro(rs.getString("lougradouro"));
                oEndereco.setNumero(rs.getString("numero"));
                oEndereco.setBairro(rs.getString("bairro"));
                oEndereco.setCep(rs.getString("cep"));
                oEndereco.setCidade(rs.getString("cidade"));
                oEndereco.setEstado(rs.getString("estado"));
                oEndereco.setTipoLougradouro(rs.getString("tipolougradouro"));
                oEndereco.setLocalizacaoGps(rs.getString("localizacaogps"));
                 
                ClienteDAO oClienteDAO = null;
                try{
                    oClienteDAO = new ClienteDAO();
                }catch(Exception ex){
                    System.out.println("Erro buscar cliente "+ex.getLocalizedMessage());
                    ex.printStackTrace();
                    
                }
                oEndereco.setCliente((Cliente) oClienteDAO.carregar(rs.getInt("idcliente")));
                resultado.add(oEndereco);
            }
        } catch (SQLException ex) {
              System.out.println("Problemas ao listar cliente! Erro" +ex.getMessage());
              ex.printStackTrace();
        } 
    return resultado;
   }
}