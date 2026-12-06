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

CREATE TABLE estudante (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    minibio TEXT,
    foto VARCHAR(255),
    email VARCHAR(254) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE periodo_letivo (
    id BIGSERIAL PRIMARY KEY,
    ano SMALLINT NOT NULL,
    semestre SMALLINT NOT NULL,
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
    atividade_id BIGINT,
    titulo VARCHAR(255) NOT NULL,
    data DATE,
    descricao TEXT,
    CONSTRAINT fk_conquista_atividade
        FOREIGN KEY (atividade_id)
        REFERENCES atividade (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha_hash VARCHAR(255),
    papel VARCHAR(30) NOT NULL DEFAULT 'COORDENADOR',
    ativo BOOLEAN NOT NULL DEFAULT FALSE,
    token VARCHAR(100),
    token_expiracao TIMESTAMP,
    coordenador_id BIGINT,
    estudante_id BIGINT,
    CONSTRAINT fk_usuario_coordenador FOREIGN KEY (coordenador_id)
        REFERENCES coordenador (id) ON DELETE SET NULL,
    CONSTRAINT fk_usuario_estudante FOREIGN KEY (estudante_id)
        REFERENCES estudante (id) ON DELETE SET NULL
);