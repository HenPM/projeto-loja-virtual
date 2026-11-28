<%-- 
    Document   : Cadastrar
    Created on : 20 de out de 2023, 15:33:32
    Author     : henri
--%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="header.jsp"/>

 
<div class="container-fluid">

    <!-- Page Heading -->
    <div class="d-sm-flex align-items-center justify-content-between mb-4">
        <h1 class="h3 mb-0 text-gray-800">Cadastro</h1>
    </div>
    

        <div class="retangulo-interno" style="justify: center">
            <div class="titulo">Bem-Vindo!</div>
            <form  name="ClienteCadastrar" action="ClienteCadastrar"
       method="POST">
            </tr>
            <tr>
                <th colspan="2" align="center">${mensagem}</th> 
            </tr>   
            
              
                <td><input type="hidden" name="idcliente" id="idcliente" value="${clientes.idCliente}" readonly="readonly"/></td> </tr>  
            <div class="campo">
                <label for="nome">Nome:</label>
                <input type="text" name="nomecliente" id="nomecliente" values="${clientes.nomeCliente}>
            </div>
            
            <div class="campo">
                <label for="numero">Número:</label>
                <div class="input-wrapper">
                   
                    <input type="text" name="telcliente" id="telcliente" value="${clientes.telCliente}">
                </div>
                <hr class="linha">
            </div>            
            
            <div class="campo">
                <label for="email">E-mail:</label>
                <input type="text" name ="emailcliente" id="emailcliente" value="${clientes.emailCliente}">
            </div>
            
            <div class="campo">
                <label for="senha">Senha:</label>
                <input type="password" name="senhacliente" id="senhacliente" value="${clientes.senhaCliente}">
            </div>
            
            <div class="campo">
                <label for="confirmaSenha">Digite a senha novamente:</label>
                <input type="password" id="confirmaSenha" placeholder="Confirme sua senha">
            </div>
                 <input class="botao-continuar" type="submit" nome="cadastrar" id="cadastrar" value="Cadastrar"/>
            </form>
        </div>

            
            <style>
                 .retangulo-externo {
    background-color: #ccc;
    border: 2px solid #ccc;
    border-radius: 5px;
    padding: 30px;
    margin-top: 30%;
    width: 50%;
  }
  
  .retangulo-interno {
    background-color: #fff;
    border: 2px solid #ccc;
    border-radius: 20px;
    padding: 40px;
  }
  
  .titulo {
    font-size: 24px;
    font-weight: bold;
    margin-bottom: 20px;
    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 32px;
    line-height: 39px;
    text-shadow: 0px 4px 4px rgba(0, 0, 0, 0.25);
    justify-content: center;
    text-align: center;
  }
  
  .campo {
    margin-bottom: 20px;
    text-align: left;
  }
  
  .campo label {
    font-weight: bold;
    display: block;
    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 24px;
    line-height: 29px;
  }
  
  .campo input {
    width: 100%;
    padding: 12px;
    border: 2px solid #ccc;
    border-radius: 4px;
    box-sizing: border-box;
    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 20px;
    line-height: 22px;
    color: #9B9292;
    box-shadow: inset 0px 4px 4px rgba(0, 0, 0, 0.25);
  }

  .input-wrapper {
    position: relative;
}

.numero-wrapper {
    position: relative;
    display: flex;
    align-items: center;
}

  .linha {
    position: absolute;
    top: 0;
    left: 100%;
    height: 100%;
    width: 1px;
    background-color: #ccc;
}
.campo .prefixo {
    font-family: 'Inter', sans-serif;
    font-style: normal;
    font-weight: 400;
    font-size: 18px;
    line-height: 22px;
    color: #9B9292;
    position: absolute;
    margin-top: 24px;
    left: 10px;
    transform: translateY(-50%);
    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 23px;
    line-height: 24px;
    text-align: center;
}

.campo input[type="tel"] {
    padding-left: 55px; /* Ajuste o valor do padding conforme necessário */
}

  .botao-continuar {
    background-color: #E84141;
    color: #fff;
    padding: 30px 60px;
    border: none;
    border-radius: 50px;
    cursor: pointer;
    font-family: 'Inter';
    font-style: normal;
    font-weight: 400;
    font-size: 40px;
    line-height: 1px;
    margin-top: 20px;
    width: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    box-shadow: 5px 5px 4px rgba(0, 0, 0, 0.5);
  }
            </style>
        
    
            </<body>
            </html>
                

           
