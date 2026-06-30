USE escola_online;

call sp_cadastrar_professor('Maria Souza', '11122233344', '1980-05-10', 'Doutora', 'Especialista em Java', @id_prof1);
call sp_cadastrar_professor('Joao Lima',   '22233344455', '1975-03-22', 'Mestre',  'Especialista em Banco de Dados', @id_prof2);

call sp_cadastrar_aluno('Ana Pereira', '33344455566', '2002-01-15', @id_aluno1);
call sp_cadastrar_aluno('Carlos Silva', '44455566677', '2001-07-30', @id_aluno2);

insert into curso (nome, descricao, carga_horaria, id_professor)
values ('Java OOP', 'Curso de Programacao Orientada a Objetos em Java', 60, @id_prof1),
       ('Banco de Dados MySQL', 'Curso de modelagem e SQL', 40, @id_prof2);

set @id_curso1 = (select id_curso from curso where nome = 'Java OOP');
set @id_curso2 = (select id_curso from curso where nome = 'Banco de Dados MySQL');

call sp_matricular_aluno(@id_aluno1, @id_curso1, @id_mat1);
call sp_matricular_aluno(@id_aluno2, @id_curso1, @id_mat2);
call sp_matricular_aluno(@id_aluno1, @id_curso2, @id_mat3);

call sp_lancar_avaliacao(@id_aluno1, @id_curso1, 8.5, @id_av1);
call sp_lancar_avaliacao(@id_aluno1, @id_curso1, 7.0, @id_av2);
call sp_lancar_avaliacao(@id_aluno2, @id_curso1, 4.5, @id_av3);
