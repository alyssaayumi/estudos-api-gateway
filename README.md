# Estudo: API Gateway com Spring Cloud Gateway

```
Cliente --> Gateway :8080 --/api/users/**---> user-service  :8081  (/users)
                          --/api/orders/**--> order-service :8082  (/orders)  [exige X-API-KEY]
```

Conceitos demonstrados:
- **Roteamento** por path (`gateway/src/main/resources/application.yml`)
- **Reescrita de path** (`/api/users` -> `/users`)
- **Filtro de resposta** (header `X-Served-Via`)
- **Filtro global de log** (`LoggingFilter`)
- **Autenticação centralizada** com API key (`ApiKeyFilter`)

## Como rodar (Java 17+ e Maven)

Em três terminais, na raiz do projeto:

```
mvn -pl user-service spring-boot:run
mvn -pl order-service spring-boot:run
mvn -pl gateway spring-boot:run
```

Ou rode as três classes `*Application` pelo IntelliJ.

## Testes

```
curl -i http://localhost:8080/api/users
curl -i http://localhost:8080/api/users/1
curl -i http://localhost:8080/api/orders                                  # 401
curl -i http://localhost:8080/api/orders -H "X-API-KEY: minha-chave-secreta"   # 200
```

Pare o `user-service` e chame `/api/users` para ver o gateway retornar erro (503/500) enquanto `/api/orders` continua funcionando.
