# Foro Hub API (Spring Boot)

API REST para gestionar **tópicos** de un foro (CRUD completo) con **autenticación JWT**.
Pensado para bootstrapear tu desafío en 3 semanas.

## Requisitos
- Java 17
- Maven 3.9+

## Ejecutar
```bash
mvn spring-boot:run
```
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:forohubdb`)

Usuario semilla:
- **username**: `admin`
- **password**: `admin123`

## Endpoints

### Auth
- `POST /api/auth/register` → {username, password} → token
- `POST /api/auth/login` → {username, password} → token

### Tópicos (público GET, resto requiere Bearer token)
- `POST /api/topics` → crear
- `GET /api/topics` → listar paginado (?page=0&size=10&sort=createdAt,desc)
- `GET /api/topics/{id}` → detalle
- `PUT /api/topics/{id}` → actualizar
- `DELETE /api/topics/{id}` → eliminar

### Ejemplo de uso con curl
```bash
# Login
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login -H 'Content-Type: application/json' -d '{"username":"admin","password":"admin123"}' | jq -r .token)

# Crear tópico
curl -X POST http://localhost:8080/api/topics -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"title":"Duda Spring","message":"¿Cómo valido DTOs?","author":"Juan","course":"Spring"}'
```

## Validaciones
- `title` (<=120), `message` (<=4000), `author` (<=80), `course` (<=80) son obligatorios.
- Manejo de errores de validación y de recursos no encontrados.

## Capas
- **Controller** → recibe/retorna DTOs
- **Service** → reglas de negocio
- **Repository** → JPA

## Seguridad
- Spring Security + JWT (HS256)
- `GET /api/topics/**` es público; crear/editar/borrar requiere token.
- Cambia `security.jwt.secret` en `application.yml` para producción.

## Trello (flujo sugerido)
Listas: **Listos para iniciar**, **En Desarrollo**, **Pausado**, **Concluido**.
Importa `trello_backlog.csv` como CSV a Trello para generar tarjetas iniciales.

## Despliegue
- Cambia H2 por PostgreSQL actualizando `spring.datasource`.
- Ajusta CORS si consumirás desde frontends externos.

---
© 2025-08-17
