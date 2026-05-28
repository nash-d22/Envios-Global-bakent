# 🚀 GUÍA DE INTEGRACIÓN BACKEND-FRONTEND | Envios Global

## 📋 Resumen de Cambios Realizados

Se han configurado los repositorios backend (Spring Boot) y frontend (React + Vite) para comunicarse correctamente mediante una API REST.

---

## 🔧 CONFIGURACIÓN DEL BACKEND (Spring Boot)

### 1. **Controladores Actualizados**
Todos los controladores ahora usan rutas con prefijo `/api`:

- `POST/GET/PUT/DELETE /api/usuarios` → Gestión de usuarios
- `POST/GET/PUT/DELETE /api/orden` → Gestión de órdenes
- `POST/GET/PUT/DELETE /api/paquete` → Gestión de paquetes
- `POST/GET/PUT/DELETE /api/entrega` → Gestión de entregas
- `POST/GET/PUT/DELETE /api/ruta` → Gestión de rutas
- `POST/GET/PUT/DELETE /api/asignacion` → Gestión de asignaciones
- `POST/GET/PUT/DELETE /api/calificacion` → Gestión de calificaciones

### 2. **Configuración CORS**
Se ha creado `CorsConfig.java` con configuración centralizada:

```java
- Permite origen: http://localhost:5173 (Vite Dev)
- Permite origen: http://localhost:3000 (React Dev)
- Métodos: GET, POST, PUT, DELETE, PATCH, OPTIONS
- Credenciales: Habilitadas
- Cache preflight: 1 hora
```

### 3. **application.properties**
Configuración actual (IMPORTANTE):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/envios_global
spring.datasource.username=root
spring.datasource.password=
```

**⚠️ Asegúrate de:**
- Tener MySQL corriendo en `localhost:3306`
- Base de datos `envios_global` creada
- Puerto del backend: `8080` (por defecto)

---

## 🎨 CONFIGURACIÓN DEL FRONTEND (React + Vite)

### 1. **Instalación de Dependencias**
```bash
npm install
# o
yarn install
```

### 2. **Archivo de Configuración de API**
Se proporciona `FRONTEND_CONFIG_API.js` con:
- Clase `ApiService` para peticiones HTTP
- Endpoints centralizados
- Manejo de errores

**Integración en tu proyecto:**
```bash
# Copiar el archivo a tu proyecto frontend
cp FRONTEND_CONFIG_API.js tu-proyecto-frontend/src/config/api.js
```

### 3. **Variables de Entorno**
Crear archivo `.env` en la raíz del frontend:

```env
VITE_API_BASE_URL=http://localhost:8080/api
VITE_ENVIRONMENT=development
```

### 4. **Ejemplo de Uso en Componentes**

```javascript
import { API_ENDPOINTS, ApiService } from '@/config/api';

// Listar usuarios
async function fetchUsuarios() {
  try {
    const data = await ApiService.get(API_ENDPOINTS.usuarios.listar);
    console.log(data);
  } catch (error) {
    console.error('Error:', error);
  }
}

// Crear usuario
async function crearUsuario(userData) {
  try {
    const response = await ApiService.post(
      API_ENDPOINTS.usuarios.crear,
      userData
    );
    console.log('Usuario creado:', response);
  } catch (error) {
    console.error('Error al crear:', error);
  }
}

// Actualizar usuario
async function actualizarUsuario(id, userData) {
  try {
    const response = await ApiService.put(
      API_ENDPOINTS.usuarios.actualizar,
      { ...userData, id }
    );
  } catch (error) {
    console.error('Error al actualizar:', error);
  }
}

// Eliminar usuario
async function eliminarUsuario(id) {
  try {
    await ApiService.delete(API_ENDPOINTS.usuarios.eliminar(id));
  } catch (error) {
    console.error('Error al eliminar:', error);
  }
}
```

---

## 📡 ESTRUCTURA DE ENDPOINTS

### Usuarios
```
GET    /api/usuarios                    - Listar todos
POST   /api/usuarios                    - Crear nuevo
GET    /api/usuarios/{id}               - Obtener por ID
GET    /api/usuarios/nombre/{nombre}    - Buscar por nombre
PUT    /api/usuarios/{id}               - Actualizar
DELETE /api/usuarios/{id}               - Eliminar
```

### Órdenes
```
GET    /api/orden                - Listar todos
POST   /api/orden                - Crear nueva
GET    /api/orden/{id}           - Obtener por ID
PUT    /api/orden/{id}           - Actualizar
DELETE /api/orden/{id}           - Eliminar
```

### Paquetes
```
GET    /api/paquete              - Listar todos
POST   /api/paquete              - Crear nuevo
GET    /api/paquete/{id}         - Obtener por ID
PUT    /api/paquete/{id}         - Actualizar
DELETE /api/paquete/{id}         - Eliminar
```

### Entregas
```
GET    /api/entrega              - Listar todos
POST   /api/entrega              - Crear nueva
GET    /api/entrega/{id}         - Obtener por ID
PUT    /api/entrega/{id}         - Actualizar
DELETE /api/entrega/{id}         - Eliminar
```

### Rutas
```
GET    /api/ruta                 - Listar todos
POST   /api/ruta                 - Crear nueva
GET    /api/ruta/{id}            - Obtener por ID
PUT    /api/ruta/{id}            - Actualizar
DELETE /api/ruta/{id}            - Eliminar
```

### Asignaciones
```
GET    /api/asignacion           - Listar todos
POST   /api/asignacion           - Crear nueva
GET    /api/asignacion/{id}      - Obtener por ID
PUT    /api/asignacion/{id}      - Actualizar
DELETE /api/asignacion/{id}      - Eliminar
```

### Calificaciones
```
GET    /api/calificacion         - Listar todos
POST   /api/calificacion         - Crear nueva
GET    /api/calificacion/{id}    - Obtener por ID
PUT    /api/calificacion/{id}    - Actualizar
DELETE /api/calificacion/{id}    - Eliminar
```

---

## 🚀 PASOS PARA INICIAR

### Backend (Spring Boot)

```bash
cd tu-ruta/Envios-Global-bakent/proyecto

# Limpiar y construir
mvn clean compile

# Ejecutar
mvn spring-boot:run

# O si usas IDE (IntelliJ, Eclipse, VS Code)
# Click derecho → Run as → Spring Boot App
```

**Verifica que esté corriendo:**
- URL: http://localhost:8080
- Swagger (si está configurado): http://localhost:8080/swagger-ui.html

### Frontend (React + Vite)

```bash
cd tu-ruta/enviosglobal

# Instalar dependencias
npm install

# Ejecutar en desarrollo
npm run dev

# En navegador:
http://localhost:5173
```

---

## ✅ PRUEBAS DE CONECTIVIDAD

### 1. Desde Terminal (Backend corriendo)
```bash
# Listar usuarios
curl http://localhost:8080/api/usuarios

# Crear usuario (POST)
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nombreUsuario": "test",
    "email": "test@example.com",
    "contraseña": "123456"
  }'
```

### 2. Desde Frontend
Abre la consola del navegador (F12) y prueba:

```javascript
// En la consola del navegador
fetch('http://localhost:8080/api/usuarios')
  .then(res => res.json())
  .then(data => console.log(data))
  .catch(err => console.error(err));
```

### 3. Con Postman o Insomnia
- Importar colección de API
- Base URL: `http://localhost:8080/api`
- Probar cada endpoint

---

## 🐛 SOLUCIÓN DE PROBLEMAS

### Error: CORS bloqueado
**Síntoma:** `Access to XMLHttpRequest blocked by CORS policy`

**Solución:**
1. Verifica que el backend esté corriendo
2. Revisa `CorsConfig.java` está en el classpath
3. Reinicia el backend
4. El puerto del frontend debe ser `5173` o `3000`

### Error: No encuentra la base de datos
**Síntoma:** `Cannot get a connection, pool error Timeout waiting for idle object`

**Solución:**
1. Verifica MySQL corriendo: `mysql -u root -p`
2. Crea la BD: `CREATE DATABASE envios_global;`
3. Revisa credenciales en `application.properties`

### Error: Puerto 8080 ya en uso
**Síntoma:** `Bind exception: Address already in use`

**Solución:**
```bash
# Encuentra el proceso usando puerto 8080
lsof -i :8080

# O cambia el puerto en application.properties:
server.port=8081
```

### Error: "Cannot resolve symbol"
**Síntoma:** Errores de compilación en IDE

**Solución:**
1. Maven → Reload Projects
2. Limpia cachés: `mvn clean`
3. Reconstruye: `mvn compile`

---

## 📦 ESTRUCTURA FINAL

```
Envios-Global-bakent/
├── proyecto/
│   ├── src/main/java/com/proyecto/proyecto/
│   │   ├── Config/
│   │   │   └── CorsConfig.java (NUEVO)
│   │   ├── Controlador/
│   │   │   ├── CUsuario.java (✅ Actualizado)
│   │   │   ├── COrden.java (✅ Actualizado)
│   │   │   ├── CPaquete.java (✅ Actualizado)
│   │   │   ├── CEntrega.java (✅ Actualizado)
│   │   │   ├── CRuta.java (✅ Actualizado)
│   │   │   ├── CAsignacion.java (✅ Actualizado)
│   │   │   └── CCalificacion.java (✅ Actualizado)
│   │   ├── Modelo/
│   │   ├── Repositorio/
│   │   └── Servicio/
│   └── resources/
│       └── application.properties (✅ Configurado)
├── .env.frontend.example (NUEVO)
└── FRONTEND_CONFIG_API.js (NUEVO)

enviosglobal/
├── src/
│   ├── components/
│   ├── config/
│   │   └── api.js (COPIAR AQUI)
│   └── pages/
├── .env (CREAR)
└── vite.config.js
```

---

## 🔐 Mejoras de Seguridad (Producción)

Para ambiente de producción, considera:

1. **CORS más restrictivo:**
```java
.allowedOrigins("https://tudominio.com")
```

2. **Variables de entorno:**
```properties
spring.datasource.password=${DB_PASSWORD}
server.port=${SERVER_PORT}
```

3. **Autenticación JWT:**
- Añade Spring Security
- Implementa tokens JWT
- Protege endpoints

4. **HTTPS:**
- Configura certificados SSL
- Redirige HTTP → HTTPS

---

## 📚 REFERENCIAS

- [Spring Boot CORS](https://spring.io/guides/gs/rest-service-cors/)
- [React Fetch API](https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API)
- [Vite Env Variables](https://vitejs.dev/guide/env-and-mode)
- [REST Best Practices](https://restfulapi.net/)

---

## 📞 SOPORTE

Si encuentras problemas:
1. Revisa los logs del backend: `mvn spring-boot:run`
2. Abre la consola del navegador (F12) → Network tab
3. Verifica la conectividad entre puertos
4. Consulta los archivos de error generados

---

**✨ ¡Integración completada! Ahora puedes comenzar a desarrollar tu aplicación.**

