use escola_online;

DELIMITER $$

create function fn_media_aluno_curso(p_id_aluno int, p_id_curso int)
returns decimal(4,2)
deterministic
reads sql data
begin
    declare v_media decimal(4,2);

    select avg(nota) into v_media
    from avaliacao
    where id_aluno = p_id_aluno and id_curso = p_id_curso;

    return ifnull(v_media, 0);
end $$

DELIMITER ;

DELIMITER $$

create function fn_qtd_alunos_curso(p_id_curso int)
returns int
deterministic
reads sql data
begin
    declare v_qtd int;

    select count(*) into v_qtd
    from matricula
    where id_curso = p_id_curso and status = 'ativa';

    return v_qtd;
end $$

DELIMITER ;

DELIMITER $$

create function fn_situacao_aluno(p_id_aluno int, p_id_curso int)
returns varchar(20)
deterministic
reads sql data
begin
    declare v_media decimal(4,2);
    set v_media = fn_media_aluno_curso(p_id_aluno, p_id_curso);

    if v_media = 0 then
        return 'sem notas';
    elseif v_media >= 6 then
        return 'aprovado';
    else
        return 'reprovado';
    end if;
end $$

DELIMITER ;