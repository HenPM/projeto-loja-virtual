/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.Endereco.controller;

import br.com.categoria.dao.EnderecoDAO;
import br.com.categoria.dao.GenericDAO;
import br.com.categoria.model.Cliente;

import br.com.categoria.model.Endereco;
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
@WebServlet(name = "EnderecoCadastrar", urlPatterns = {"/EnderecoCadastrar"})
public class EnderecoCadastrar extends HttpServlet {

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
        int idEndereco = Integer.parseInt(request.getParameter("idendereco"));
         int idCliente = Integer.parseInt(request.getParameter("idcliente"));
        String nomeRua = request.getParameter("nomerua");
        String Lougradouro = request.getParameter("lougradouro");
         String Numero = request.getParameter("numero");
          String Bairro = request.getParameter("bairro");
           String Estado = request.getParameter("estado");
            String Cidade = request.getParameter("cidade");
        String mensagem = null;
        try{
        Endereco oEndereco = new Endereco();
        oEndereco.setIdEndereco(idEndereco);
        oEndereco.setNomeRua(nomeRua);
        oEndereco.setLougradouro(Lougradouro);
        oEndereco.setNumero(Numero);
        oEndereco.setBairro(Bairro);
        oEndereco.setEstado(Estado);
        oEndereco.setCidade(Cidade);
       oEndereco.setCliente(new Cliente(idCliente,"","","",""));
        
            GenericDAO dao = new EnderecoDAO();
            if(dao.cadastrar(oEndereco)){
                mensagem = "Endereco cadastrado com sucesso";
            }else{
            mensagem ="Problemas no Servlet ao cadastrar Endereco.Verifique os dados informados e tente novamente";         
            }
             request.setAttribute("mensagem", mensagem);
             response.sendRedirect("EnderecoListar");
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
