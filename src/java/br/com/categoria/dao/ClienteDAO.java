
package br.com.categoria.dao;


import br.com.categoria.model.Cliente;
import java.util.List;
import java.sql.Connection;
import br.com.categoria.utils.SingleConnection;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO implements GenericDAO{
    
    private Connection conexao;
   
    public ClienteDAO() throws Exception{
        conexao= SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
       Cliente aCliente = (Cliente) objeto;
       Boolean retorno=null;
       if(aCliente.getIdCliente()==0){
           retorno = this.inserir(aCliente);
           
       }else{
           retorno=this.alterar(aCliente);
       }
       return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Cliente aCliente = (Cliente) objeto;
         PreparedStatement stmt = null;
         String sql = "insert into cliente(nomeCliente, telCliente, emailCliente, senhaCliente)values(?,?,?,?)";
         
         try{
             stmt = conexao.prepareStatement(sql);
             stmt.setString(1, aCliente.getNomeCliente());
             stmt.setString(2, aCliente.getTelCliente());
             stmt.setString(3, aCliente.getEmailCliente());
             stmt.setString(4, aCliente.getSenhaCliente());
             stmt.execute();
             conexao.commit();
             return true;
         }catch(Exception ex){
            try{
                 System.out.println("Problemas ao cadastrar Cliente! Erro" +ex.getMessage());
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
       Cliente aCliente = (Cliente) objeto;
     PreparedStatement stmt = null;
     String sql = "update cliente set nomeCliente=?, telCliente=?, emailCliente=?, senhaCliente=? where idCliente=?";
     try{
        stmt = conexao.prepareStatement(sql);
        stmt.setString(1, aCliente.getNomeCliente());
        stmt.setString(2, aCliente.getTelCliente());
        stmt.setString(3, aCliente.getEmailCliente());
        stmt.setString(4, aCliente.getSenhaCliente());
        stmt.setInt(5, aCliente.getIdCliente());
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
         int idCliente = numero;
    PreparedStatement  stmt=null;
    
    String sql ="delete from cliente where idCliente=?";
    try{
        stmt= conexao.prepareStatement(sql);
        stmt.setInt(1, idCliente);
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
     int idcliente = numero;
    PreparedStatement stmt = null;
    Cliente aCliente = null;
    ResultSet rs=null;
    String sql ="select *from cliente where idCliente=?";
    
    try{
        stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, idcliente);
        rs=stmt.executeQuery();
        while(rs.next()){
            aCliente = new Cliente();
            aCliente.setIdCliente(rs.getInt("idCliente"));
            aCliente.setNomeCliente(rs.getString("nomeCliente"));
            aCliente.setTelCliente(rs.getString("telcliente"));
            aCliente.setEmailCliente(rs.getString("emailcliente")); 
            aCliente.setSenhaCliente(rs.getString("senhacliente"));
        }
        return aCliente;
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
       String sql ="Select *from cliente order by idCliente";
       try{
           stmt=conexao.prepareStatement(sql);
           rs=stmt.executeQuery();
           while(rs.next()){
               Cliente aCliente = new Cliente();
               aCliente.setIdCliente(rs.getInt("idCliente"));
               aCliente.setNomeCliente(rs.getString("nomeCliente"));
               aCliente.setEmailCliente(rs.getString("emailCliente"));
               aCliente.setTelCliente(rs.getString("telCliente"));
               aCliente.setSenhaCliente(rs.getString("senhaCliente"));
               resultado.add(aCliente);
       }
    }catch(SQLException ex){
           System.out.println("Problemas ao Listar Cliente! Erro:" +ex.getMessage());
           
    }
    return resultado;
    }
    }
    
   

