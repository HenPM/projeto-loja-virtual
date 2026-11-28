/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.cliente.controller;

import br.com.categoria.dao.ClienteDAO;
import br.com.categoria.dao.GenericDAO;
import br.com.categoria.model.Cliente;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author henri
 */
@WebServlet(name = "ClienteCadastrar", urlPatterns = {"/ClienteCadastrar"})
public class ClienteCadastrar extends HttpServlet {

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
       int idCliente = Integer.parseInt(request.getParameter("idcliente"));
       String nomeCliente = request.getParameter("nomecliente");
       String telCliente = request.getParameter("telcliente");
       String emailCliente = request.getParameter("emailcliente");
       String senhaCliente = request.getParameter("senhacliente");
       String mensagem = null;
       
       Cliente aCliente = new Cliente();
       aCliente.setIdCliente(idCliente);
       aCliente.setNomeCliente(nomeCliente);
       aCliente.setTelCliente(telCliente);
       aCliente.setEmailCliente(emailCliente);
       aCliente.setSenhaCliente(senhaCliente);
       try{
           GenericDAO Dao = new ClienteDAO();
           if(Dao.cadastrar(aCliente)){
               mensagem ="Cliente cadastrado com sucesso!";
           }else{
               mensagem="Problemas ao cadastrar Cliente. Verifique os dados informados e tente novamente";
       }
           request.setAttribute("mensagem", mensagem);
         RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
        dispatcher.forward(request, response);
    }catch(Exception ex){
           System.out.println("Problemas no Srvlet ao cadastrar Cliente!Erro" +ex.getMessage());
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
