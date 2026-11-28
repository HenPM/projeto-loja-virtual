/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.Login.Controller;

import br.com.Login.dao.daoLoginRepository;
import br.com.Login.model.modelLogin;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author henri
 */
@WebServlet( urlPatterns = {"/LoginSistema", "/Cadastro/LoginSistema"})
public class LoginSistema extends HttpServlet {

    private daoLoginRepository daoLoginRepository = new daoLoginRepository();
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
        response.setContentType("text/html;charset=UTF-8");
        try{
      String login = request.getParameter("email");
      String senha = request.getParameter("senha");
      String url = request.getParameter("url");
      
      if(login!=null && !login.isEmpty() && senha!=null && !senha.isEmpty()){
          
          modelLogin loginmodel = new modelLogin();
          loginmodel.setLogin(login);
          loginmodel.setSenha(senha);
          
          if(daoLoginRepository.ValidarAutenticacao(loginmodel)){
              request.getSession().setAttribute("usuario", loginmodel.getLogin());
              
              if(url==null || url.isEmpty()){
                 request.getRequestDispatcher("CategoriaListar").forward(request, response);
              }else if(url.equals("/Cadastro/ClienteListar.jsp")){
              
                  request.getRequestDispatcher("ClienteListar").forward(request, response);
              
              }else if(url.equals("/Cadastro/menu_inicial.jsp")){
                  request.getRequestDispatcher("CategoriaListar").forward(request, response);
              }else if(url.equals("/Cadastro/endereco.jsp")){
                  request.getRequestDispatcher("EnderecoListar").forward(request, response);
              }else if(url.equals("/Cadastro/marca.jsp")){
                  request.getRequestDispatcher("MarcaListar").forward(request, response);
              }else if(url.equals("/Cadastro/produto.jsp")){
                  request.getRequestDispatcher("ProdutoListar").forward(request, response);
              }else{
                   request.getRequestDispatcher("CategoriaListar").forward(request, response);
              }
              
          }
          
      }
        }catch(Exception e){
            e.printStackTrace();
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
        
        String acao = request.getParameter("acao");
        
        if(acao!=null && !acao.isEmpty() && acao.equalsIgnoreCase("logout") ) {
	 
	 request.getSession().invalidate(); // invalida a sessão
	 request.getRequestDispatcher("login.jsp").forward(request, response);
	 
 }else {
        processRequest(request, response);
        }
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
