use escola_online;

DELIMITER $$

create procedure sp_cadastrar_aluno(
    in p_nome varchar(120),
    in p_cpf  char(11),
    in p_data_nascimento date,
    out p_id_aluno int
)
begin
    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    start transaction;
        insert into pessoa(nome, cpf, data_nascimento)
        values (p_nome, p_cpf, p_data_nascimento);

        set p_id_aluno = last_insert_id();

        insert into aluno(id_aluno) values (p_id_aluno);
    commit;
end $$
DELIMITER ;

DELIMITER $$

create procedure sp_cadastrar_professor(
    in p_nome varchar(120),
    in p_cpf  char(11),
    in p_data_nascimento date,
    in p_titulacao varchar(60),
    in p_biografia text,
    out p_id_professor int
)
begin
    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    start transaction;
        insert into pessoa(nome, cpf, data_nascimento)
        values (p_nome, p_cpf, p_data_nascimento);

        set p_id_professor = last_insert_id();

        insert into professor(id_professor, titulacao, biografia)
        values (p_id_professor, p_titulacao, p_biografia);
    commit;
end $$
DELIMITER ;

DELIMITER $$

create procedure sp_matricular_aluno(
    in p_id_aluno int,
    in p_id_curso int,
    out p_id_matricula int
)
begin
    declare v_existe int default 0;

    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    start transaction;
        select count(*) into v_existe
        from matricula
        where id_aluno = p_id_aluno and id_curso = p_id_curso and status = 'ativa';

        if v_existe > 0 then
            signal sqlstate '45000'
                set message_text = 'aluno ja matriculado e ativo neste curso';
        end if;

        insert into matricula(id_aluno, id_curso, status, data_matricula)
        values (p_id_aluno, p_id_curso, 'ativa', curdate());

        set p_id_matricula = last_insert_id();
    commit;
end $$
DELIMITER ;

DELIMITER $$

create procedure sp_lancar_avaliacao(
    in p_id_aluno int,
    in p_id_curso int,
    in p_nota decimal(4,2),
    out p_id_avaliacao int
)
begin
    declare v_matriculado int default 0;

    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    start transaction;
        select count(*) into v_matriculado
        from matricula
        where id_aluno = p_id_aluno and id_curso = p_id_curso and status = 'ativa';

        if v_matriculado = 0 then
            signal sqlstate '45000'
                set message_text = 'aluno nao esta matriculado e ativo neste curso';
        end if;

        insert into avaliacao(id_aluno, id_curso, nota, data_avaliacao)
        values (p_id_aluno, p_id_curso, p_nota, curdate());

        set p_id_avaliacao = last_insert_id();
    commit;
end $$
DELIMITER ;

DELIMITER $$

create procedure sp_cancelar_matricula(
    in p_id_matricula int
)
begin
    declare exit handler for sqlexception
    begin
        rollback;
        resignal;
    end;

    start transaction;
        update matricula
        set status = 'cancelada'
        where id_matricula = p_id_matricula;
    commit;
end $$
DELIMITER ;