<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Cadastros de Marca</h1>
    </div>
    

<form  name="marcaCadastrar" action="MarcaCadastrar"
       method="POST">
    <table align="center" border="0">
        <thead>
            <tr>
                <th colspan="2" align="center">Cadastro de Marca</th>
            </tr>
            <tr>
                <th colspan="2" align="center">${mensagem}</th> 
            </tr>   
        </thead>
        <tbody>
            <tr><td></td>
                <td><input type="hidden" name="idmarca" id="idmarca" value="${marca.id}" readonly="readonly"/></td> </tr>  
            <tr><td>Nome:</td>
                <td><input type="text" name="nomemarca" id="nomemarca" value="${marca.nome}" size="50" maxlength="30"/></td></tr> 
            
            <tr><td>Descrição:</td>
               <td><input type="text" name="descricao" id="descricao" value="${marca.descricao}"size="120" maxlength="120"/></td></tr>
            
            
            <tr><td>Sede:</td>
               <td><input type="text" name="sede" id="sede" value="${marca.sede}"size="120" maxlength="120"/></td></tr>
            
            
            <tr><td>Numero Representante:</td>
               <td><input type="text" name="numero" id="numero" value="${marca.numero}"size="120" maxlength="120"/></td></tr>
            
            
            <tr><td colspan="2" align="center">
                    <input type="submit" nome="cadastrar" id="cadastrar" value="Cadastrar"/>
                    <input type="reset" name="limpar" id="limpar" value="Limpar"/>
                    
                </td>
                
            </tr>
            <tr>
              
            </tr>
        </tbody>     
        
    </table>           
 </form>
<jsp:include page="footer.jsp"/>