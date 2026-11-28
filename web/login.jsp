<%@page contentType="text/html" pageEncoding="iso-8859-1"%>

<!doctype html>
<html>
    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        <meta name="description" content="">
        <meta name="author" content="">
             
        <title>JSP Page</title>
        
         <link rel="icon" type="image/x-icon" href="https://st2.depositphotos.com/1010751/11974/v/950/depositphotos_119742448-stock-illustration-shopping-cart-speeding-illustration.jpg">
            
        <!-- JQuery -->
        <script src="${pageContext.request.contextPath}/js/jquery-3.3.1.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/jquery.mask.min.js"></script> 
        <script src="${pageContext.request.contextPath}/js/jquery.maskMoney.min.js" type="text/javascript"></script>
        
        <!--- Bootstrap -->
        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
        <!--<script src="https://cdnjs.cloadflare.com/ajax/libs/popper.js/1.14.7/umd/popper.min.js"></script>-->
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js"></script>
        
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js" integrity="sha384-oBqDVmMz9ATKxIep9tiCxS/Z9fNfEXiDAYTujMAeBAsjFuCZSmKbSSUnQlmh/jp3" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.min.js" integrity="sha384-cuYeSxntonz0PPNlHhBs68uyIAVpIIOZZ5JqeqvYYIcEL727kskC66kF92t6Xl2V" crossorigin="anonymous"></script>

        <!-- Datatable -->
        <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/1.10.22/css/jquery.dataTables.min.css"/>
        <script src="https://cdn.datatables.net/1.10.22/js/jquery.dataTables.min.js" type="text/javascript"></script>

        <!-- Mensagem alerta -->
        <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11/dist/sweetalert2.all.min.js"></script>

        <!-- Custom fonts for this template-->
        <link href="vendor/fontawesome-free/css/all.min.css" rel="stylesheet" type="text/css">
        <link
        href="https://fonts.googleapis.com/css?family=Nunito:200,200i,300,300i,400,400i,600,600i,700,700i,800,800i,900,900i"
        rel="stylesheet">

        <!-- Custom styles for this template-->
        <link href="css/sb-admin-2.min.css" rel="stylesheet">
    </head>

    <body id="page-top">

        <!-- Page Wrapper -->
        <div id="wrapper">    

         <div class="ret13">
	  
	   
		   <h1 class="BenV"> 
		     Bem-Vindo
		   </h1>
	     <h3 class="BenVinVo">Bem-vindo de volta!</h3>
             <form  action="<%= request.getContextPath()%>/LoginSistema" method="post" >
                 <input type="hidden" value="<%= request.getParameter("url")%>" name="url">
                 <h3 style="top:30%; left: 20%">${msg}</h3>
		 <h1 class="emai"> E-MAIL: </h1>
         
		    <div>
                        <input  class="reta1"  type="text" placeholder="Entre com E-mail" name="email" id="emailcliente" value="${cliente.emailCliente}">
			  
		    </div>
		 <h1 class="sen">SENHA:</h1>
		    <div>
			 <input class="reta2" type="password" placeholder="Entre com Senha" name="senha" id="senhacliente" value="${cliente.senhaCliente}" required>

			</div>
			
                         <div>
                             <input type="submit" class="ret3" value="Continue">
			    </div>
			<div>
              
			<input  type="checkbox" id="log1" name="log1" value="logado">
			<label for="log1"><a class="Mante"> Manter-se logado</a></label>
		</form>
                            
                            
		
		    </div>
			<div Class="reta17">
			   <h3 Class="AiNt">Ainda não tem uma conta?</h3>
			   <div>
			    <a  href="${pageContext.request.contextPath}/ClienteNovo" ><button  Class="reta18" >Cadastrar</button></a>
			    </div>
			  <div>
			  </div>
			  
			</div>
		
	   </div>
	 
  <style>
   
      .ret13{
    position: absolute;
    width: 816px;
    height: 870px;
    left: 18em;
    top: 30px;

    background: #F1F5F8;
    box-shadow: 6px 6px 6px 6px rgba(0, 0, 0, 0.25);
}

.emai{
    position: absolute;
    width: 97px;
    height: 29px;
    left: 71px;
    top: 160px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 24px;
    line-height: 29px;
    text-align: center;

    color: #000000;
}

.reta1{
    position: absolute;
    width: 590px;
    height: 44px;
    left: 71px;
    top: 210px;

    background: #E5E5E5;
    box-shadow: inset 0px 4px 4px rgba(0, 0, 0, 0.25);
    border-radius: 5px;
}

.reta2{
    position: absolute;
    width: 590px;
    height: 42px;
    left: 71px;
    top: 310px;

    background: #E5E5E5;
    box-shadow: inset 0px 4px 4px rgba(0, 0, 0, 0.25);
    border-radius: 5px;
}

.ret3{
    position: absolute;
    width: 360px;
    height: 57px;
    left: 170px;
    top: 398px;
    font-size: 20px;
    background: #E84141;
    box-shadow: 0px 4px 4px rgba(0, 0, 0, 0.25);
    border-radius: 10px;
}


.sen{
    position: absolute;
    width: 140px;
    height: 29px;
    left: 49px;
    top: 260px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 24px;
    line-height: 29px;

    text-align: center;

    color: #000000; 
}
.DigEmai{
    position: absolute;
    width: 164px;
    height: 18px;
    left: 200px;
    top: -5px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 18px;
    line-height: 22px;
    text-align: center;

    color: #9B9292;
}
.DigiSen{
    position: absolute;
    width: 146px;
    height: 21px;
    left: 200px;
    top: -5px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 18px;
    line-height: 22px;
    text-align: center;

    color: #9B9292;
}
.BenVinVo{
    position: absolute;
    width: 360px;
    height: 38px;
    left: 200px;
    top: 50px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 24px;
    line-height: 29px;
    text-align: center;

    color: #000000;
}
.Mante{
    position: absolute;
    width: 193px;
    height: 21px;
    left: 0px;
    top: 0px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 18px;
    line-height: 22px;
    text-align: center;

    color: #000000;
}




.reta17{
    position: absolute;
    width: 790px;
    height: 147px;
    left: 10px;
    top: 723px;

    background: rgba(197, 205, 227, 0.44);
    box-shadow: inset 0px 4px 4px rgba(0, 0, 0, 0.25);
}



.AiNt{
    position: absolute;
    width: 360px;
    height: 38px;
    left: 180px;
    top: 0px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 24px;
    line-height: 29px;
    text-align: center;

    color: rgba(0, 0, 0, 0.39);
}

.Conti{
    position: absolute;
    width: 213px;
    height: 29px;
    left: 70px;
    top: -20px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 30px;
    line-height: 36px;
    text-align: center;
    letter-spacing: 0.15em;

    color: #FFFFFF;

    mix-blend-mode: lighten;
    backdrop-filter: blur(2px);
}


.reta16{
    position: absolute;
    width: 24px;
    height: 25px;
    left: 240px;
    bottom: 480px;


}



.BenV{
    position: absolute;
    width: 245px;
    height: 39px;
    left: 265px;
    top: 10px;

    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 32px;
    line-height: 39px;

	


    display: flex;
    align-items: center;
    letter-spacing: 0.3em;

    color: #000000;

    
    text-shadow: 0px 4px 4px rgba(0, 0, 0, 0.25);
}


.reta18{
    box-sizing: border-box;

    position: absolute;
    width: 299px;
    height: 58px;
    left: 217px;
    top: 69px;

    background: #F1F5F8;
    border: 2px solid rgba(255, 245, 0, 0.66);
    border-radius: 10px;
	
	font-family: 'Inter';
    font-style: normal;
    font-weight: 682;
    font-size: 24px;
    line-height: 29px;
    text-align: center;

	color: #008AC5;
    font-variation-settings: 'slnt' 0;
}

  </style>

</body>
</html>