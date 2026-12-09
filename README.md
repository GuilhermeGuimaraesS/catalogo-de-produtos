# Catálogo de Produtos — API

API REST para cadastrar, consultar, atualizar e excluir produtos, contemplando validações de negócio, filtros, paginação e ordenação.

## Modelo de Produto
Cada produto possui:
- `id`: identificador único gerado pelo banco durante o cadastro
- `codigo`: código único gerado pela aplicação após validar os dados inseridos 
- `nome`: nome do produto (obrigatório)
- `marca`: marca do produto (obrigatória)
- `categoria`: categoria do produto (obrigatório)
- `preco`: preço do produto (obrigatório e maior que zero)
- `registradoEm`: data e horário do registro gerado pelo banco

## Regras de Negócio e Critérios de Aceite
- **Criação (`201 Created`):** exige `nome`, `marca` e `categoria` preenchidos e `preco > 0`; rejeita entradas inválidas e nomes que já estejam cadastrados.
- **Consulta, atualização e exclusão:** opera sobre produtos existentes e retorna `404 Not Found` quando o `codigo` não existe.
- **Listagem avançada:** suporta filtro por categoria, paginação e ordenação por `nome` ou `preco`.

## Endpoints
- `POST /produtos` — Cadastra um novo produto
- `GET /produtos` — Lista produtos (com filtro por categoria, paginação e ordenação)
- `GET /produtos/{codigo}` — Busca um produto pelo código
- `PUT /produtos/{codigo}` — Atualiza os dados de um produto existente
- `DELETE /produtos/{codigo}` — Remove um produto existente

## Tratamento de Exceções
Os erros da API são centralizados por meio de um handler global (`@RestControllerAdvice`), garantindo respostas HTTP padronizadas:
- **`400 Bad Request`:** falhas de validação nos campos obrigatórios, preço inválido (`<= 0`) ou parâmetros de filtro/ordenação incorretos.
- **`404 Not Found`:** tentativa de consulta, atualização ou exclusão de um `codigo` inexistente.
- **`409 Conflict`:** tentativa de cadastrar um produto com nome já existente (`EntityRegisteredException`).

## Tecnologias Utilizadas
- **Java 21**
- **Spring Boot** (Spring Web, Bean Validation, Spring Data JPA e tratamento global de exceções com `@RestControllerAdvice`)
- **PostgreSQL** rodando na porta `5432`
- **Maven**
- **Swagger/OpenAPI**
- **BrunoAPI**

## Como Executar o Projeto
1. Clone o repositório:
   ```bash
   git clone https://github.com/GuilhermeGuimaraesS/catalogo-de-produtos.git
   cd catalogo-de-produtos
   ```
2. Crie o banco de dados no PostgreSQL
   ```sql
   CREATE DATABASE catalogo;
   ```
3. Execute a aplicação
   ```bash
   ./mvnw spring-boot:run
   ```
4. Acesse a API e a documentação:
   ```
   Base URL: http://localhost:8000
   Swagger UI: http://localhost:8000/swagger-ui/index.html
   ```
