levantar DB, ejecuta en la raíz del proyecto:
docker-compose up -d

levantar API:
./mvnw spring-boot:run

Al hacer el post http://localhost:8081/api/auth/login
con este body JSON:
"username": "admin",
"password": "admin"

copia el token que te devuelve como respuesta para autenticar peticiones
