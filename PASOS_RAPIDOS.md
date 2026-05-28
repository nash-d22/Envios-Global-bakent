# ⚡ PASOS RÁPIDOS PARA CONECTAR BACKEND + FRONTEND

## 📋 CHECKLIST FINAL

### Paso 1: Backend - Instalar dependencias y compilar
```bash
cd proyecto
mvn clean install
```

### Paso 2: Backend - Iniciar servidor Spring Boot
```bash
mvn spring-boot:run
```
✅ Verifica en: http://localhost:8080/api/usuarios
(Debería devolver JSON)

---

### Paso 3: Frontend - Crear archivo `.env`
En la raíz de tu proyecto `enviosglobal/`:
```
VITE_API_BASE_URL=http://localhost:8080/api
VITE_ENVIRONMENT=development
```

### Paso 4: Frontend - Copiar configuración de API
```bash
# Copiar el archivo de configuración proporcionado
cp ../FRONTEND_CONFIG_API.js src/config/api.js

# Si no existe la carpeta, crearla:
mkdir -p src/config
cp ../FRONTEND_CONFIG_API.js src/config/api.js
```

### Paso 5: Frontend - Instalar dependencias
```bash
npm install
```

### Paso 6: Frontend - Iniciar servidor Vite
```bash
npm run dev
```
✅ Abre en navegador: http://localhost:5173

---

### Paso 7: Prueba rápida de conexión
En tu componente React, prueba:

```javascript
import { API_ENDPOINTS, ApiService } from '@/config/api';

// En cualquier componente o useEffect:
async function probarConexion() {
  try {
    const usuarios = await ApiService.get(API_ENDPOINTS.usuarios.listar);
    console.log('✅ Conexión exitosa:', usuarios);
  } catch (error) {
    console.error('❌ Error de conexión:', error);
  }
}

probarConexion();
```

---

## 🔍 VERIFICACIONES IMPORTANTES

- [ ] MySQL está corriendo: `mysql -u root -p`
- [ ] Base de datos existe: `mysql> SHOW DATABASES;` (debe listar `envios_global`)
- [ ] Backend en puerto 8080: `http://localhost:8080`
- [ ] Frontend en puerto 5173: `http://localhost:5173`
- [ ] Archivo `.env` creado en frontend
- [ ] Archivo `src/config/api.js` existe en frontend
- [ ] Console del navegador sin errores CORS

---

## 📦 ARCHIVOS GENERADOS PARA TI

✅ **Backend:**
- `src/main/java/com/proyecto/proyecto/Config/CorsConfig.java` (Configuración CORS)
- `src/main/java/com/proyecto/proyecto/Controlador/C*.java` (Controladores actualizados)

✅ **Frontend (proporcionar al proyecto):**
- `FRONTEND_CONFIG_API.js` → Copiar a `src/config/api.js`
- `.env.frontend.example` → Copiar a `.env`
- `EJEMPLO_COMPONENTE_REACT.jsx` → Referencia de uso

✅ **Documentación:**
- `GUIA_INTEGRACION_COMPLETA.md` → Guía completa
- `PASOS_RAPIDOS.md` → Este archivo

---

## 🆘 ERRORES COMUNES Y SOLUCIONES

### ❌ "CORS policy: No 'Access-Control-Allow-Origin' header"
**Solución:**
1. Verifica backend corriendo en puerto 8080
2. Recarga la página del navegador (Ctrl+Shift+R)
3. Asegúrate que CorsConfig.java esté presente

### ❌ "Cannot GET /api/usuarios"
**Solución:**
1. Verifica que los controladores estén usando `@RequestMapping("/api/...")`
2. Limpia y recompila: `mvn clean compile`
3. Reinicia el backend

### ❌ "Cannot connect to Database"
**Solución:**
```bash
# Inicia MySQL
mysql -u root -p

# Crea la BD
CREATE DATABASE envios_global;
USE envios_global;

# Verifica credenciales en application.properties
```

### ❌ "PORT 8080 already in use"
**Solución:**
```bash
# Linux/Mac
lsof -i :8080
kill -9 <PID>

# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# O cambia el puerto en application.properties:
server.port=8081
```

### ❌ "Componente no importa api.js correctamente"
**Solución:**
- Asegúrate que la ruta sea: `src/config/api.js`
- Import correcto: `import { API_ENDPOINTS, ApiService } from '@/config/api';`
- Si `@` no funciona, usa: `import { API_ENDPOINTS, ApiService } from '../config/api';`

---

## 📱 ENDPOINTS DISPONIBLES (Referencia Rápida)

```
🔵 USUARIOS
GET    /api/usuarios
POST   /api/usuarios
GET    /api/usuarios/{id}
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}

📦 ÓRDENES
GET/POST/PUT/DELETE /api/orden/{id}

📮 PAQUETES
GET/POST/PUT/DELETE /api/paquete/{id}

🚚 ENTREGAS
GET/POST/PUT/DELETE /api/entrega/{id}

🗺️ RUTAS
GET/POST/PUT/DELETE /api/ruta/{id}

👥 ASIGNACIONES
GET/POST/PUT/DELETE /api/asignacion/{id}

⭐ CALIFICACIONES
GET/POST/PUT/DELETE /api/calificacion/{id}
```

---

## 🧪 TEST RÁPIDO CON CURL

```bash
# Listar usuarios
curl http://localhost:8080/api/usuarios

# Crear usuario
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nombreUsuario":"test","email":"test@example.com","contraseña":"123"}'

# Obtener usuario por ID
curl http://localhost:8080/api/usuarios/1

# Actualizar
curl -X PUT http://localhost:8080/api/usuarios/1 \
  -H "Content-Type: application/json" \
  -d '{"nombreUsuario":"modificado"}'

# Eliminar
curl -X DELETE http://localhost:8080/api/usuarios/1
```

---

## ✅ PRÓXIMOS PASOS

1. **Frontend:**
   - Copia `EJEMPLO_COMPONENTE_REACT.jsx` como referencia
   - Crea tus componentes usando `ApiService`
   - Implementa la UI de tu aplicación

2. **Backend:**
   - Verifica que todos los servicios tengan métodos CRUD
   - Implementa lógica de negocio si falta
   - Añade validaciones de datos

3. **Pruebas:**
   - Test manual con navegador
   - Test con Postman/Insomnia
   - Test con Jest/Vitest en frontend
   - Test con JUnit en backend

4. **Seguridad:**
   - Implementar autenticación (JWT)
   - Añadir Spring Security
   - Validar datos en backend
   - Sanitizar entrada en frontend

5. **Deployment:**
   - Build frontend: `npm run build`
   - Empaquetar backend: `mvn package`
   - Usar Docker/docker-compose
   - Deploy en servidor

---

## 📞 ¿NECESITAS AYUDA?

Si algo no funciona:
1. Revisa los logs:
   - Backend: Terminal donde corre `mvn spring-boot:run`
   - Frontend: Consola del navegador (F12)
2. Verifica puertos: 8080 (backend), 5173 (frontend)
3. Verifica base de datos: `mysql -u root`
4. Borra cache: `Ctrl+Shift+Del` en navegador

---

**🎉 ¡Tu integración está completa y lista para usar!**

