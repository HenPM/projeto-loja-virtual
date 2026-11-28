<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Cadastrar Produto</h1>
    </div>
    

<form  name="produtocadastar" action="ProdutoCadastrar"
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
                <td><input type="hidden" name="idproduto" id="idproduto" value="${produto.id}" readonly="readonly"/></td> </tr>  
            <tr><td>Nome Produto:</td>
                <td><input type="text" name="nome" id="nome" value="${produto.nome}" size="50" maxlength="30"/></td></tr> 
            
              <td>Categoria:</td>
                <td>
                    <select name="idcategoria" id="idcategoria">
                        <option value="">Selecione</option>  
                        <c:forEach var="categoria" items="${categoria}">
                            <option value="${categoria.idCategoria}"
                                    ${produto.categoria.idCategoria == categoria.idCategoria ? "selected" : ""}>
                            ${categoria.nomeCategoria}
                            </option>
                        </c:forEach> 
            
            <tr><td>Link Imagem:</td>
                <td><input type="text" name="image" id="image" value="${produto.imagem}"size="120" maxlength="600"/></td></tr>
            
            <tr><td>descrição:</td>
                <td><input type="text" name="descricao" id="descricao" value="${produto.descricao}"size="120" maxlength="120"/></td></tr>
            
            <tr><td>Preço:</td>
                <td><input type="text" name="preco" id="preco" value="${produto.preco}"size="120" maxlength="120"/></td></tr>
            
             <td>Marca:</td>
                <td>
                    <select name="idmarca" id="idmarca">
                        <option value="">Selecione</option>  
                        <c:forEach var="marca" items="${marca}">
                            <option value="${marca.id}"
                                    ${produto.marca.id == marca.id ? "selected" : ""}>
                            ${marca.nome}
                            </option>
                        </c:forEach> 
                         
             <tr><td>Data de Inserção</td>
              <td><input type="text" name="datain" id="datain" value="${produto.dataIn}"size="120" maxlength="120"/></td></tr>
             
             
             <tr><td>Unidades</td>
                <td><input type="text" name="unidade" id="unidade" value="${produto.unidade}"size="120" maxlength="120"/></td></tr>
            
            <tr><td>
                    <input type="hidden" name="situacao" id="situacao" value="${produto.situacao}" readonly="readonly"/>
                </td></tr>
            
            
            
            <tr><td colspan="2" align="center">
                    <input type="submit" nome="cadastrar" id="cadastrar" value="Cadastrar"/>
                    <input type="reset" name="limpar" id="limpar" value="Limpar"/>
                    
                </td>
                
            </tr>
            <tr>
                <td align="center" colspan="2" ><h5><a href="/menu.jsp">Voltar á Pagina Inicial</a></h5></td>
            </tr>
        </tbody>     
        
    </table>           
 </form>
<jsp:include page="footer.jsp"/>
