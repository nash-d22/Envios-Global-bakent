/**
 * EJEMPLO DE COMPONENTE REACT CONECTADO AL BACKEND
 * Guarda este archivo como: src/components/UsuariosListado.jsx
 */

import { useState, useEffect } from 'react';
import { API_ENDPOINTS, ApiService } from '@/config/api';

export default function UsuariosListado() {
    const [usuarios, setUsuarios] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [nuevoUsuario, setNuevoUsuario] = useState({
    nombreUsuario: '',
    email: '',
    contraseña: '',
    });

  // Cargar usuarios al montar el componente
    useEffect(() => {
    cargarUsuarios();
    }, []);

  // GET - Listar todos los usuarios
    const cargarUsuarios = async () => {
    try {
        setLoading(true);
        const data = await ApiService.get(API_ENDPOINTS.usuarios.listar);
        setUsuarios(data);
        setError(null);
    } catch (err) {
        setError(`Error al cargar usuarios: ${err.message}`);
        console.error(err);
    } finally {
        setLoading(false);
    }
    };

  // POST - Crear nuevo usuario
    const crearUsuario = async (e) => {
    e.preventDefault();
    
    if (!nuevoUsuario.nombreUsuario || !nuevoUsuario.email) {
        alert('Por favor completa todos los campos');
        return;
    }

    try {
        const usuarioCreado = await ApiService.post(
        API_ENDPOINTS.usuarios.crear,
        nuevoUsuario
        );

      // Añadir el nuevo usuario a la lista
        setUsuarios([...usuarios, usuarioCreado]);

      // Limpiar el formulario
        setNuevoUsuario({
        nombreUsuario: '',
        email: '',
        contraseña: '',
        });

        alert('Usuario creado exitosamente');
    } catch (err) {
        alert(`Error al crear usuario: ${err.message}`);
        console.error(err);
    }
    };

  // DELETE - Eliminar usuario
    const eliminarUsuario = async (id) => {
    if (!window.confirm('¿Estás seguro de que deseas eliminar este usuario?')) {
        return;
    }

    try {
        await ApiService.delete(API_ENDPOINTS.usuarios.eliminar(id));
      // Remover del estado
        setUsuarios(usuarios.filter(u => u.id !== id));
        alert('Usuario eliminado exitosamente');
    } catch (err) {
        alert(`Error al eliminar usuario: ${err.message}`);
        console.error(err);
    }
    };

  // GET - Buscar usuario por ID
    const buscarPorId = async (id) => {
    try {
        const usuario = await ApiService.get(
        API_ENDPOINTS.usuarios.obtenerPorId(id)
        );
        console.log('Usuario encontrado:', usuario);
        alert(`Usuario: ${usuario.nombreUsuario}`);
    } catch (err) {
        alert(`Error al buscar: ${err.message}`);
        console.error(err);
    }
    };

  // PUT - Actualizar usuario
    const actualizarUsuario = async (id, datosActualizados) => {
    try {
        const usuarioActualizado = await ApiService.put(
        API_ENDPOINTS.usuarios.actualizar,
        {
            id,
            ...datosActualizados,
        }
        );

      // Actualizar en la lista local
        setUsuarios(
        usuarios.map(u => u.id === id ? usuarioActualizado : u)
        );

        alert('Usuario actualizado exitosamente');
    } catch (err) {
        alert(`Error al actualizar: ${err.message}`);
        console.error(err);
    }
    };

    return (
        <div className="container mx-auto p-6">
        <h1 className="text-3xl font-bold mb-6">Gestión de Usuarios</h1>

        {/* FORMULARIO DE CREACIÓN */}
        <div className="bg-white p-6 rounded-lg shadow-md mb-8">
            <h2 className="text-xl font-bold mb-4">Crear Nuevo Usuario</h2>
            <form onSubmit={crearUsuario} className="grid grid-cols-3 gap-4">
            <input
                type="text"
                placeholder="Nombre de usuario"
                value={nuevoUsuario.nombreUsuario}
                onChange={(e) =>
                setNuevoUsuario({
                    ...nuevoUsuario,
                    nombreUsuario: e.target.value,
                })
                }
                className="border p-2 rounded"
                required
            />
            <input
                type="email"
                placeholder="Email"
                value={nuevoUsuario.email}
                onChange={(e) =>
                setNuevoUsuario({ ...nuevoUsuario, email: e.target.value })
                }
                className="border p-2 rounded"
                required
            />
            <input
                type="password"
                placeholder="Contraseña"
                value={nuevoUsuario.contraseña}
                onChange={(e) =>
                setNuevoUsuario({ ...nuevoUsuario, contraseña: e.target.value })
                }
                className="border p-2 rounded"
            />
            <button
                type="submit"
                className="col-span-3 bg-blue-500 text-white p-2 rounded hover:bg-blue-600"
            >
                Crear Usuario
            </button>
            </form>
        </div>

        {/* ESTADO DE CARGA */}
        {loading && <p className="text-gray-500">Cargando usuarios...</p>}

        {/* MENSAJES DE ERROR */}
        {error && (
            <div className="bg-red-100 border border-red-400 text-red-700 p-4 rounded mb-4">
            {error}
            </div>
        )}

        {/* LISTA DE USUARIOS */}
        <div className="bg-white rounded-lg shadow-md overflow-hidden">
            <table className="w-full">
            <thead className="bg-gray-200">
                <tr>
                <th className="p-4 text-left">ID</th>
                <th className="p-4 text-left">Usuario</th>
                <th className="p-4 text-left">Email</th>
                <th className="p-4 text-center">Acciones</th>
                </tr>
            </thead>
            <tbody>
                {usuarios.length > 0 ? (
                usuarios.map((usuario) => (
                    <tr key={usuario.id} className="border-t hover:bg-gray-50">
                    <td className="p-4">{usuario.id}</td>
                    <td className="p-4">{usuario.nombreUsuario}</td>
                    <td className="p-4">{usuario.email}</td>
                    <td className="p-4 text-center">
                        <button
                        onClick={() => buscarPorId(usuario.id)}
                        className="bg-blue-500 text-white px-3 py-1 rounded mr-2 hover:bg-blue-600"
                        >
                        Ver
                        </button>
                        <button
                        onClick={() =>
                            actualizarUsuario(usuario.id, {
                            email: prompt('Nuevo email:', usuario.email),
                            })
                        }
                        className="bg-green-500 text-white px-3 py-1 rounded mr-2 hover:bg-green-600"
                        >
                        Editar
                        </button>
                        <button
                        onClick={() => eliminarUsuario(usuario.id)}
                        className="bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600"
                        >
                        Eliminar
                        </button>
                    </td>
                    </tr>
                ))
                ) : (
                <tr>
                    <td colSpan="4" className="p-4 text-center text-gray-500">
                    No hay usuarios registrados
                    </td>
                </tr>
                )}
            </tbody>
            </table>
        </div>

        {/* INFORMACIÓN DE DEBUGEO */}
        <div className="mt-8 p-4 bg-gray-100 rounded text-sm">
            <h3 className="font-bold mb-2">Información:</h3>
            <p>Total de usuarios: {usuarios.length}</p>
            <p>API Base URL: {import.meta.env.VITE_API_BASE_URL}</p>
            <p>Estado: {loading ? 'Cargando' : error ? 'Error' : 'Completado'}</p>
        </div>
        </div>
    );
    }

    /*
    NOTAS DE IMPLEMENTACIÓN:

    1. Este componente demuestra los 4 métodos CRUD principales:
    - GET (cargarUsuarios, buscarPorId)
    - POST (crearUsuario)
    - PUT (actualizarUsuario)
    - DELETE (eliminarUsuario)

    2. Pasos para usar este archivo:
    a) Copia el contenido a: src/components/UsuariosListado.jsx
    b) Asegúrate de que src/config/api.js existe (usa FRONTEND_CONFIG_API.js)
    c) Importa en tu componente principal o rutas
    d) Usa estilos Tailwind CSS o adapta según tu proyecto

    3. Manejo de errores:
    - Captura excepciones con try/catch
    - Muestra mensajes al usuario
    - Log en consola para debugging

    4. Estados:
    - usuarios: array de usuarios
    - loading: indicador de carga
    - error: mensajes de error
    - nuevoUsuario: datos del formulario

    5. Seguridad:
    - Valida datos antes de enviar
    - Sanitiza entrada del usuario
    - Maneja tokens si usas autenticación

    6. Mejoras futuras:
    - Agregar paginación
    - Filtros de búsqueda
    - Edición inline
    - Validación completa de formularios
    - Toast notifications
    */
