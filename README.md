# API de cálculo del mayor k

Dados `x`, `y` y `n`, devuelve el mayor entero `k` entre 0 y `n` cuyo resto al dividir entre `x` es `y`. Guarda cada consulta en MySQL. El cálculo es directo: `k = n - (n - y) mod x`.

## Puesta en marcha

Requiere Java 17 y MySQL.

```bash
export DB_PASSWORD=...
./mvnw spring-boot:run
```

```bash
curl -X POST localhost:8080/api/valores -H 'Content-Type: application/json' -d '{"x":7,"y":5,"n":12345}'
```

`GET /api/valores` lista las consultas guardadas.

## Pruebas

`./mvnw test` (usa una base de datos en memoria).
