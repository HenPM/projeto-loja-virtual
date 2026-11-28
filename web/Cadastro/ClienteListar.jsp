<%-- 
    Document   : cadastrarCliente
    Created on : 19 de out de 2023, 15:42:57
    Author     : henri
--%>



<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Listar Cliente</h1>
    </div>
    



<table id="datatable" class="display">
    <thead>
        <tr>
            <th aling="left">ID</th>
            <th aling="left">Nome</th>
            <th aling="left">Telefone</th>
             <th aling="left">Email</th>
            <th alinh="rigth"></th>
            <th alinh="rigth"></th>
            
       </tr>
        
    </thead>
    <tbody>
        <c:forEach var="cliente" items="${clientes}">
            
            <tr>
                <td aling="left">${cliente.idCliente}</td>
                <td aling="left">${cliente.nomeCliente}</td>
                <td aling="left">${cliente.telCliente}</td>
                <td aling="left">${cliente.emailCliente}</td>
                <td aling="center">
            
            
        <a  class="btn btn-group-1g btn-danger" href="
           ${pageContext.request.contextPath}/ClienteExcluir?idCliente=${cliente.idCliente}">
            Excluir</a></td>
            <td alig="center">
                <a class="btn btn-group-1g btn-info" href="${pageContext.request.contextPath}/ClienteCarregar?idCliente=${cliente.idCliente}">
                   Alterar </a></td>
     </tr> 
        </c:forEach>
        
        
        
    </tbody>
    
  </table>

    
 <script>
        $(document).ready(function(){
            console.log('entrei ready');
            
            $('#datatable').DataTable({
                  "oLanguage":{
                      "sProcessing": "Processando...",
                      "sLengthMenu": "Mostrar_MENU_registros",
                      "sZeroRecords": "Nenhum registro encontrado.",
                      "sInfo": "Mostrar de_START_até_END_de_TOTAL_registros",
                      "sInfoEmpty": "Mostrando de 0 até 0 registros",
                      "sInfoFiltered": "",
                      "sInfoPostFix":"",
                      "sSearch":"Buscar:",
                      "sUrl":"",
                      
                     
                      "oPaginate":{
                          "sFirst":"Primeiro",
                          "sPrevious": "Anterior",
                          "sNext": "Seguinte",
                          "sLast": "Último"
                         
                      }
                  }
            });
        });
        
        
        
        
        
    </script>
    
   <jsp:include page="footer.jsp"/>