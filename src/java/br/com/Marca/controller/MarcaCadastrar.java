/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.Marca.controller;

import br.com.categoria.dao.GenericDAO;
import br.com.categoria.dao.MarcaDAO;
import br.com.categoria.model.Marca;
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
@WebServlet(name = "MarcaCadastrar", urlPatterns = {"/MarcaCadastrar"})
public class MarcaCadastrar extends HttpServlet {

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
       int idMarca = Integer.parseInt(request.getParameter("idmarca"));
       String NomeMarca = request.getParameter("nomemarca");
       String Descricao = request.getParameter("descricao");
       String Sede = request.getParameter("sede");
       String Numero = request.getParameter("numero");
       String mensagem = null;
       
       Marca aMarca = new Marca();
       aMarca.setId(idMarca);
       aMarca.setNome(NomeMarca);
       aMarca.setDescricao(Descricao);
       aMarca.setSede(Sede);
       aMarca.setNumero(Numero);
       try{
           GenericDAO dao = new MarcaDAO();
           if(dao.cadastrar(aMarca)){
               mensagem ="Categoria cadastrada com sucesso";
           }else{
               mensagem="Problemas ao cadastrar Marca.Verifique os dados informados e tente novamente";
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
