<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Página Principal</h1>
    </div>
    

 
      
<div class="jumbotron jumbotron-fluid" style="background-color:lightblue;">
		<h3 class="title" align="center">Categorias:</h3>
		<div class="categorias-container">
                   
                <c:forEach var="categoria" items="${categoria}">
            
                    <div class="row" style="display: inline-block;">
                       
                            <div class="col-4" id="myTable">
                             <img src="${categoria.imagemCategoria}" class="rounded" height="100em">                          
                             <li style="list-style-type:none;"><a>${categoria.nomeCategoria}</a></li> 
                             <h6><a class="btn btn-group-1g btn-info"  href="${pageContext.request.contextPath}/CategoriaCarregar?idCategoria=${categoria.idCategoria}">Alterar</a></h6>
                             <h6><a  class="btn btn-group-1g btn-danger" href="${pageContext.request.contextPath}/CategoriaExcluir?idCategoria=${categoria.idCategoria}">Excluir</a></h6>
                                 
                            </div>
                          
                       </div>
                
  
                     </c:forEach>
                    
                    
               
		</div>
	
 

  
      
<jsp:include page="footer.jsp"/>