# URL Projeto\_Test

Projeto de encurtador de URLs em Java 8, Spring Boot, arquitetura hexagonal, JAX-RS, JPA/Hibernate, JDBC, JMS, Angular, Docker e CI/CD local.


## Arquitetura

```
Angular    
   |    
   v    
JAX-RS Resource (adapter inbound)    
   |    
   v    
Application Service    
   |    
   +--\\\\\> Port: ShortUrlRepository    
   |        |    
   |        v    
   |    JPA Adapter (Hibernate)    
   |    
   +--\\\\\> Port: ShortUrlEventPublisher    
            |    
            v    
        JMS Adapter
```

O domínio não conhece Spring, JPA, JMS ou JAX-RS.

## Como executar

### Backend

Requer JDK 8 e Maven.

```
mvn clean test    
mvn spring-boot:run
```

API:

```
POST http://localhost:8080/api/short-urls    
GET  http://localhost:8080/api/short-urls/\\\\\{code\\\\\}
```

Exemplo:

```
curl -X POST http://localhost:8080/api/short-urls \\\\\\\\    
  -H "Content-Type: application/json" \\\\\\\\    
  -d '\\\\\{"originalUrl":"https://www.example.com/produto/123"\\\\\}'
```

Resposta:

```
\\\\\{    
  "code": "aBc1234",    
  "shortUrl": "http://localhost:8080/api/short-urls/aBc1234",    
  "originalUrl": "https://www.example.com/produto/123"    
\\\\\}
```

Ao acessar `GET /api/short-urls/\\\\\{code\\\\\}`, a API responde HTTP 302 para a URL original.

### Angular

```
cd frontend    
npm install    
npm start
```

Abra `http://localhost:4200`.

### Docker

```
docker compose up --build
```

## Escolhas de design

1. O domínio foi mantido independente de frameworks.

2. A geração do código está em um serviço com método `synchronized`, atendendo ao requisito de processar uma geração por vez.

3. JPA/Hibernate é o mecanismo principal de persistência.

4. JDBC é exposto por um adapter de consulta simples, mantendo a tecnologia isolada na infraestrutura.

5. JMS publica um evento de criação sem acoplar o caso de uso ao broker.

6. JAX-RS é usado no adapter HTTP em vez de Spring MVC.

7. CDI API está presente porque faz parte do conjunto de tecnologias solicitado; a composição principal usa Spring Boot para manter uma integração estável com o restante da aplicação.

8. H2 é usado por padrão para execução local. A porta de persistência permite trocar por PostgreSQL/MySQL sem alterar o domínio.

## Como executar o teste da API

mvn test

"# Projeto_Hexagonal_Angular" 
