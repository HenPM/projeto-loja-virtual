/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.dao;



import br.com.categoria.model.Marca;
import br.com.categoria.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author henri
 */
public class MarcaDAO implements GenericDAO {
    
      private Connection conexao;
   
    public MarcaDAO() throws Exception{
        conexao= SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
       Marca aMarca = (Marca) objeto;
       Boolean retorno=null;
       if(aMarca.getId()==0){
           retorno = this.inserir(aMarca);
           
       }else{
           retorno=this.alterar(aMarca);
       }
       return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Marca aMarca = (Marca) objeto;
         PreparedStatement stmt = null;
         String sql = "insert into marca(nome,descricao,sede,numerorepre) values(?,?,?,?)";
         
         try{
             stmt = conexao.prepareStatement(sql);
             stmt.setString(1, aMarca.getNome());
             stmt.setString(2, aMarca.getDescricao());           
             stmt.setString(3, aMarca.getSede());
             stmt.setString(4, aMarca.getNumero());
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
         Marca aMarca = (Marca) objeto;
     PreparedStatement stmt = null;
     String sql = "update marca set nome=?, descricao=?, sede=?, numerorepre=? where idmarca=?";
     try{
        stmt = conexao.prepareStatement(sql);
        stmt.setString(1, aMarca.getNome());
        stmt.setString(2, aMarca.getDescricao());
        stmt.setString(3, aMarca.getSede());
        stmt.setString(4, aMarca.getNumero());
        stmt.setInt(5, aMarca.getId());
        stmt.execute();
        conexao.commit(); 
        return true;
    }catch(Exception ex){
        try{
            System.out.println("Problemas ao alterar a Marca! Erro" +ex.getMessage());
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
        int idMarca = numero;
    PreparedStatement  stmt=null;
    
    String sql ="delete from marca where idmarca=?";
    try{
        stmt= conexao.prepareStatement(sql);
        stmt.setInt(1, idMarca);
        stmt.execute();
        conexao.commit();
        return true;
    }catch(Exception ex){
        System.out.println("Poblems ao excluir a Marca! Erro:" +ex.getMessage());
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
        int idMarca = numero;
    PreparedStatement stmt = null;
    Marca aMarca = null;
    ResultSet rs=null;
    String sql ="select *from marca where idmarca=?";
    
    try{
        stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, idMarca);
        rs=stmt.executeQuery();
        while(rs.next()){
            aMarca = new Marca();
            aMarca.setId(rs.getInt("idmarca"));
            aMarca.setNome(rs.getString("nome"));
            aMarca.setDescricao(rs.getString("descricao"));
            aMarca.setSede(rs.getString("sede"));
            aMarca.setNumero(rs.getString("numerorepre"));
        }
        return aMarca;
    }catch(Exception ex){
        System.out.println("Problemas ao carregar Marca! Erro" +ex.getMessage());
        ex.printStackTrace();
        return false;
    }
    }

    @Override
    public List<Object> listar() {
          List<Object> resultado = new ArrayList<>();
       PreparedStatement stmt = null;
       ResultSet rs =null;
       String sql ="Select *from marca order by idmarca";
       try{
           stmt=conexao.prepareStatement(sql);
           rs=stmt.executeQuery();
           while(rs.next()){
               Marca aMarca = new Marca();
               aMarca.setId(rs.getInt("idmarca"));
               aMarca.setNome(rs.getString("nome"));
               aMarca.setDescricao(rs.getString("descricao"));
               aMarca.setSede(rs.getString("sede"));
               aMarca.setNumero(rs.getString("numerorepre"));
               resultado.add(aMarca);
       }
    }catch(SQLException ex){
           System.out.println("Problemas ao Listar Marca! Erro:" +ex.getMessage());
           
    }
    return resultado;
    }
    
}
