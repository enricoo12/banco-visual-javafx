# Banco Visual (JavaFX + MySQL)

Aplicação bancária desktop (Login, Cadastro e Dashboard) construída com **Java**, **JavaFX** e **MySQL**. O projeto utiliza arquitetura **DAO**, interface em tema escuro customizado com CSS, credenciais protegidas por variáveis de ambiente e **transações atômicas via JDBC** (`commit` / `rollback`).

## Funcionalidades

- **Autenticação e Cadastro:** criação de contas com validação de maioridade, validação de e-mail via Regex (com limite de 50 caracteres), limpeza de espaços (`.trim()`) e tratamento de e-mail duplicado (erro `1062` do MySQL).
- **Dashboard Interativo:** visualização de saldo atual, saudação personalizada e histórico de transações em tempo real (`TableView`).
- **Saques e Depósitos Seguros:** validação de valores negativos e saldo insuficiente, com atualização de saldo e registro de extrato executados dentro da mesma transação JDBC.
- **Exclusão de Conta:** confirmação via diálogo antes da remoção definitiva do perfil e de seus extratos (`ON DELETE CASCADE`).
- **Interface Dark Mode:** estilização consistente via CSS com botões customizados por ação.

## Tecnologias Utilizadas

- **Java** (OpenJDK)
- **JavaFX** (FXML + CSS)
- **Apache Maven**
- **MySQL** & **JDBC** (`mysql-connector-j`)

## Estrutura do Banco de Dados

Antes de executar o projeto, crie o banco de dados e as tabelas abaixo no MySQL:

```sql
CREATE DATABASE IF NOT EXISTS banco_visual;
USE banco_visual;

CREATE TABLE contas (
    id INT NOT NULL AUTO_INCREMENT,
    titular VARCHAR(100) NOT NULL,
    saldo DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    idade INT NOT NULL DEFAULT 18,
    usuario VARCHAR(50) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_contas_usuario (usuario),
    CONSTRAINT chk_contas_saldo CHECK (saldo >= 0),
    CONSTRAINT chk_contas_idade CHECK (idade >= 18)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE extratos (
    id INT NOT NULL AUTO_INCREMENT,
    usuario_dono VARCHAR(50) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    valor DECIMAL(10, 2) NOT NULL,
    descricao VARCHAR(255),
    data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_extratos_usuario (usuario_dono),
    CONSTRAINT chk_extratos_valor CHECK (valor > 0),
    CONSTRAINT fk_extratos_usuario
        FOREIGN KEY (usuario_dono)
        REFERENCES contas (usuario)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
```

## Configuração de Variáveis de Ambiente

A classe `Conexao.java` não armazena senhas no código-fonte. Para rodar a aplicação localmente, configure as três variáveis de ambiente abaixo no seu sistema operacional ou nas **Run Configurations** da sua IDE:

| Variável | Exemplo de Valor |
| :--- | :--- |
| `DB_URL` | `jdbc:mysql://localhost:3306/banco_visual` |
| `DB_USER` | `root` |
| `DB_PASS` | `sua_senha_aqui` |

## Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/enricoo12/banco-visual-javafx.git
   ```
2. Execute o script SQL acima no seu MySQL Workbench.
3. Configure as variáveis de ambiente (`DB_URL`, `DB_USER` e `DB_PASS`).
4. Abra o projeto na sua IDE (IntelliJ IDEA, Eclipse ou VS Code) e aguarde o Maven baixar as dependências.
5. Execute a classe `HelloApplication`.
