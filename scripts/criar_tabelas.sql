PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS amostra (
    codigo INTEGER PRIMARY KEY AUTOINCREMENT,
    nomePaciente TEXT NOT NULL,
    tipo TEXT NOT NULL,
    data TEXT NOT NULL,
    vencimento TEXT NOT NULL,
    urgencia TEXT
);

CREATE TABLE IF NOT EXISTS item_estoque (
    codigo INTEGER PRIMARY KEY AUTOINCREMENT,
    nome VARCHAR(100),
    fabricante VARCHAR(100),
    lote VARCHAR(100) UNIQUE,
    validade VARCHAR(10),
    quantidade INTEGER,
    unidade VARCHAR(10),
    estoqueMinimo INTEGER,
    local VARCHAR(100),
    categoria VARCHAR(50),
    tipo VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS movimentacao (
    codigo INTEGER PRIMARY KEY AUTOINCREMENT,
    codigoItem INTEGER,
    nomeItem VARCHAR(100),
    tipo VARCHAR(50),
    quantidade INTEGER,
    responsavel VARCHAR(50),
    motivo VARCHAR(100),
    data VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS equipamento (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    patrimonio TEXT NOT NULL UNIQUE,
    nome TEXT NOT NULL,
    fabricante TEXT NOT NULL,
    tipo TEXT NOT NULL,
    status TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS laudo (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    amostra_codigo INTEGER NOT NULL,
    exame TEXT NOT NULL,
    resultado TEXT NOT NULL,
    observacoes TEXT,
    data TEXT NOT NULL,
    FOREIGN KEY(amostra_codigo) REFERENCES amostra(codigo)
);
