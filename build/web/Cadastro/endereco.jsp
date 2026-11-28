<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Endereços</h1>
    </div>
    


<div class="col-8 panel-body">
<table id="datatable" class="table table-striped table-bordered basic-datatable">
    <thead>
        <tr>
            <th aling="left">ID</th>
            <th aling="left">Nome</th>
            <th aling="left">Rua</th>
            <th aling="left">Lougradouro</th>
            <th aling="left">Numero</th>
            <th aling="left">Bairro</th>
            <th aling="left">Estado</th>
            <th aling="left">Cidade</th>
            <th alinh="rigth"></th>
            <th alinh="rigth"></th>
            
       </tr>
        
    </thead>
    <tbody>
        <c:forEach var="endereco" items="${endereco}">
            
            <tr>
                <td aling="left">${endereco.idEndereco}</td>
                <td aling="left">${endereco.cliente.nomeCliente}</td>
                <td aling="left">${endereco.nomeRua}</td>
                <td aling="left">${endereco.lougradouro}</td>
                 <td aling="left">${endereco.numero}</td>
                  <td aling="left">${endereco.bairro}</td>
                  <td aling="left">${endereco.estado}</td>
                  <td aling="left">${endereco.cidade}</td>
                 
                <td aling="center">
                    <a href="${pageContext.request.contextPath}/EnderecoExcluir?idendereco=${endereco.idEndereco}">
                        <button class="btn btn-group-1g btn-danger"/>Excluir</button>
                    </a>
                </td>
                <td align="center">
                    <a href="${pageContext.request.contextPath}/EnderecoCarregar?idendereco=${endereco.idEndereco}">
                        <button class="btn btn-group-1g btn-info"/>Alterar</button>
                    </a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
    
    </table>
    <div align="center">
       
    </div>
    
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
            
