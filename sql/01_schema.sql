create database escola_online character set utf8mb4;
use escola_online;

create table pessoa (
    id_pessoa        int auto_increment primary key,
    nome             varchar(120) not null,
    cpf              char(11) not null unique,
    data_nascimento  date not null
) engine=innodb;

create table aluno (
    id_aluno   int primary key,
    constraint fk_aluno_pessoa foreign key (id_aluno)
        references pessoa(id_pessoa) on delete cascade
) engine=innodb;

create table professor (
    id_professor int primary key,
    titulacao    varchar(60),
    biografia    text,
    constraint fk_professor_pessoa foreign key (id_professor)
        references pessoa(id_pessoa) on delete cascade
) engine=innodb;

create table curso (
    id_curso       int auto_increment primary key,
    nome           varchar(150) not null,
    descricao      text,
    carga_horaria  int not null,
    id_professor   int not null,
    constraint fk_curso_professor foreign key (id_professor)
        references professor(id_professor)
) engine=innodb;

create table matricula (
    id_matricula    int auto_increment primary key,
    status          varchar(20) not null default 'ativa',
    data_matricula  date not null default (current_date),
    id_aluno        int not null,
    id_curso        int not null,
    constraint fk_matricula_aluno foreign key (id_aluno)
        references aluno(id_aluno),
    constraint fk_matricula_curso foreign key (id_curso)
        references curso(id_curso),
    constraint uq_matricula unique (id_aluno, id_curso)
) engine=innodb;

create table avaliacao (
    id_avaliacao    int auto_increment primary key,
    data_avaliacao  date not null default (current_date),
    nota            decimal(4,2) not null check (nota between 0 and 10),
    id_aluno        int not null,
    id_curso        int not null,
    constraint fk_avaliacao_aluno foreign key (id_aluno)
        references aluno(id_aluno),
    constraint fk_avaliacao_curso foreign key (id_curso)
        references curso(id_curso)
) engine=innodb;

create table log_evento (
    id_log      int auto_increment primary key,
    tabela      varchar(40),
    operacao    varchar(10),
    descricao   varchar(255),
    criado_em   datetime default current_timestamp
) engine=innodb;