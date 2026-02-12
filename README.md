# Backend - E-commerce API

API REST para una aplicación de e-commerce construida con Spring Boot y React. Proporciona endpoints para la gestión de productos.

## 🛠 Stack tecnológico

- **Java 21**
- **Spring Boot 3.5.0**
- **Spring Data JPA** – acceso a datos
- **Spring Web** – API REST
- **MySQL 8** – base de datos
- **Lombok** – reducción de boilerplate
- **Maven** – gestión de dependencias

## 📁 Estructura del proyecto

```
backend/
├── src/main/java/com/ecommerce/backend/
│   ├── BackendApplication.java       # Punto de entrada
│   ├── config/
│   │   └── CorsConfig.java           # Configuración CORS para el frontend
│   ├── controller/
│   │   └── productController.java    # Endpoints REST de productos
│   ├── model/
│   │   └── product.java              # Entidad Producto
│   └── repository/
│       └── productRepository.java    # Acceso a datos JPA
├── src/main/resources/
│   └── application.properties        # Configuración de la aplicación
└── pom.xml                           # Dependencias Maven
```

## ⚙️ Requisitos previos

- **Java 21** o superior
- **Maven 3.9+**
- **MySQL 8** ejecutándose localmente

## 🗄️ Configuración de la base de datos

1. Crea la base de datos en MySQL:

```sql
CREATE DATABASE ecommerce;
```

2. Edita `src/main/resources/application.properties` con tus credenciales:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

La tabla `productos` se crea automáticamente al iniciar la aplicación (`ddl-auto=update`).

## 🚀 Ejecución

### Con Maven Wrapper

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

El servidor se iniciará por defecto en **http://localhost:8080**.

## 📡 API REST

Base URL: `http://localhost:8080/api/productos`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/productos` | Lista todos los productos |
| POST | `/api/productos` | Crea un nuevo producto |
| DELETE | `/api/productos/{id}` | Elimina un producto por ID |

### Modelo de Producto

| Campo  | Tipo    | Descripción      |
|--------|---------|------------------|
| id     | Long    | Identificador (auto) |
| nombre | String  | Nombre del producto  |
| precio | Double  | Precio              |
| talla  | String  | Talla (opcional)    |
| stock  | int     | Cantidad en stock   |

## 🔒 CORS

La API permite peticiones desde `http://localhost:5173` (frontend con Vite). Para otros orígenes, modifica `CorsConfig.java` y/o `application.properties`.


## 📄 Licencia

Proyecto educativo para desarrollo fullstack (Spring Boot + React).
