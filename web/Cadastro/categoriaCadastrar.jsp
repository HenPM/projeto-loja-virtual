<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Cadastros Categoria</h1>
    </div>
    

<form  name="categoriaCadastrar" action="CategoriaCadastrar"
       method="POST">
    <table align="center" border="0">
        <thead>
            <tr>
                <th colspan="2" align="center">Cadastro de Categoria</th>
            </tr>
            <tr>
                <th colspan="2" align="center">${mensagem}</th> 
            </tr>   
        </thead>
        <tbody>
            <tr><td></td>
                <td><input type="hidden" name="idcategoria" id="idcategoria" value="${categoria.idCategoria}" readonly="readonly"/></td> </tr>  
            <tr><td>Nome:</td>
                <td><input type="text" name="nomecategoria" id="nomecategoria" value="${categoria.nomeCategoria}" size="50" maxlength="30"/></td></tr> 
            
            <tr><td>Link Imagem:</td>
                <td><input type="text" name="imagemcategoria" id="imagemcategoria" value="${categoria.imagemCategoria}"size="120" maxlength="120"/></td></tr>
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
