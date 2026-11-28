<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>
<jsp:include page="menu.jsp"/>
<jsp:include page="topbar.jsp"/>

<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Produtos</h1>
    </div>
    

<div class="jumbotron jumbotron-fluid" style="background-color:lightblue;">
		
   <h1 class="title" align="center">Atualizações mais recentes:</h1>
    <article width="30em" style="margin:3em">
               <div class="categorias-container">
                   
             <c:forEach var="produto" items="${produtos}">
                 
                       <div class="row" style="display: inline-block;" >
                         
                           <section width="70em" style="margin:10em; color:floralwhite" >
                          <img src="${produto.imagem}" class="rounded" height="100em">
                           
                          <h5>${produto.nome}</h5>    <h5>${produto.marca.nome}</h5>
                            <p>${produto.descricao}</p>  <h5> ${produto.categoria.nomeCategoria}</h5>
                            <h6>R$ ${produto.preco}</h6>
                            <a>  <button class="btn btn-group-1g  btn-warning" style="width:10em">Buy</button> </a>
                           
                            <br>
                                <td>
            
            
                    <a  href="${pageContext.request.contextPath}/ProdutoExcluir?idproduto=${produto.id}">
                      
                        <button class="btn btn-group-1g
                            <c:out value="${produto.situacao == 'A' ? 'btn-danger' : 'btn-success'}"/>">
                            <c:out value="${produto.situacao == 'A' ? 'Inativar': 'Ativar'}"/>
                        </button>
                    </a></td>
                      <td alig="center">
                    <a class="btn btn-group-1g btn-info" href="${pageContext.request.contextPath}/ProdutoCarregar?idproduto=${produto.id}">
                        Alterar </a></td>
                    
                    </section>
                   </div>  
                       
              </c:forEach>  
                    
               </div>     
         </article>            
                
               
    
             <div class="proenca" align="center">
			<h1 class="title">Ofertas:</h1>
			<a href="https://www.proenca.com.br/ofertas">
				<button class="imagemProenca"><img src="https://www.proenca.com.br/uploads/20231006083124_proenca---promocao-acelere-sua-sorte-com-o-proenca---banner-site-1920x520px.jpg" width="800px"></button>
			</a>
		</div>


</div>

<jsp:include page="footer.jsp"/>