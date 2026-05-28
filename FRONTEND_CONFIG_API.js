/**
 * CONFIGURACIÓN DE API PARA FRONTEND (React + Vite)
 * Este archivo debe copiarse a: src/config/api.js en el proyecto frontend
 */

// URL base de la API - cambiar según el ambiente
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

// Configuración de endpoints
const API_ENDPOINTS = {
  // Usuarios
    usuarios: {
    listar: `${API_BASE_URL}/usuarios`,
    crear: `${API_BASE_URL}/usuarios`,
    obtenerPorId: (id) => `${API_BASE_URL}/usuarios/${id}`,
    obtenerPorNombre: (nombre) => `${API_BASE_URL}/usuarios/nombre/${nombre}`,
    actualizar: `${API_BASE_URL}/usuarios`,
    eliminar: (id) => `${API_BASE_URL}/usuarios/${id}`,
    login: `${API_BASE_URL}/usuarios/login`,
    },

  // Órdenes
    ordenes: {
    listar: `${API_BASE_URL}/orden`,
    crear: `${API_BASE_URL}/orden`,
    obtenerPorId: (id) => `${API_BASE_URL}/orden/${id}`,
    actualizar: `${API_BASE_URL}/orden`,
    eliminar: (id) => `${API_BASE_URL}/orden/${id}`,
    },

  // Paquetes
    paquetes: {
    listar: `${API_BASE_URL}/paquete`,
    crear: `${API_BASE_URL}/paquete`,
    obtenerPorId: (id) => `${API_BASE_URL}/paquete/${id}`,
    actualizar: `${API_BASE_URL}/paquete`,
    eliminar: (id) => `${API_BASE_URL}/paquete/${id}`,
    },

  // Entregas
    entregas: {
    listar: `${API_BASE_URL}/entrega`,
    crear: `${API_BASE_URL}/entrega`,
    obtenerPorId: (id) => `${API_BASE_URL}/entrega/${id}`,
    actualizar: `${API_BASE_URL}/entrega`,
    eliminar: (id) => `${API_BASE_URL}/entrega/${id}`,
    },

  // Rutas
    rutas: {
    listar: `${API_BASE_URL}/ruta`,
    crear: `${API_BASE_URL}/ruta`,
    obtenerPorId: (id) => `${API_BASE_URL}/ruta/${id}`,
    actualizar: `${API_BASE_URL}/ruta`,
    eliminar: (id) => `${API_BASE_URL}/ruta/${id}`,
    },

  // Asignaciones
    asignaciones: {
    listar: `${API_BASE_URL}/asignacion`,
    crear: `${API_BASE_URL}/asignacion`,
    obtenerPorId: (id) => `${API_BASE_URL}/asignacion/${id}`,
    actualizar: `${API_BASE_URL}/asignacion`,
    eliminar: (id) => `${API_BASE_URL}/asignacion/${id}`,
    },

  // Calificaciones
    calificaciones: {
    listar: `${API_BASE_URL}/calificacion`,
    crear: `${API_BASE_URL}/calificacion`,
    obtenerPorId: (id) => `${API_BASE_URL}/calificacion/${id}`,
    actualizar: `${API_BASE_URL}/calificacion`,
    eliminar: (id) => `${API_BASE_URL}/calificacion/${id}`,
    },
};

/**
 * Servicio genérico para hacer peticiones a la API
 */
class ApiService {
    static async request(url, options = {}) {
    const defaultOptions = {
        headers: {
        'Content-Type': 'application/json',
        },
    };

    const config = {
        ...defaultOptions,
        ...options,
        headers: {
        ...defaultOptions.headers,
        ...options.headers,
        },
    };

    try {
        const response = await fetch(url, config);

        if (!response.ok) {
        const error = await response.json().catch(() => ({
            message: `HTTP Error: ${response.status}`,
        }));
        throw new Error(error.message || `HTTP ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
    }

  // GET
    static get(url) {
    return this.request(url, {
        method: 'GET',
    });
    }

  // POST
    static post(url, data) {
    return this.request(url, {
        method: 'POST',
        body: JSON.stringify(data),
    });
    }

  // PUT
    static put(url, data) {
    return this.request(url, {
        method: 'PUT',
        body: JSON.stringify(data),
    });
    }

  // DELETE
    static delete(url) {
    return this.request(url, {
        method: 'DELETE',
    });
    }

  // PATCH
    static patch(url, data) {
    return this.request(url, {
        method: 'PATCH',
        body: JSON.stringify(data),
    });
    }
}   

export { API_ENDPOINTS, ApiService, API_BASE_URL };
