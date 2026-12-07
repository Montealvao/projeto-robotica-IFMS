-- ============================================================================
-- 1. Criação do banco (execute separadamente antes de rodar as tabelas)
-- ============================================================================
CREATE DATABASE projeto_robotica
    WITH ENCODING = 'UTF8';
    
    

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
    CONSTRAINT fk_conquista_atividade
        FOREIGN KEY (atividade_id)
        REFERENCES atividade (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE token_redefinicao_senha (
    id BIGSERIAL PRIMARY KEY,
    tipo_usuario VARCHAR(20) NOT NULL,
    usuario_id BIGINT NOT NULL,
    token_hash VARCHAR(64) NOT NULL UNIQUE,
    expira_em TIMESTAMP NOT NULL,
    utilizado BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_token_tipo_usuario
        CHECK (tipo_usuario IN ('COORDENADOR', 'ESTUDANTE'))
);

CREATE INDEX idx_token_redefinicao_usuario
    ON token_redefinicao_senha (tipo_usuario, usuario_id);
    
    CREATE TABLE IF NOT EXISTS token_redefinicao_senha (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(150) NOT NULL,
    tipo_usuario VARCHAR(20) NOT NULL CHECK (tipo_usuario IN ('COORDENADOR', 'ESTUDANTE')),
    token VARCHAR(100) NOT NULL UNIQUE,
    expira_em TIMESTAMP NOT NULL,
    usado BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);