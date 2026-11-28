<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Cadastros</h1>
    </div>
    

<form  name="EnderecoCadastrar" action="EnderecoCadastrar"
       method="POST">
    <table align="center" border="0">
        <thead>
            <tr>
                <th colspan="2" align="center">Cadastro de Endereço</th>
            </tr>
            <tr>
                <th colspan="2" align="center">${mensagem}</th> 
            </tr>   
        </thead>
        <tbody>
            <tr><td>ID:</td>
                <td><input type="hidden" name="idendereco" id="idendereco" value="${endereco.idEndereco}" readonly="readonly"/></td> </tr>  
            
                <td>Nome:</td>
                <td>
                    <select name="idcliente" id="idcliente">
                        <option value="">Selecione</option>  
                        <c:forEach var="cliente" items="${clientes}">
                            <option value="${cliente.idCliente}"
                                    ${endereco.cliente.idCliente == cliente.idCliente ? "selected" : ""}>
                            ${cliente.nomeCliente}
                            </option>
                        </c:forEach> 
                    <tr><td>Rua:</td>
                          <td><input type="text" name="nomerua" id="nomerua" value="${endereco.nomeRua}" size="50" maxlength="50"/></td></tr> 
            
                     
                     <tr><td>Lougradouro:</td>
                           <td><input type="text" name="lougradouro" id="lougradouro" value="${endereco.lougradouro}" size="50" maxlength="50"/></td></tr> 
                         
                     <tr><td>Numero:</td>
                           <td><input type="text" name="numero" id="numero" value="${endereco.numero}" size="50" maxlength="50"/></td></tr> 
                         
                        <tr><td>Bairro:</td>
                           <td><input type="text" name="bairro" id="bairro" value="${endereco.bairro}" size="50" maxlength="50"/></td></tr> 
                         
                         <tr><td>Estado:</td>
                           <td><input type="text" name="estado" id="estado" value="${endereco.estado}" size="50" maxlength="50"/></td></tr> 
                         
                      <tr><td>Cidade:</td>
                           <td><input type="text" name="cidade" id="cidade" value="${endereco.cidade}" size="50" maxlength="50"/></td></tr> 
                         
                                 
                    </select>
                </td>
            </tr>
            
            <tr> <td colspan="2" align="center">     
                    <input type="submit" nome="cadastrar" id="cadastrar" value="Cadastrar"/>
                    <input type="reset" name="limpar" id="limpar" value="Limpar"/>
                    
                </td>
                
            </tr>
            <tr>
                <td align="center" colspan="2" ><h5><a href="endereco/endereco.jsp">Voltar á Pagina Inicial</a></h5></td>
            </tr>
        </tbody>     
        
    </table>           
</form>
  <%@include file="footer.jsp"%>
