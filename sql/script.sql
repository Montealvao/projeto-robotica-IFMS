-- ============================================================================
-- 1. Criação do banco (execute separadamente antes de rodar as tabelas)
-- ============================================================================
-- CREATE DATABASE projeto_robotica WITH ENCODING = 'UTF8';

-- ============================================================================
-- 2. Limpeza opcional para recriação limpa das tabelas
-- ============================================================================
DROP TABLE IF EXISTS token_redefinicao_senha CASCADE;
DROP TABLE IF EXISTS conquista CASCADE;
DROP TABLE IF EXISTS participacao CASCADE;
DROP TABLE IF EXISTS atividade_periodo CASCADE;
DROP TABLE IF EXISTS atividade CASCADE;
DROP TABLE IF EXISTS periodo_letivo CASCADE;
DROP TABLE IF EXISTS estudante CASCADE;
DROP TABLE IF EXISTS coordenador CASCADE;

-- ============================================================================
-- 3. Criação das tabelas e índices
-- ============================================================================
CREATE TABLE coordenador (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    minibio TEXT,
    foto VARCHAR(255),
    email VARCHAR(254) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE UNIQUE INDEX uq_coordenador_email_lower
    ON coordenador (LOWER(email));

CREATE TABLE estudante (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    minibio TEXT,
    foto VARCHAR(255),
    email VARCHAR(254) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE UNIQUE INDEX uq_estudante_email_lower
    ON estudante (LOWER(email));

CREATE TABLE periodo_letivo (
    id BIGSERIAL PRIMARY KEY,
    ano SMALLINT NOT NULL,
    semestre SMALLINT NOT NULL,
    CONSTRAINT ck_periodo_ano
        CHECK (ano >= 2000),
    CONSTRAINT ck_periodo_semestre
        CHECK (semestre IN (1, 2)),
    CONSTRAINT uq_periodo_ano_semestre
        UNIQUE (ano, semestre)
);

CREATE TABLE atividade (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(180) NOT NULL,
    tipo VARCHAR(40) NOT NULL,
    descricao TEXT NOT NULL,
    foto VARCHAR(255),
    data_inicio DATE NOT NULL,
    data_fim DATE,
    situacao VARCHAR(30) NOT NULL,
    coordenador_id BIGINT NOT NULL,
    CONSTRAINT fk_atividade_coordenador
        FOREIGN KEY (coordenador_id)
        REFERENCES coordenador (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT ck_atividade_datas
        CHECK (data_fim IS NULL OR data_fim >= data_inicio)
);

CREATE TABLE atividade_periodo (
    atividade_id BIGINT NOT NULL,
    periodo_id BIGINT NOT NULL,
    PRIMARY KEY (atividade_id, periodo_id),
    CONSTRAINT fk_atividade_periodo_atividade
        FOREIGN KEY (atividade_id)
        REFERENCES atividade (id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_atividade_periodo_periodo
        FOREIGN KEY (periodo_id)
        REFERENCES periodo_letivo (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE participacao (
    estudante_id BIGINT NOT NULL,
    atividade_id BIGINT NOT NULL,
    funcao VARCHAR(100),
    descricao_contribuicao TEXT,
    PRIMARY KEY (estudante_id, atividade_id),
    CONSTRAINT fk_participacao_estudante
        FOREIGN KEY (estudante_id)
        REFERENCES estudante (id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_participacao_atividade
        FOREIGN KEY (atividade_id)
        REFERENCES atividade (id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);

CREATE TABLE conquista (
    id BIGSERIAL PRIMARY KEY,
    atividade_id BIGINT NOT NULL,
    titulo VARCHAR(255) NOT NULL,
    data DATE,
    descricao TEXT,
    foto VARCHAR(255),
    CONSTRAINT fk_conquista_atividade
        FOREIGN KEY (atividade_id)
        REFERENCES atividade (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE token_redefinicao_senha (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(254) NOT NULL,
    tipo_usuario VARCHAR(20) NOT NULL,
    token VARCHAR(100) NOT NULL UNIQUE,
    expira_em TIMESTAMP NOT NULL,
    usado BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_token_tipo_usuario
        CHECK (tipo_usuario IN ('COORDENADOR', 'ESTUDANTE'))
);

CREATE INDEX idx_token_redefinicao_email
    ON token_redefinicao_senha (LOWER(email), usado);

-- ============================================================================
-- 4. Carga inicial de dados (Senha padrão de todos os cadastros: password)
-- ============================================================================

-- Coordenadores (3 ativos, 1 inativo)
INSERT INTO coordenador (nome, minibio, foto, email, senha_hash, ativo) VALUES
('Fábio Luiz Faria da Silva', 'Docente do IFMS Campus Campo Grande e coordenador do Laboratório de Robótica (@robotican.cg).', NULL, 'fabio.silva@ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Mariana Almeida Costa', 'Professora orientadora de projetos de automação, eletrônica e robótica educacional.', NULL, 'mariana.costa@ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Ricardo Mendes Oliveira', 'Docente colaborador em sistemas embarcados, visão computacional e competições tecnológicas.', NULL, 'ricardo.oliveira@ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Carlos Eduardo Nogueira', 'Ex-coordenador colaborador do laboratório (cadastro inativo para validação de histórico).', NULL, 'carlos.nogueira@ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', FALSE);

-- Estudantes (12 registros para acionar paginação; 11 ativos, 1 inativo)
INSERT INTO estudante (nome, minibio, foto, email, senha_hash, ativo) VALUES
('Lucas Gabriel Ferreira', 'Estudante de Tecnologia em Sistemas para Internet; atua na programação embarcada e arquitetura de software dos robôs.', NULL, 'lucas.ferreira@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Ana Beatriz Souza', 'Estudante do curso técnico integrado em Informática; participa do projeto Negrótica e de oficinas em escolas.', NULL, 'ana.souza@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Matheus Henrique Santos', 'Estudante do curso técnico em Eletrotécnica; responsável por montagem de circuitos, sensores e atuadores.', NULL, 'matheus.santos@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Juliana Martins Rocha', 'Estudante de Tecnologia em Sistemas para Internet; atua em documentação técnica, design e robótica artística.', NULL, 'juliana.rocha@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Gabrielly Cristina Lima', 'Bolsista PICTEC no projeto Negrótica 2026, com foco em prototipagem e robótica educacional.', NULL, 'gabrielly.lima@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Pedro Augusto Barbosa', 'Bolsista PICTEC no projeto Negrótica 2026; trabalha com microcontroladores Arduino e ESP32.', NULL, 'pedro.barbosa@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Camila Vitória Pereira', 'Estagiária do laboratório em 2026; apoia a organização de kits didáticos e oficinas comunitárias.', NULL, 'camila.pereira@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Rafael dos Santos Gomes', 'Estudante do curso técnico em Mecânica; desenvolve peças estruturais em modelagem CAD e impressão 3D.', NULL, 'rafael.gomes@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Larissa Fernanda Alves', 'Estudante de Sistemas para Internet; colabora com algoritmos de controle e sensores ópticos.', NULL, 'larissa.alves@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Bruno César Ribeiro', 'Estudante do curso técnico integrado; participa das equipes de competição seguidor de linha.', NULL, 'bruno.ribeiro@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Isabela Cristina Duarte', 'Estagiária e monitora de oficinas de introdução à robótica para estudantes da rede pública.', NULL, 'isabela.duarte@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', TRUE),
('Thiago Moreira Carvalho', 'Participante de ciclos anteriores (cadastro inativo para demonstração de preservação de histórico).', NULL, 'thiago.carvalho@estudante.ifms.edu.br', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', FALSE);

-- Períodos letivos
INSERT INTO periodo_letivo (ano, semestre) VALUES
(2024, 1),
(2024, 2),
(2025, 1),
(2025, 2),
(2026, 1),
(2026, 2);

-- Atividades (12 registros para acionar paginação e cobrir todos os tipos)
INSERT INTO atividade (titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id) VALUES
('Negrótica — 2025', 'Projeto', 'Projeto vinculado ao edital do IFB, desenvolvido com um estudante do curso técnico e um do curso superior, integrando robótica educacional e representatividade.', '2025-03-10', '2025-12-15', 'Concluída', 1),
('Olimpíada Brasileira de Robótica (OBR) — Etapa Estadual 2025', 'Competição', 'Preparação técnica, coreografia e programação de robôs autônomos para disputa na modalidade artística da OBR em Mato Grosso do Sul.', '2025-05-05', '2025-08-30', 'Concluída', 1),
('Estágio — 2026/1', 'Estágio', 'Atividade de estágio que reúne diferentes tarefas de apoio técnico, manutenção de bancadas, organização e desenvolvimento de protótipos no laboratório.', '2026-02-09', '2026-07-10', 'Concluída', 1),
('Negrótica — 2026 (PICTEC)', 'Projeto', 'Continuidade do projeto Negrótica via edital PICTEC, contando com quatro estudantes dos cursos técnicos no desenvolvimento de protótipos didáticos.', '2026-03-02', '2026-12-18', 'Em andamento', 1),
('Estágio — 2026/2', 'Estágio', 'Atividade de estágio com foco em suporte ao laboratório, desenvolvimento de soluções embarcadas e realização de oficinas abertas à comunidade.', '2026-08-03', '2026-12-18', 'Em andamento', 1),
('Oficina de Introdução ao Arduino para Escolas Públicas', 'Oficina', 'Oficina prática ministrada para estudantes do ensino fundamental da rede pública de Campo Grande sobre circuitos básicos, sensores e lógica.', '2026-05-12', '2026-06-18', 'Concluída', 2),
('Catalogação e Manutenção de Kits Educacionais', 'Tarefa', 'Levantamento, testes funcionais e organização de placas microcontroladoras, sensores ultrassônicos, motores e fontes de bancada.', '2025-02-17', '2025-04-25', 'Concluída', 4),
('Exposição na Mostra Científica FETEC MS', 'Evento', 'Apresentação interativa dos protótipos construídos no Laboratório de Robótica para visitantes, escolas e avaliadores da feira.', '2025-10-20', '2025-10-24', 'Concluída', 2),
('Palestra: Visão Computacional Aplicada à Robótica Móvel', 'Palestra', 'Encontro técnico sobre processamento de imagens em tempo real e navegação autônoma para estudantes dos cursos técnicos e superiores.', '2026-04-16', '2026-04-16', 'Concluída', 3),
('Visita Técnica ao Setor de Automação Industrial', 'Visita', 'Visita guiada com estudantes do laboratório para conhecer linhas de produção automatizadas, CLPs e braços manipuladores.', '2026-06-05', '2026-06-05', 'Concluída', 3),
('Braço Robótico Didático Impresso em 3D', 'Projeto', 'Modelagem paramétrica em CAD, impressão 3D das articulações e controle cinemático via servomotores e microcontrolador ESP32.', '2026-08-10', '2026-12-15', 'Em andamento', 2),
('Torneio Interno de Robôs Seguidores de Linha', 'Competição', 'Desafio prático entre equipes do campus para testar algoritmos PID e sensores infravermelhos em pista oficial.', '2026-11-10', '2026-11-28', 'Planejada', 3);

-- Associação Atividade x Período Letivo
-- (1=2024/1, 2=2024/2, 3=2025/1, 4=2025/2, 5=2026/1, 6=2026/2)
INSERT INTO atividade_periodo (atividade_id, periodo_id) VALUES
(1, 3), (1, 4), -- Negrótica 2025 atravessa 2025/1 e 2025/2
(2, 4),         -- OBR 2025 em 2025/2
(3, 5),         -- Estágio 2026/1
(4, 5), (4, 6), -- Negrótica 2026 atravessa 2026/1 e 2026/2
(5, 6),         -- Estágio 2026/2
(6, 5),         -- Oficina Arduino em 2026/1
(7, 3),         -- Tarefa kits em 2025/1
(8, 4),         -- Mostra FETEC em 2025/2
(9, 5),         -- Palestra em 2026/1
(10, 5),        -- Visita técnica em 2026/1
(11, 6),        -- Braço robótico em 2026/2
(12, 6);        -- Torneio interno em 2026/2

-- Participações (Estudante x Atividade)
INSERT INTO participacao (estudante_id, atividade_id, funcao, descricao_contribuicao) VALUES
-- Negrótica 2025 (2 estudantes: 1 superior, 1 técnico)
(1, 1, 'Desenvolvedor de Software (Superior)', 'Implementação da lógica de controle embarcado e integração dos sensores do protótipo.'),
(2, 1, 'Prototipadora e Pesquisadora (Técnico)', 'Montagem eletrônica, testes de bancada e elaboração do material de apresentação.'),
-- OBR 2025
(2, 2, 'Programadora de Coreografia', 'Sincronização dos movimentos dos robôs e programação das rotinas autônomas.'),
(4, 2, 'Designer Cênica e Apresentadora', 'Conceito visual da apresentação artística e defesa técnica perante os juízes.'),
(3, 2, 'Técnico em Eletrônica', 'Ajuste de alimentação, sensores de distância e calibração dos motores.'),
-- Estágio 2026/1
(7, 3, 'Estagiária de Apoio Técnico', 'Organização do inventário de componentes e suporte às aulas práticas no laboratório.'),
(11, 3, 'Estagiária de Desenvolvimento', 'Preparação de roteiros de experimentação e testes de placas microcontroladoras.'),
-- Negrótica 2026 PICTEC (4 estudantes dos cursos técnicos)
(2, 4, 'Bolsista Líder Técnica', 'Coordenação das etapas de montagem e validação dos experimentos com os bolsistas.'),
(3, 4, 'Bolsista de Hardware', 'Projeto dos circuitos de acionamento e integração de sensores.'),
(5, 4, 'Bolsista de Prototipagem', 'Construção da estrutura física e documentação dos resultados.'),
(6, 4, 'Bolsista de Programação', 'Desenvolvimento do firmware em C++ para Arduino e ESP32.'),
-- Estágio 2026/2
(7, 5, 'Estagiária de Oficinas', 'Planejamento e condução de oficinas práticas de robótica para estudantes visitantes.'),
(11, 5, 'Estagiária de Suporte e Protótipos', 'Apoio técnico aos projetos em andamento e manutenção dos equipamentos.'),
-- Demais atividades
(11, 6, 'Instrutora de Oficina', 'Ministração das aulas práticas de montagem de semáforo e sensor ultrassônico.'),
(7, 6, 'Monitora de Bancada', 'Auxílio direto aos alunos participantes durante os exercícios práticos.'),
(12, 7, 'Auxiliar de Inventário', 'Catalogação de sensores, cabos e kits educacionais do laboratório.'),
(4, 8, 'Expositora', 'Demonstração dos robôs e atendimento ao público durante a FETEC MS.'),
(8, 11, 'Projetista CAD / Impressão 3D', 'Modelagem das peças articuladas e fatiamento para impressão 3D.'),
(9, 11, 'Programadora de Controle', 'Implementação da cinemática inversa e controle PWM dos servomotores.');

-- Conquistas vinculadas às atividades
INSERT INTO conquista (atividade_id, titulo, data, descricao) VALUES
(2, '2º Lugar na Etapa Estadual da OBR — Modalidade Artística', '2025-08-30', 'Conquista do segundo lugar estadual na Olimpíada Brasileira de Robótica com apresentação autônoma integrada.'),
(1, 'Aprovação e Entrega Final no Edital IFB — Negrótica 2025', '2025-12-15', 'Conclusão com êxito de todas as metas previstas no edital institucional do IFB.'),
(8, 'Destaque de Divulgação Científica na FETEC MS', '2025-10-24', 'Reconhecimento pela interação com estudantes visitantes e demonstração prática de robótica educacional.'),
(6, 'Mais de 120 estudantes da rede pública atendidos', '2026-06-18', 'Certificação de conclusão das oficinas de introdução ao Arduino realizadas com escolas parceiras.'),
(4, 'Seleção para Mostra Tecnológica Regional PICTEC', '2026-09-22', 'Protótipo desenvolvido pela equipe técnica selecionado para exposição regional.');