PRAGMA foreign_keys = ON;

INSERT INTO amostra (nomePaciente, tipo, data, vencimento, urgencia)
VALUES ('Paciente Exemplo', 'Urina', '23/11/2026', '25/11/2026', 'Normal');

INSERT INTO equipamento (patrimonio, nome, fabricante, tipo, status)
VALUES ('EQ-001', 'Centrífuga principal', 'LabTech', 'Centrífuga', 'Ativo');

INSERT INTO laudo (amostra_codigo, exame, resultado, observacoes, data)
VALUES (1, 'Exame de rotina', 'Sem alterações', 'Laudo de exemplo.', '2026-11-23');
