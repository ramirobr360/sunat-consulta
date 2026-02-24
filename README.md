# Sunat-Consulta

Microservicio Spring Boot para consultar RUCs en la API de Decolecta (SUNAT) usando OpenFeign, con manejo de errores, persistencia JPA y registro de historial de consultas.

## Tecnologías
- Java 17
- Spring Boot 4.x
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL
- OpenFeign

## Requisitos previos
- Java 17 instalado
- PostgreSQL corriendo en local (puerto 5432)
- Variable de entorno DECOLECTA_TOKEN configurada

## Configuración

### 1) Base de datos
Crear una base de datos en PostgreSQL (ejemplo: academia2).

En src/main/resources/application.properties:
- spring.datasource.url=jdbc:postgresql://localhost:5432/academia2
- spring.datasource.username=postgres
- spring.datasource.password=admin

Nota: el proyecto usa spring.jpa.hibernate.ddl-auto=update, por lo que las tablas se crean/actualizan automáticamente al iniciar.

### 2) Token de Decolecta (obligatorio)
El token NO debe estar hardcodeado. Se obtiene desde la variable de entorno DECOLECTA_TOKEN.

Windows (PowerShell):
1) Setear variable (persistente):
   setx DECOLECTA_TOKEN "TU_TOKEN_AQUI"

2) Cerrar y abrir nuevamente la terminal/IntelliJ (para que cargue la variable).

Verificar:
echo $Env:DECOLECTA_TOKEN

## Cómo correr el proyecto

### Opción A: IntelliJ
- Abrir el proyecto (carpeta donde está pom.xml)
- Ejecutar la clase:
  src/main/java/com/demo/sunat/SunatConsultaApplication.java

### Opción B: Terminal (Maven Wrapper)
Desde la raíz del proyecto:
- Windows:
  .\mvnw.cmd spring-boot:run

## Endpoints

### 1) Consultar RUC y guardar/actualizar Company + registrar Consulta
GET /api/sunat/ruc/{ruc}

- Valida que el RUC tenga exactamente 11 dígitos.
- Llama a Decolecta vía OpenFeign.
- Si éxito: guarda/actualiza Company y registra Consulta SUCCESS.
- Si error: registra Consulta ERROR y devuelve un mensaje controlado.

### 2) Ver historial de consultas por RUC
GET /api/sunat/ruc/{ruc}/consultas

Devuelve lista de consultas ordenada desc por fecha.

## Pruebas (curl / Postman)

Nota importante: en Windows PowerShell usar curl.exe (no curl a secas) para evitar el alias Invoke-WebRequest.

### Caso 1: RUC válido (SUCCESS)
curl.exe -i "http://localhost:8080/api/sunat/ruc/20601030013"

Respuesta esperada:
- HTTP 200
- JSON con datos de Company y arreglo consultas

### Caso 2: Historial por RUC
curl.exe -i "http://localhost:8080/api/sunat/ruc/20601030013/consultas"

Respuesta esperada:
- HTTP 200
- JSON array de ConsultaResponse ordenado desc

### Caso 3: RUC inválido (ERROR 400)
curl.exe -i "http://localhost:8080/api/sunat/ruc/123"

Respuesta esperada:
- HTTP 400
- Body:
  { "message": "RUC debe tener exactamente 11 dígitos" }

## Evidencias (postman)

![1.png](sunat-consulta/img/1.png)
![2.png](sunat-consulta/img/2.png)
![3.png](sunat-consulta/img/3.png)
![4bd.png](sunat-consulta/img/4bd.png)
![5bd.png](sunat-consulta/img/5bd.png)
![6.png](sunat-consulta/img/6.png)
![7.png](sunat-consulta/img/7.png)
![8.png](sunat-consulta/img/8.png)
![curl.png](sunat-consulta/img/curl.png)
