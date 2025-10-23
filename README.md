# ConstrucTrack - Módulo Web (Evidencia RAP17)

Este proyecto es un módulo web mínimo en Spring Boot para la evidencia de codificación (RAP17). Incluye un ejemplo simple para la entidad `Obra` con endpoints REST.

Requisitos previos
- Java 11 (o 11+)
- Maven (o usar mvn si está instalado)
- MySQL (opcional para pruebas con persistencia)

Pasos rápidos (PowerShell)
1. Desde la carpeta del proyecto:

```powershell
# Comprobar Java y Maven
java -version
mvn -v

# Inicializar git (si aún no lo has hecho)
git init
git add .
git commit -m "Inicio: módulo ConstrucTrack Web"

# Construir
mvn clean package

# Ejecutar la aplicación
mvn spring-boot:run
```

2. API disponible (por defecto):
- GET  http://localhost:8080/api/obras
- POST http://localhost:8080/api/obras

Configurar base de datos
- Edita `src/main/resources/application.properties` y reemplaza credenciales y nombre de base de datos.

Notas de aprendizaje
- El código contiene comentarios y sigue un estilo JavaBean para getters/setters.
- Para producción manejar errores y validaciones (ej.: no devolver `null` en servicios).

Siguientes pasos sugeridos
- Implementar más entidades (Material, Empleado, etc.) según tus diagramas de clase.
- Añadir pruebas unitarias y de integración.
- Conectar con el front (web o móvil) y documentar casos de uso.
