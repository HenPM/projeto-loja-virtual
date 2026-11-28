/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.dao;

import br.com.categoria.model.Categoria;
import br.com.categoria.model.Cliente;
import br.com.categoria.model.Endereco;
import br.com.categoria.model.Marca;
import br.com.categoria.model.Produto;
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
public class ProdutoDAO implements GenericDAO {
    
     private Connection conexao;
   
    public ProdutoDAO() throws Exception{
        conexao= SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
     Produto oProduto = (Produto) objeto;
     Boolean retorno = null;
     if(oProduto.getId()==0){
         retorno = this.inserir(oProduto);
     }else{
         retorno = this.alterar(oProduto);
     }
     return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
         Produto oProduto = (Produto) objeto;
    PreparedStatement stmt = null;
    String sql = "insert into produto(nomeprodu,imagem,descricao,preco,dataIn,unidade,situacao,idcategoria,idmarca) values(?,?,?,?,?,?,?,?,?)";
   try{
       stmt = conexao.prepareStatement(sql);
       stmt.setString(1,oProduto.getNome());
       stmt.setString(2,oProduto.getImagem());
       stmt.setString(3,oProduto.getDescricao());
       stmt.setDouble(4,oProduto.getPreco());
       stmt.setString(5,oProduto.getDataIn());
       stmt.setString(6,oProduto.getUnidade());
       stmt.setString(7, oProduto.getSituacao());
       stmt.setInt(8,oProduto.getCategoria().getIdCategoria());
       stmt.setInt(9,oProduto.getMarca().getId());
       stmt.execute();
       conexao.commit();
       return true;
   }catch(Exception ex){
       try{
           System.out.println("Problemas ao cadasstrar a Produto!" +ex.getMessage());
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
          Produto oProduto = (Produto) objeto;
      PreparedStatement stmt = null;
      String sql = "update produto set nomeprodu=?,imagem=?,descricao=?,preco=?,dataIn=?,unidade=?,situacao=?,idcategoria=?,idmarca=? where idproduto=?";
      
      try{
          stmt = conexao.prepareStatement(sql);
          stmt.setString(1,oProduto.getNome());
          stmt.setString(2,oProduto.getImagem());
          stmt.setString(3, oProduto.getDescricao());
          stmt.setDouble(4, oProduto.getPreco());
          stmt.setString(5, oProduto.getDataIn());
          stmt.setString(6, oProduto.getUnidade());
          stmt.setString(7, oProduto.getSituacao());
          stmt.setInt(8,oProduto.getCategoria().getIdCategoria());
          stmt.setInt(9, oProduto.getMarca().getId());
          stmt.setInt(10, oProduto.getId());
          stmt.execute();
          conexao.commit();
          return true;
      }catch(Exception ex){
          try{
              System.out.println("Problemas ao alter o Produto! Erro:" +ex.getMessage());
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
        int idProduto = numero;
           PreparedStatement stmt = null;
           String sql = "update produto set situacao=? where idproduto=?";
           try{
               Produto oProduto = (Produto) this.carregar(idProduto);
               stmt=conexao.prepareStatement(sql);
               if(oProduto.getSituacao().equals("A"))
                   stmt.setString(1,"I");
               else stmt.setString(1,"A");
               stmt.setInt(2, idProduto);
               stmt.execute();
               conexao.commit();
               return true;
           }catch(Exception ex){
               System.out.println("Poblemsa ao excluir a Produto! Erro" +ex.getMessage());
               try{
                   conexao.rollback();
               }catch(SQLException e){
                   System.out.println("Erro rolback"+e.getMessage());
                   e.printStackTrace();
               }
           }
           return false;
    }

    @Override
    public Object carregar(int numero) {
        int idProduto = numero;
        PreparedStatement stmt = null;
        ResultSet rs= null;
        Produto oProduto = null;
        String sql= "select *from produto where idproduto=?";
        
        try{
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, idProduto);
            rs= stmt.executeQuery();
            while(rs.next()){
                oProduto = new Produto();
                oProduto.setId(rs.getInt("idproduto"));
                oProduto.setNome(rs.getString("nomeprodu"));
                oProduto.setImagem(rs.getString("imagem"));
                oProduto.setDescricao(rs.getString("descricao"));
                oProduto.setPreco(rs.getDouble("preco"));
                oProduto.setDataIn(rs.getString("dataIn"));
                oProduto.setUnidade(rs.getString("unidade"));
                oProduto.setSituacao(rs.getString("situacao"));
                
                CategoriaDAO aCategoriaDAO = new CategoriaDAO();
                oProduto.setCategoria((Categoria) aCategoriaDAO.carregar(rs.getInt("idcategoria")));
                MarcaDAO oMarcaDAO = new MarcaDAO();
                oProduto.setMarca((Marca) oMarcaDAO.carregar(rs.getInt("idmarca")));
                
            }
            return oProduto;
            }catch(Exception ex){
                    System.out.println("Problemas ao Produto! Erro" +ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Object> listar() {
     List<Object> resultado =new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        String sql = "Select *from produto order by idProduto";
        try{
            stmt = conexao.prepareStatement(sql);
            rs=stmt.executeQuery();
            while(rs.next()){
                Produto oProduto = new Produto();
                oProduto.setId(rs.getInt("idProduto"));
                oProduto.setNome(rs.getString("nomeprodu"));
                oProduto.setImagem(rs.getString("imagem"));
                oProduto.setDescricao(rs.getString("descricao"));
                oProduto.setPreco(rs.getDouble("preco"));
                oProduto.setDataIn(rs.getString("dataIn"));
                oProduto.setUnidade(rs.getString("unidade"));
                oProduto.setSituacao(rs.getString("situacao"));
               
                 
                CategoriaDAO oCategoriaDAO = null;
                MarcaDAO oMarcaDAO = null;
                try{
                    oCategoriaDAO = new CategoriaDAO();
                     oMarcaDAO = new MarcaDAO();
                }catch(Exception ex){
                    System.out.println("Erro buscar categoria fk "+ex.getLocalizedMessage());
                    ex.printStackTrace();
                    
                }
                oProduto.setCategoria((Categoria) oCategoriaDAO.carregar(rs.getInt("idcategoria")));
                
                 oProduto.setMarca((Marca) oMarcaDAO.carregar(rs.getInt("idmarca")));
                resultado.add(oProduto);
                
               
            }
        } catch (SQLException ex) {
              System.out.println("Problemas ao listar produto! Erro" +ex.getMessage());
              ex.printStackTrace();
        } 
    return resultado;
   }
    
    
}
