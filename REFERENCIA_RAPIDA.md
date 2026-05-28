# ⚡ REFERENCIA RÁPIDA - CHECKLIST VISUAL

## 🎯 PARA EMPEZAR (Hoy)

### PASO 1️⃣: Preparar Backend
```bash
📁 Abre carpeta: proyecto/
┣━ Verifica: src/main/java/com/proyecto/proyecto/Config/CorsConfig.java ✅
┣━ Verifica: Todos los Controladores en Controlador/ ✅
┗━ Ejecuta: mvn clean compile

✅ Backend listo en http://localhost:8080
```

### PASO 2️⃣: Preparar Frontend
```bash
📁 Abre carpeta: enviosglobal/
┣━ Crea: mkdir -p src/config
┣━ Copia: FRONTEND_CONFIG_API.js → src/config/api.js
┣━ Crea: .env (ver abajo)
┣━ Ejecuta: npm install
┗━ Ejecuta: npm run dev

✅ Frontend listo en http://localhost:5173
```

### PASO 3️⃣: Crear archivo `.env` en Frontend

**Abre archivo:** `enviosglobal/.env`
```env
VITE_API_BASE_URL=http://localhost:8080/api
VITE_ENVIRONMENT=development
```

### PASO 4️⃣: Probar Conexión
```javascript
// F12 → Console en navegador, copia y pega:
fetch('http://localhost:8080/api/usuarios')
  .then(r => r.json())
  .then(d => console.log('✅ CONECTADO:', d))
  .catch(e => console.error('❌ ERROR:', e));
```

---

## 📋 ARCHIVOS GENERADOS PARA TI

### En Backend (ya configurado)
```
proyecto/
├── src/main/java/com/proyecto/proyecto/
│   ├── Config/
│   │   └── CorsConfig.java ...................... ✅ NUEVO
│   └── Controlador/
│       ├── CUsuario.java ....................... ✅ ACTUALIZADO
│       ├── COrden.java ........................ ✅ ACTUALIZADO
│       ├── CPaquete.java ...................... ✅ ACTUALIZADO
│       ├── CEntrega.java ...................... ✅ ACTUALIZADO
│       ├── CRuta.java ........................ ✅ ACTUALIZADO
│       ├── CAsignacion.java .................. ✅ ACTUALIZADO
│       └── CCalificacion.java ................ ✅ ACTUALIZADO
└── resources/
    └── application.properties ................. ✅ VERIFICADO
```

### Para copiar a Frontend
```
📄 FRONTEND_CONFIG_API.js ......... Copiar a: src/config/api.js
📄 .env.frontend.example .......... Copiar a: .env

📖 EJEMPLO_COMPONENTE_REACT.jsx ... Referencia de código
```

### Documentación (Leer estos)
```
📖 PASOS_RAPIDOS.md ................. ⭐ LEER PRIMERO (5 min)
📖 GUIA_INTEGRACION_COMPLETA.md .... ⭐ LEER DESPUÉS (15 min)
📖 INDICE_ARCHIVOS_GENERADOS.md .... Para referencia
📖 RESUMEN_EJECUTIVO.md ............ Resumen de todo
```

---

## 🔄 FLUJO DE TRABAJO

```
┌─────────────────────────────────────────────────┐
│                                                 │
│  FRONTEND (React + Vite)                       │
│  Component.jsx                                  │
│  ↓                                              │
│  import { ApiService } from '@/config/api'     │
│  ↓                                              │
│  await ApiService.get(API_ENDPOINTS...)        │
│  ↓                                              │
│  HTTP REQUEST (http://localhost:8080/api/...) │
│                                                 │
├─────────────────────────────────────────────────┤
│                                                 │
│  BACKEND (Spring Boot)                         │
│  Controller.java                               │
│  ↓                                              │
│  @RequestMapping("/api/...")                   │
│  ↓                                              │
│  Service.java (Lógica)                         │
│  ↓                                              │
│  Repository.java                               │
│  ↓                                              │
│  MySQL Database                                │
│                                                 │
│  HTTP RESPONSE (JSON)                          │
│                                                 │
└─────────────────────────────────────────────────┘
```

---

## 📊 ENDPOINTS RÁPIDO

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/usuarios` | Listar todos |
| POST | `/api/usuarios` | Crear nuevo |
| GET | `/api/usuarios/1` | Obtener por ID |
| PUT | `/api/usuarios/1` | Actualizar |
| DELETE | `/api/usuarios/1` | Eliminar |
| GET | `/api/usuarios/nombre/john` | Buscar por nombre |

**Lo mismo aplica para:** orden, paquete, entrega, ruta, asignacion, calificacion

---

## 💻 CÓDIGO RÁPIDO EN REACT

```javascript
// Importar
import { API_ENDPOINTS, ApiService } from '@/config/api';

// Listar
const data = await ApiService.get(API_ENDPOINTS.usuarios.listar);

// Crear
const newUser = await ApiService.post(
  API_ENDPOINTS.usuarios.crear,
  { nombreUsuario: 'Juan', email: 'juan@example.com' }
);

// Actualizar
await ApiService.put(
  API_ENDPOINTS.usuarios.actualizar,
  { id: 1, email: 'neoemail@example.com' }
);

// Eliminar
await ApiService.delete(API_ENDPOINTS.usuarios.eliminar(1));

// Buscar por ID
const user = await ApiService.get(API_ENDPOINTS.usuarios.obtenerPorId(1));

// Buscar por nombre
const result = await ApiService.get(API_ENDPOINTS.usuarios.obtenerPorNombre('juan'));
```

---

## 🐛 ERRORES COMUNES

### ❌ "CORS policy error"
```bash
Solución:
1. Verifica backend en puerto 8080
2. Recarga: Ctrl+Shift+R
3. Verifica CorsConfig.java existe
```

### ❌ "Cannot connect to database"
```bash
Solución:
1. Verifica MySQL: mysql -u root -p
2. Crea DB: CREATE DATABASE envios_global;
3. Verifica credenciales en application.properties
```

### ❌ "Port 8080 already in use"
```bash
Solución:
1. Mata proceso: lsof -i :8080 → kill -9 [PID]
2. O cambia puerto en: server.port=8081
```

### ❌ "No 'Access-Control-Allow-Origin'"
```bash
Solución:
1. CorsConfig.java debe existir
2. Backend debe estar corriendo
3. Recarga navegador
4. Abre F12 → Network → verifica status
```

---

## ✅ VERIFICACIÓN FINAL

```
Antes de comenzar a codificar, verifica:

☐ Backend inicia sin errores: mvn spring-boot:run
☐ Backend responde: curl http://localhost:8080/api/usuarios
☐ Frontend inicia: npm run dev
☐ Frontend carga: http://localhost:5173
☐ F12 → Console: sin errores CORS
☐ F12 → Network: peticiones 200 OK
☐ Archivo .env existe
☐ Archivo src/config/api.js existe
☐ MySQL está corriendo
☐ Base de datos envios_global existe
```

---

## 🚀 INICIO RÁPIDO (Comandos copiar-pegar)

### Terminal 1 - Backend
```bash
cd proyecto
mvn spring-boot:run
```

### Terminal 2 - Frontend
```bash
cd ../enviosglobal
npm install
npm run dev
```

### Terminal 3 - MySQL (si no está corriendo)
```bash
mysql -u root -p
CREATE DATABASE envios_global;
```

---

## 📍 URLS IMPORTANTES

```
Backend API:     http://localhost:8080/api
Backend Admin:   http://localhost:8080 (si existe)
Frontend Dev:    http://localhost:5173
Mysql:          localhost:3306
Database:       envios_global
```

---

## 🔑 ARCHIVOS CLAVE

```
Backend:
├── CorsConfig.java ................. 🔑 CRÍTICO - Lee si hay CORS error
├── CUsuario.java ................... 🔑 Ejemplo - Lee para ver estructura
└── application.properties .......... 🔑 CRÍTICO - Verifica credenciales

Frontend:
├── src/config/api.js ............... 🔑 CRÍTICO - Debe existir
├── .env ............................ 🔑 CRÍTICO - Debe tener URL API
└── src/components/xxxxx.jsx ........ Tus componentes - Usa ApiService
```

---

## 🎓 ESTRUCTURA EJEMPLAR DE COMPONENTE

```javascript
import { useState, useEffect } from 'react';
import { API_ENDPOINTS, ApiService } from '@/config/api';

export default function MiComponente() {
  const [datos, setDatos] = useState([]);
  const [cargando, setCargando] = useState(true);

  useEffect(() => {
    cargarDatos();
  }, []);

  const cargarDatos = async () => {
    try {
      const respuesta = await ApiService.get(
        API_ENDPOINTS.usuarios.listar  // Cambia según necesidad
      );
      setDatos(respuesta);
    } catch (error) {
      console.error('Error:', error);
    } finally {
      setCargando(false);
    }
  };

  return (
    <div>
      {cargando ? 'Cargando...' : datos.map(d => <div key={d.id}>{d.nombre}</div>)}
    </div>
  );
}
```

---

## 🎯 SIGUIENTES PASOS

1. **HOY:**
   - [ ] Lee PASOS_RAPIDOS.md
   - [ ] Inicia backend y frontend
   - [ ] Prueba conexión

2. **MAÑANA:**
   - [ ] Crea tu primer componente
   - [ ] Usa EJEMPLO_COMPONENTE_REACT.jsx como base
   - [ ] Implementa funcionalidad

3. **ESTA SEMANA:**
   - [ ] Conecta todas las entidades
   - [ ] Implementa autenticación
   - [ ] Agrega validaciones

---

## 📞 AYUDA RÁPIDA

| Problema | Solución |
|----------|----------|
| Backend no inicia | `mvn clean compile` |
| Frontend no conecta | Verifica `.env` y `api.js` |
| CORS error | Recarga Ctrl+Shift+R |
| DB no conecta | `mysql -u root -p` |
| Puerto ocupado | `lsof -i :[puerto]` |
| No entiende `@` | Usa `../config/api` |

---

## 🏁 ¡ESTÁS LISTO!

Tienes todo lo necesario. Solo falta que:
1. Sigas los pasos
2. Inicies los servidores
3. Pruebes la conexión
4. ¡Comiences a desarrollar!

---

**Ultima actualización:** 28-05-2026
**Versión:** 1.0
**Estado:** ✅ PRODUCCIÓN

