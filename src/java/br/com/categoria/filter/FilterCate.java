/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.categoria.filter;

import br.com.categoria.utils.SingleConnection;
import java.io.IOException;
import java.sql.Connection;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import java.sql.SQLException;
import javax.servlet.DispatcherType;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.glassfish.soteria.Utils;

/**
 *
 * @author henri
 */
@WebFilter( urlPatterns = "/*", dispatcherTypes = {DispatcherType.REQUEST, DispatcherType.FORWARD})
public class FilterCate implements Filter {
    private static Connection conexao;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
     conexao = SingleConnection.getConnection();
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
     try {
            HttpServletRequest req = (HttpServletRequest) request;
            HttpServletResponse res = (HttpServletResponse) response;
            HttpSession session = req.getSession();
            String usuarioLogado = (String) session.getAttribute("usuario");
             String urlParaAutenticar = req.getServletPath();

            if(usuarioLogado!=null && !usuarioLogado.isEmpty()){
                chain.doFilter(request, response);
            }
          

            // Se a requisição for para um arquivo estático, deixa passar SEM interferência
          

            // Se o usuário não estiver logado e a URL não for a de login, redireciona
            if (usuarioLogado == null){
                if(!urlParaAutenticar.equalsIgnoreCase("/LoginSistema") && !urlParaAutenticar.equalsIgnoreCase("/login.jsp")  ) {
                req.setAttribute("msg", "Por favor, realize o login!");
                req.getRequestDispatcher("/login.jsp?url="+urlParaAutenticar).forward(request, response);
                return;
            }else{
                     chain.doFilter(request, response);
                }
        }

            // Permite a requisição continuar normalmente
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    
       
    }

    @Override
    public void destroy() {
    try{
        conexao.close();
    }catch(SQLException ex){
        System.out.println("Erro" +ex.getMessage());
        ex.printStackTrace();
    }

    
    }
}
    

