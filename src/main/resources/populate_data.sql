-- Script para popular o banco de dados com dados de teste (MySQL)
-- Execute este script no seu banco de dados MySQL

-- 1. Inserir Categorias (se não existirem)
INSERT IGNORE INTO categoria (nome) VALUES 
('Alimentação'),
('Transporte'),
('Moradia'),
('Lazer'),
('Saúde'),
('Educação'),
('Salário'),
('Investimentos'),
('Outros');

-- 2. Inserir Contas para o primeiro usuário encontrado
INSERT INTO conta (nome, tipo, valor, usuario_id)
SELECT 'Nubank', 'Conta Corrente', 3500.00, id FROM usuario LIMIT 1;

INSERT INTO conta (nome, tipo, valor, usuario_id)
SELECT 'Inter', 'Conta Corrente', 1200.50, id FROM usuario LIMIT 1;

INSERT INTO conta (nome, tipo, valor, usuario_id)
SELECT 'Carteira', 'Dinheiro', 450.00, id FROM usuario LIMIT 1;

-- 3. Inserir Transações (Muitos dados aleatórios para gráficos)

-- Variáveis auxiliares para IDs (MySQL não suporta variáveis globais diretas em scripts simples, usando subselects)

-- RECEITAS (Salários e Extras)
-- Mês Atual
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Salário Mensal', 5000.00, 'Receita', DATE_SUB(CURDATE(), INTERVAL 2 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Salário' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Freelance', 1200.00, 'Receita', DATE_SUB(CURDATE(), INTERVAL 10 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Outros' WHERE c.nome = 'Inter' LIMIT 1;

-- Mês Passado
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Salário Mensal', 5000.00, 'Receita', DATE_SUB(CURDATE(), INTERVAL 32 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Salário' WHERE c.nome = 'Nubank' LIMIT 1;

-- 2 Meses atrás
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Salário Mensal', 5000.00, 'Receita', DATE_SUB(CURDATE(), INTERVAL 62 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Salário' WHERE c.nome = 'Nubank' LIMIT 1;

-- DESPESAS (Variadas)

-- Alimentação (Várias compras)
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Supermercado Semanal', 450.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 1 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Padaria', 25.50, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 3 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Carteira' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Restaurante Jantar', 120.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 5 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Ifood Burger', 65.90, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 8 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Nubank' LIMIT 1;

-- Transporte
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Uber Trabalho', 15.90, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 2 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Transporte' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Abastecimento', 250.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 12 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Transporte' WHERE c.nome = 'Nubank' LIMIT 1;

-- Moradia
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Aluguel', 1800.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 5 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Moradia' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Conta de Luz', 150.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 15 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Moradia' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Internet', 120.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 10 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Moradia' WHERE c.nome = 'Nubank' LIMIT 1;

-- Lazer
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Cinema', 80.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 1 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Lazer' WHERE c.nome = 'Inter' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Assinatura Netflix', 55.90, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 20 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Lazer' WHERE c.nome = 'Nubank' LIMIT 1;

-- Saúde
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Farmácia', 85.50, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 4 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Saúde' WHERE c.nome = 'Carteira' LIMIT 1;

-- DADOS ANTIGOS (Para gráfico de evolução)
-- Mês Passado
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Supermercado Mês Passado', 900.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 35 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Aluguel Mês Passado', 1800.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 35 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Moradia' WHERE c.nome = 'Nubank' LIMIT 1;

-- 2 Meses atrás
INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Supermercado 2 Meses', 850.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 65 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Alimentação' WHERE c.nome = 'Nubank' LIMIT 1;

INSERT INTO transacao (descricao, valor, tipo, data, conta_id, categoria_id)
SELECT 'Viagem Feriado', 1200.00, 'Despesa', DATE_SUB(CURDATE(), INTERVAL 68 DAY), c.id, cat.id
FROM conta c JOIN categoria cat ON cat.nome = 'Lazer' WHERE c.nome = 'Inter' LIMIT 1;
