/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.categoria.controller;

import br.com.categoria.dao.CategoriaDAO;
import br.com.categoria.dao.GenericDAO;
import br.com.categoria.model.Categoria;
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
@WebServlet(name = "CategoriaCadastrar", urlPatterns = {"/CategoriaCadastrar"})
public class CategoriaCadastrar extends HttpServlet {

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
       int idCategoria = Integer.parseInt(request.getParameter("idcategoria"));
       String nomeCategoria = request.getParameter("nomecategoria");
       String imagemCategoria = request.getParameter("imagemcategoria");
       String mensagem = null;
       
       Categoria aCategoria = new Categoria();
       aCategoria.setIdCategoria(idCategoria);
       aCategoria.setNomeCategoria(nomeCategoria);
       aCategoria.setImagemCategoria(imagemCategoria);
       try{
           GenericDAO dao = new CategoriaDAO();
           if(dao.cadastrar(aCategoria)){
               mensagem ="Categoria cadastrada com sucesso";
           }else{
               mensagem="Problemas ao cadastrar Categoria.Verifique os dados informados e tente novamente";
       }
           request.setAttribute("mensagem", mensagem);
           response.sendRedirect("CategoriaListar");
    }catch(Exception ex){
           System.out.println("Problemas no Srvlet ao cadastrar Categoria!Erro" +ex.getMessage());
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
