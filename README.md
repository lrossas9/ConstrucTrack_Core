# ConstrucTrack - Sistema de Gestión de Obras y Recursos

## Información del Proyecto
- **Aprendiz:** Laura Yineth Rosas Sandoval
- **Ficha:** 3070308
- **Evidencia:** Codificación de módulos del software Stand alone, web y móvil de acuerdo al proyecto a desarrollar
- **Código Evidencia:** GA7220501096-AA3-EV01

## Descripción
Sistema backend desarrollado en Spring Boot para la gestión de obras de construcción, empleados, materiales y usuarios.

## Repositorio
El código fuente está disponible en GitHub:
- Repositorio: [ConstrucTrack_Core](https://github.com/tu-usuario/ConstrucTrack_Core)
- Enlace de clonación: `git clone https://github.com/tu-usuario/ConstrucTrack_Core.git`

## Requisitos Previos
- Java 11 o superior
- Maven 3.6 o superior
- MySQL 8.0 (configurado en puerto 3307)
- PowerShell (para el script CLI)

## Configuración Rápida
1. Clonar el repositorio:
```powershell
git clone https://github.com/tu-usuario/ConstrucTrack_Core.git
cd ConstrucTrack_Core
```

2. Configurar base de datos:
   - Asegurarse que MySQL esté corriendo en el puerto 3307
   - Usuario: root
   - Contraseña: 0000
   - Base de datos: constructrack_db

3. Compilar y ejecutar:
```powershell
mvn clean package
mvn spring-boot:run
```

## Estructura del Proyecto
```
ConstrucTrack_Core/
├── src/
│   └── main/
│       ├── java/com/constructrack/web/
│       │   ├── controller/    # Controladores REST
│       │   ├── model/        # Entidades
│       │   ├── repository/   # Repositorios JPA
│       │   ├── service/      # Servicios
│       │   └── ConstrucTrackWebApplication.java
│       └── resources/
│           └── application.properties
├── scripts/
│   └── ConstrucTrack-CLI.ps1    # CLI interactivo
└── pom.xml
```

## Entidades Principales
- **Obra**: Proyectos de construcción
- **Material**: Inventario de materiales
- **Empleado**: Registro de personal
- **Usuario**: Gestión de accesos

## API REST Endpoints

### Obras
- GET /api/obras - Listar todas
- GET /api/obras/{id} - Obtener por ID
- POST /api/obras - Crear nueva
- PUT /api/obras/{id} - Actualizar
- DELETE /api/obras/{id} - Eliminar

### Materiales
- GET /api/materiales - Listar todos
- GET /api/materiales/{id} - Obtener por ID
- GET /api/materiales/buscar?nombre=xxx - Buscar por nombre
- GET /api/materiales/bajo-stock - Listar con stock bajo
- POST /api/materiales - Crear nuevo
- PUT /api/materiales/{id} - Actualizar
- DELETE /api/materiales/{id} - Eliminar

### Empleados
- GET /api/empleados - Listar todos
- GET /api/empleados/{id} - Obtener por ID
- GET /api/empleados/documento/{documento} - Buscar por documento
- GET /api/empleados/cargo/{cargo} - Filtrar por cargo
- POST /api/empleados - Crear nuevo
- PUT /api/empleados/{id} - Actualizar
- DELETE /api/empleados/{id} - Eliminar

### Usuarios
- GET /api/usuarios - Listar todos
- GET /api/usuarios/{id} - Obtener por ID
- GET /api/usuarios/buscar?username=xxx - Buscar por username
- POST /api/usuarios - Crear nuevo
- PUT /api/usuarios/{id} - Actualizar
- DELETE /api/usuarios/{id} - Eliminar

## Uso del CLI
1. Iniciar la aplicación:
```powershell
mvn spring-boot:run
```

2. En otra terminal, ejecutar el CLI:
```powershell
cd scripts
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass -Force
.\ConstrucTrack-CLI.ps1
```

## Notas Adicionales
- Las tablas se crean automáticamente en la base de datos
- Los passwords deberían encriptarse en un entorno de producción
- Se recomienda implementar autenticación y autorización
- Pendiente: Agregar pruebas unitarias y de integración

## Contribución
Si deseas contribuir al proyecto:
1. Haz fork del repositorio
2. Crea una rama para tu feature: `git checkout -b feature/nueva-caracteristica`
3. Commit tus cambios: `git commit -am 'Agrega nueva característica'`
4. Push a la rama: `git push origin feature/nueva-caracteristica`
5. Envía un Pull Request

## Licencia
Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## Contacto
- Desarrollador: Laura Rosas
- Email: laurayinethrosas@gmail.com
- GitHub: lrossas9
