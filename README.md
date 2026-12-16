# E-commerce API

API REST de uma loja virtual: cadastro de usuários, produtos e categorias, avaliações de produtos e pedidos com acompanhamento de status.

## Tecnologias

![Java](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.2-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

- Java 17 e Spring Boot 3
- Spring Web e Spring Data JPA
- MySQL
- Lombok e ModelMapper (conversão entre entidades e DTOs)

## Modelo

- **Usuário** faz **pedidos**
- **Pedido** tem itens (`ItemPedido`) e um status: `PENDENTE`, `EM_PROCESSAMENTO`, `ENVIADO` ou `ENTREGUE`
- **Produto** tem nome, descrição, preço, quantidade em estoque e **categoria**
- **Avaliação** liga um usuário a um produto

Entrada e saída da API usam DTOs separados (`PostDTO` e `GetDTO`) para não expor as entidades.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/user` | Cadastra usuário |
| `PATCH` | `/user/{userId}/password?senha=` | Altera a senha |
| `PATCH` | `/user/{userId}/name?nome=` | Altera o nome |
| `POST` | `/user/{userId}/order?quantidade=` | Adiciona um item ao pedido do usuário |
| `POST` | `/product` | Cadastra produto |
| `POST` | `/product/categories` | Cadastra categoria |
| `POST` | `/product/{userId}/reviews` | Avalia um produto |

## Respostas de erro

| Código | Quando |
| --- | --- |
| `404` | Usuário ou produto informado não existe |
| `400` | Dados inválidos, quantidade menor ou igual a zero ou estoque insuficiente |

## Como rodar

Pré-requisitos: Java 17 e MySQL rodando em `localhost:3306` (usuário e senha `root`, ou ajuste em `application.properties`).

Se você tiver Docker, dá para subir o MySQL com um comando:

```bash
docker compose up -d
```

Depois, rode a aplicação:

```bash
./mvnw spring-boot:run
```

O banco `e-commerce` é criado automaticamente e a API sobe em `http://localhost:8089`.

---

Desenvolvido por [Heloísa Fogaça](https://github.com/heloisaFogaca).
