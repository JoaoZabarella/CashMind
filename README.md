# CashMind - Controle Financeiro Pessoal

Sistema de controle financeiro pessoal desenvolvido em Spring Boot e Thymeleaf.

## Tecnologias

- **Backend**: Spring Boot 3.x, Spring Security (JWT), Spring Data JPA, Flyway, PostgreSQL.
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript, Chart.js.
- **Banco de Dados**: PostgreSQL.

## Configuração

1.  **Banco de Dados**:
    - Certifique-se de ter o PostgreSQL rodando.
    - Crie um banco de dados chamado `cashmind_db`.
    - As credenciais padrão são `postgres` / `postgres`. Se necessário, altere no arquivo `src/main/resources/application.yml`.

2.  **Execução**:
    - Execute o comando `mvn spring-boot:run` na raiz do projeto.
    - Acesse `http://localhost:8080` no navegador.

## Funcionalidades

- **Autenticação**: Login com JWT, Refresh Token.
- **Dashboard**: Visão geral do saldo, receitas, despesas e gráficos.
- **Transações**: CRUD completo de receitas e despesas.
- **Relatórios**: Filtros avançados, gráficos e exportação para PDF/Excel.

## Estrutura do Projeto

- `src/main/java/br/com/senacsp/cashmind`: Código fonte Java.
- `src/main/resources/templates`: Templates Thymeleaf.
- `src/main/resources/static`: Arquivos estáticos (CSS, JS, Imagens).
- `src/main/resources/db/migration`: Scripts de migração do banco de dados.
