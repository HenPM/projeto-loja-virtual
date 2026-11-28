<!-- Sidebar -->
        <ul class="navbar-nav bg-gradient-primary sidebar sidebar-dark accordion" id="accordionSidebar">

            <!-- Sidebar - Brand -->
            <a class="sidebar-brand d-flex align-items-center justify-content-center" href="${pageContext.request.contextPath}/index.jsp">
                <div class="sidebar-brand-icon rotate-n-15">
                    <i class="fas fa-laugh-wink"></i>
                </div>
                <div class="sidebar-brand-text mx-3">SCCPV</div>
            </a>

            <!-- Divider -->
            <hr class="sidebar-divider my-0">

            <!-- Nav Item - Dashboard -->
            <li class="nav-item active">
                <a class="nav-link" href="${pageContext.request.contextPath}/CategoriaListar">
                    <i class="fas fa-fw fa-tachometer-alt"></i>
                    <span>Dashboard</span></a>
            </li>

            <!-- Divider -->
            <hr class="sidebar-divider">

            <!-- Heading -->
            <div class="sidebar-heading">
                Listagens
            </div>

            <!-- Nav Item - Pages Collapse Menu -->
            <li class="nav-item">
                <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapseTwo"
                    aria-expanded="true" aria-controls="collapseTwo">
                    <i class="fas fa-fw fa-cog"></i>
                    <span>Listar Itens</span>
                </a>
                <div id="collapseTwo" class="collapse" aria-labelledby="headingTwo" data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Items:</h6>
                        
                        <a class="collapse-item" href="${pageContext.request.contextPath}/CategoriaListar">Categoria</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/ProdutoListar">Produto</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/ClienteListar">Cliente</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/EnderecoListar">Endereço</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/MarcaListar">Marca</a>
                        
                       
                    </div>
                </div>
            </li>

            <!-- Divider -->
            <hr class="sidebar-divider">

            <!-- Heading -->
            <div class="sidebar-heading">
                Cadastros
            </div>

            <!-- Nav Item - Charts -->
            <li class="nav-item">
               <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapse"
                    aria-expanded="true" aria-controls="collapse">
                    <span>Cadastrar</span></a>
                
                <div id="collapse" class="collapse" aria-labelledby="headingTwo" data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Items:</h6>
                        
                        <a class="collapse-item" href="${pageContext.request.contextPath}/CategoriaNovo">Categoria</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/ProdutoNovo">Produto</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/ClienteNovo">Cliente</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/EnderecoNovo">Endereço</a>
                        <a class="collapse-item" href="${pageContext.request.contextPath}/MarcaNovo">Marca</a>
                        
                       
                    </div>
                </div>
            </li>

           
            
        </ul>
        <!-- End of Sidebar -->
