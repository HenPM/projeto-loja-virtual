/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.Produto.controller;

import br.com.categoria.dao.GenericDAO;
import br.com.categoria.dao.ProdutoDAO;
import br.com.categoria.model.Categoria;
import br.com.categoria.model.Marca;
import br.com.categoria.model.Produto;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author henri
 */
@WebServlet(name = "ProdutoCadastrar", urlPatterns = {"/ProdutoCadastrar"})
public class ProdutoCadastrar extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        int idProduto = Integer.parseInt(request.getParameter("idproduto"));
        int idCategoria = Integer.parseInt(request.getParameter("idcategoria"));
        int idMarca = Integer.parseInt(request.getParameter("idmarca"));
        String nome = request.getParameter("nome");
        String image = request.getParameter("image");
        String descricao = request.getParameter("descricao");
        Double preco = Double.parseDouble(request.getParameter("preco"));
         String data = request.getParameter("datain");
         String unidade = request.getParameter("unidade");
         String situacao = request.getParameter("situacao");
        
        String mensagem = null;
        try{
        Produto oProduto = new Produto();
        oProduto.setId(idProduto);
        oProduto.setNome(nome);
         oProduto.setImagem(image);
        oProduto.setDescricao(descricao);
         oProduto.setPreco(preco);
         oProduto.setDataIn(data);
         oProduto.setUnidade(unidade);
         oProduto.setSituacao(situacao);
         oProduto.setCategoria(new Categoria (idCategoria,"",""));
         oProduto.setMarca( new Marca (idMarca,"","","",""));
        
       
        
            GenericDAO dao = new ProdutoDAO();
            if(dao.cadastrar(oProduto)){
                mensagem = "Produto cadastrado com sucesso";
            }else{
            mensagem ="Problemas no Servlet ao cadastrar Produto.Verifique os dados informados e tente novamente";         
            }
             request.setAttribute("mensagem", mensagem);
             response.sendRedirect("ProdutoListar");
        }catch(Exception ex){
            System.out.println("Problemas no Servlet ao cadastrar Cidade! Erro:" +ex.getMessage());
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
