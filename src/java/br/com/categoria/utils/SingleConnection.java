/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingleConnection {
    private static Connection conexao = null;
    private static String servidor = "jdbc:postgresql://localhost:5432/PjCate?autoReconnet=true";
    private static String usuario ="postgres";
    private static String senha ="fen#20";
    
    static{
        try{
            conectar();
        }catch(Exception ex){
            System.out.println("Errro ao conectar ao banco de dados");
            ex.printStackTrace();
    }
}
    public SingleConnection() throws Exception{
        conectar();
    }

    public static void conectar() throws Exception {
      try{
   if(conexao ==null){
       Class.forName("org.postgresql.Driver");
       conexao = DriverManager.getConnection(servidor, usuario, senha);
       conexao.setAutoCommit(false);
       
   }
      }catch(Exception ex){
          throw new Exception(ex.getMessage());
      }
      
     
      }
    
     public static Connection getConnection(){
          return conexao;
     }
    }

