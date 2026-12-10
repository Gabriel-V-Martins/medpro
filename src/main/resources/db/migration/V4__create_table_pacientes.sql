create table pacientes (
    id bigint not null auto_increment,
    nome varchar(100) not null,
    email varchar(100) not null,
    telefone varchar(20) not null,
    cpf char(11) not null,
    ativo boolean not null default true,
    logradouro varchar(100) not null,
    bairro varchar(100) not null,
    cep char(8) not null,
    cidade varchar(100) not null,
    uf char(2) not null,
    numero varchar(20),
    complemento varchar(100),
    primary key (id),
    unique (email),
    unique (cpf)
);
