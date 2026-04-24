
# Keycloak Basic API (Test with REST)

This project lets you:
- Run Keycloak with Docker
- Create a realm + client
- Get an access token
- Call a secured Spring Boot API

## Quick Start

### 1) Start Keycloak
```
docker compose up -d
```
Open: http://localhost:8080  
Admin: admin / admin

### 2) Setup in Keycloak
- Create Realm: `demo`
- Create Client: `api-client`
  - Client type: OpenID Connect
  - Access Type: Public (or Confidential if you prefer)
  - Valid redirect URIs: `*`
- Create User:
  - Username: `test`
  - Password: `test` (disable temporary)

### 3) Run Spring Boot app
```
mvn spring-boot:run
```

### 4) Get token (Resource Owner Password Grant - for testing)
```
curl -X POST http://localhost:8080/realms/demo/protocol/openid-connect/token \
 -H "Content-Type: application/x-www-form-urlencoded" \
 -d "client_id=api-client" \
 -d "grant_type=password" \
 -d "username=test" \
 -d "password=test"
```

Copy `access_token`.

### 5) Call secured API
```
curl http://localhost:8081/api/hello \
 -H "Authorization: Bearer <access_token>"
```

You should get: `Hello, secured world!`

---

## What this teaches
- How Keycloak issues JWT
- How a Spring Boot API validates JWT
- How to call secured endpoints with Bearer token
