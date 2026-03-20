# gold-price-server

Spring Boot 3 service that wraps the EastMoney gold quote API and exposes a local REST interface.

## Run locally

```bash
mvn spring-boot:run
```

## Test API

```bash
curl http://localhost:8080/api/v1/gold/quote
```

## One-click Docker deploy

```bash
chmod +x deploy.sh
./deploy.sh
```

The Docker build performs the Maven package step inside the container, so deployment does not depend on your local Maven version.

By default Docker publishes the service on `http://localhost:18080`. You can override it with `HOST_PORT`.
