use escola_online;

DELIMITER $$

create trigger trg_avaliacao_before_insert
before insert on avaliacao
for each row
begin
    if new.nota < 0 or new.nota > 10 then
        signal sqlstate '45000'
            set message_text = 'nota deve estar entre 0 e 10';
    end if;
end $$

DELIMITER ;


DELIMITER $$

create trigger trg_avaliacao_after_insert
after insert on avaliacao
for each row
begin
    insert into log_evento(tabela, operacao, descricao)
    values ('avaliacao', 'insert',
            concat('avaliacao id=', new.id_avaliacao, ' aluno=', new.id_aluno,
                   ' curso=', new.id_curso, ' nota=', new.nota));
end $$

DELIMITER ;


DELIMITER $$

create trigger trg_matricula_after_update
after update on matricula
for each row
begin
    if new.status <> old.status then
        insert into log_evento(tabela, operacao, descricao)
        values ('matricula', 'update',
                concat('matricula id=', new.id_matricula, ' status alterado de ',
                       old.status, ' para ', new.status));
    end if;
end $$

DELIMITER ;


DELIMITER $$

create trigger trg_aluno_before_delete
before delete on aluno
for each row
begin
    declare qtd int;
    select count(*) into qtd
    from matricula
    where id_aluno = old.id_aluno and status = 'ativa';

    if qtd > 0 then
        signal sqlstate '45000'
            set message_text = 'nao e possivel excluir aluno com matriculas ativas';
    end if;
end $$

DELIMITER ;


DELIMITER $$

create trigger trg_matricula_after_delete
after delete on matricula
for each row
begin
    insert into log_evento(tabela, operacao, descricao)
    values ('matricula', 'delete',
            concat('matricula id=', old.id_matricula, ' removida (aluno=',
                   old.id_aluno, ', curso=', old.id_curso, ')'));
end $$

DELIMITER ;