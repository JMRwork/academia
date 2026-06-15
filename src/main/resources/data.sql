-- Inserção de Planos
INSERT INTO planos (nome, valor) VALUES ('Básico', 99.90);
INSERT INTO planos (nome, valor) VALUES ('Premium', 199.90);

-- Inserção de Instrutores
INSERT INTO instrutores (nome, cref) VALUES ('Carlos Silva', 'CREF-12345');
INSERT INTO instrutores (nome, cref) VALUES ('Marina Souza', 'CREF-67890');

-- Inserção de Alunos
INSERT INTO alunos (nome, email, data_nascimento, ativo, plano_id) VALUES ('João Pereira', 'joao.pereira@email.com', '1990-01-01', true, 1);
INSERT INTO alunos (nome, email, data_nascimento, ativo, plano_id) VALUES ('Maria Oliveira', 'maria.oliveira@email.com', '1985-05-15', true, 2);
INSERT INTO alunos (nome, email, data_nascimento, ativo, plano_id) VALUES ('Pedro Santos', 'pedro.santos@email.com', '1992-12-10', true, 1);

-- Inserção de Treinos
INSERT INTO treinos (instrutor_id, nome, foco) VALUES (1, 'Treino de Força', 'Força');
INSERT INTO treinos (instrutor_id, nome, foco) VALUES (2, 'Treino de Cardio', 'Cardio');
INSERT INTO treinos (instrutor_id, nome, foco) VALUES (1, 'Treino de Resistência', 'Resistência');
INSERT INTO treinos (instrutor_id, nome, foco) VALUES (2, 'Treino de Flexibilidade', 'Flexibilidade');

-- Inserção de Aluno_Treino
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (1, 1, '2023-01-01', true);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (1, 2, '2023-01-02', false);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (1, 3, '2023-01-03', true);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (2, 3, '2023-01-01', true);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (3, 4, '2023-01-01', true);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (3, 1, '2023-01-02', true);
INSERT INTO aluno_treino (aluno_id, treino_id, data, concluido) VALUES (3, 2, '2023-01-03', true);