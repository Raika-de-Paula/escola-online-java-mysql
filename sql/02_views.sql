use escola_online;

create or replace view vw_aluno as
select a.id_aluno, p.nome, p.cpf, p.data_nascimento
from aluno a
join pessoa p on p.id_pessoa = a.id_aluno;

create or replace view vw_professor as
select pr.id_professor, p.nome, p.cpf, p.data_nascimento, pr.titulacao, pr.biografia
from professor pr
join pessoa p on p.id_pessoa = pr.id_professor;

create or replace view vw_curso_detalhado as
select c.id_curso, c.nome as nome_curso, c.descricao, c.carga_horaria,
       pr.id_professor, p.nome as nome_professor
from curso c
join professor pr on pr.id_professor = c.id_professor
join pessoa p on p.id_pessoa = pr.id_professor;

create or replace view vw_matricula_detalhada as
select m.id_matricula, m.status, m.data_matricula,
       al.id_aluno, pa.nome as nome_aluno,
       c.id_curso, c.nome as nome_curso
from matricula m
join aluno al on al.id_aluno = m.id_aluno
join pessoa pa on pa.id_pessoa = al.id_aluno
join curso c on c.id_curso = m.id_curso;

create or replace view vw_media_aluno_curso as
select av.id_aluno, pa.nome as nome_aluno, av.id_curso, c.nome as nome_curso,
       round(avg(av.nota), 2) as media,
       count(*) as qtd_avaliacoes
from avaliacao av
join pessoa pa on pa.id_pessoa = av.id_aluno
join curso c on c.id_curso = av.id_curso
group by av.id_aluno, pa.nome, av.id_curso, c.nome;