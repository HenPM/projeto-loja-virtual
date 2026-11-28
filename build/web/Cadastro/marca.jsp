<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Marcas</h1>
    </div>
    



<table id="datatable" class="display">
    <thead>
        <tr>
            <th aling="left">ID</th>
            <th aling="left">Nome</th>
            <th aling="left">Descrição</th>
             <th aling="left">Sede</th>
            <th alinh="rigth"></th>
            <th alinh="rigth"></th>
            
       </tr>
        
    </thead>
    <tbody>
        <c:forEach var="marca" items="${marca}">
            
            <tr>
                <td aling="left">${marca.id}</td>
                <td aling="left">${marca.nome}</td>
                <td aling="left">${marca.descricao}</td>
                <td aling="left">${marca.sede}</td>
                <td aling="center">
            
            
        <a  class="btn btn-group-1g btn-danger" href="
           ${pageContext.request.contextPath}/MarcaExcluir?idMarca=${marca.id}">
            Excluir</a></td>
            <td alig="center">
                <a class="btn btn-group-1g btn-info" href="${pageContext.request.contextPath}/MarcaCarregar?idMarca=${marca.id}">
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
