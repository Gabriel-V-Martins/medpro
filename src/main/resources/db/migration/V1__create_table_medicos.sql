create table medicos (
    id bigint not null auto_increment,
    nome varchar(100) not null,
    email varchar(100) not null,
    crm varchar(6) not null,
    especialidade varchar(30) not null,
    logradouro varchar(100) not null,
    bairro varchar(100) not null,
    cep char(8) not null,
    cidade varchar(100) not null,
    uf char(2) not null,
    numero varchar(20),
    complemento varchar(100),
    primary key (id),
    unique (email),
    unique (crm)
);
