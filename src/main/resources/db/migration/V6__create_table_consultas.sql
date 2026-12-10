create table consultas (
    id bigint not null auto_increment,
    medico_id bigint not null,
    paciente_id bigint not null,
    data datetime(6) not null,
    motivo_cancelamento varchar(30),
    primary key (id),
    foreign key (medico_id) references medicos (id),
    foreign key (paciente_id) references pacientes (id),
    index idx_consultas_data (data, motivo_cancelamento, medico_id),
    index idx_consultas_paciente_data (paciente_id, data, motivo_cancelamento)
);
