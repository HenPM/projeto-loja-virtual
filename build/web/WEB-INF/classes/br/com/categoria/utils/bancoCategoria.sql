create table categoria(
     idcategoria serial primary key,
	  nomecategoria varchar(50),
	  imagem varchar(600)

);

insert into categoria(nomecategoria,imagem)values('carnes','https://images.unsplash.com/photo-1607623814075-e51df1bdc82f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1770&q=80');

create table cliente(
	idCliente serial primary key,
	nomeCliente varchar(50),
	telCliente varchar(20),
	emailCliente varchar(100),
	senhaCliente varchar(50)
);

insert into cliente(nomeCliente, telCliente, emailCliente, senhaCliente) values ('Vitor Scatena', '(19) 97177-8945', 'vitor.scatena@fatec.sp.gov.br', '123456');


create table endereco(
 idendereco serial primary key,
 nomerua varchar(90),
 lougradouro varchar(50),
 numero varchar,
 bairro varchar(90),
 cep varchar(95),
 cidade varchar(50),
 estado varchar(50),
 tipolougradouro varchar(50),
 localizacaogps varchar(100),
 idcliente integer,
	
constraint fk_cli_ende foreign key (idcliente) references cliente(idcliente)

);



insert into endereco(nomerua,lougradouro,numero,bairro,cep,cidade,estado)values('Rua Getulio Vargas','Praça',2067,'Centro',15760-00,'Urania','São Paulo');

create table marca (
 idmarca serial primary key,
 nome varchar(50),
 descricao varchar(300),
 status boolean,
 sede varchar(95),
 numerorepre varchar(60)

);

insert into marca(nome,descricao,status,sede,numerorepre) values('Coca-Cola','Fabricante de Bebidas',
						true,'Atlanta,Geórgia,EUA','+1 404 680 2628');


create table produto(
idproduto serial primary key,
nomeprodu varchar(60),
imagem varchar(600),
descricao varchar(100),
preco numeric,
dataIn varchar(12),
unidade varchar(30),
situacao varchar(2),
idcategoria integer references categoria(idcategoria),
idmarca integer references marca(idmarca)


);

insert into produto(nomeprodu,imagem,descricao,preco,dataIn,unidade,situacao,idcategoria,idmarca)values
('Feijão', 'https://www.varanda.com.br/media/catalog/product/cache/1/image/855x/9df78eab33525d08d6e5fb8d27136e95/f/e/feijao-camil-carioca-tp1-1kg-7896006744115.jpg',
'É uma semente de alto valor nutritivo', 15.89,'2023-11-21',1,'A',7,4);