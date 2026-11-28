# Baozi Store API

API REST desenvolvida em **Java 17** e **Spring Boot 3.3.4** com **Spring Data JPA** e banco de dados relacional em memória **H2**, como parte do projeto **Baozi Store**.

**Autor:** Victor Ribeiro de Oliveira

## Estrutura do Projeto

- `src/main/java/com/baozistore/api/BaoziStoreApplication.java` — Classe principal da aplicação
- `src/main/java/com/baozistore/api/model/` — Entidades JPA (`Cliente`, `Produto`, `Pedido`)
- `src/main/java/com/baozistore/api/repository/` — Interfaces de acesso a dados (`ClienteRepository`, `ProdutoRepository`, `PedidoRepository`)
- `src/main/java/com/baozistore/api/controller/` — Controladores REST (`ClienteController`, `ProdutoController`, `PedidoController`)
- `src/main/resources/application.properties` — Configurações do Spring Boot e do H2

## Principais Endpoints

### Clientes (`/api/clientes`)
- `GET /api/clientes` — Lista todos os clientes
- `GET /api/clientes/{id}` — Busca cliente por ID
- `POST /api/clientes` — Cria um novo cliente
- `PUT /api/clientes/{id}` — Atualiza um cliente existente
- `DELETE /api/clientes/{id}` — Remove um cliente

### Produtos (`/api/produtos`)
- `GET /api/produtos` — Lista todos os produtos
- `GET /api/produtos/{id}` — Busca produto por ID
- `POST /api/produtos` — Cria um novo produto
- `PUT /api/produtos/{id}` — Atualiza um produto existente
- `DELETE /api/produtos/{id}` — Remove um produto

### Pedidos (`/api/pedidos`)
- `GET /api/pedidos` — Lista todos os pedidos
- `GET /api/pedidos/{id}` — Busca pedido por ID
- `POST /api/pedidos` — Cria um pedido validando cliente e produtos e calculando o valor total
- `DELETE /api/pedidos/{id}` — Remove um pedido

## Console do H2

Com a aplicação a correr em `http://localhost:8080`, o console do H2 fica acessível em `/h2-console`:
- **JDBC URL:** `jdbc:h2:mem:baozistoredb`
- **User Name:** `sa`
- **Password:** *(vazio)*
