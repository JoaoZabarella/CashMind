-- Dados de teste para o CashMind
-- Execute este script AFTER criar um usuário na aplicação

-- Insere contas de exemplo
-- IMPORTANTE: Substitua 1 pelo ID do seu usuário criado
INSERT INTO conta (nome, tipo, valor, usuario_id) VALUES
('Nubank', 'Conta Corrente', 5000.00, 1),
('Carteira', 'Conta Corrente', 500.00, 1),
('Poupança', 'Conta Corrente', 10000.00, 1);

-- Insere transações de exemplo (últimos 3 meses)
-- IMPORTANTE: Substitua os IDs de conta conforme necessário
INSERT INTO transacao (tipo, descricao, valor, data, conta_id, categoria_id) VALUES
-- Receitas
('Receita', 'Salário Novembro', 5000.00, '2025-11-01', 1, 1),
('Receita', 'Freelance', 1500.00, '2025-11-15', 1, 1),
('Receita', 'Salário Outubro', 5000.00, '2025-10-01', 1, 1),

-- Despesas - Moradia
('Despesa', 'Aluguel Novembro', 1500.00, '2025-11-05', 1, 2),
('Despesa', 'Aluguel Outubro', 1500.00, '2025-10-05', 1, 2),
('Despesa', 'Condomínio', 350.00, '2025-11-10', 1, 2),

-- Despesas - Alimentação
('Despesa', 'Supermercado', 800.00, '2025-11-08', 1, 3),
('Despesa', 'Restaurante', 250.00, '2025-11-12', 1, 3),
('Despesa', 'Delivery', 180.00, '2025-11-18', 1, 3),

-- Despesas - Transporte
('Despesa', 'Gasolina', 300.00, '2025-11-07', 1, 4),
('Despesa', 'Uber', 120.00, '2025-11-14', 1, 4),

-- Despesas - Lazer
('Despesa', 'Cinema', 60.00, '2025-11-16', 1, 5),
('Despesa', 'Academia', 150.00, '2025-11-01', 1, 5),

-- Despesas - Saúde
('Despesa', 'Farmácia', 85.00, '2025-11-11', 1, 6),
('Despesa', 'Médico', 200.00, '2025-11-20', 1, 6),

-- Despesas - Educação
('Despesa', 'Curso Online', 99.00, '2025-11-03', 1, 7),
('Despesa', 'Livros', 150.00, '2025-11-09', 1, 7);

-- Atualizar saldos das contas
UPDATE conta SET valor = 5000.00 - (1500 + 350 + 800 + 250 + 180 + 300 + 120 + 60 + 150 + 85 + 200 + 99 + 150) + (5000 + 1500) WHERE id = 1;
UPDATE conta SET valor = 500.00 WHERE id = 2;
UPDATE conta SET valor = 10000.00 WHERE id = 3;
