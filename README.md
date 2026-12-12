# SIGA PanaService
Sistema web académico de apoyo al control de almacén. Proyecto base Spring Boot + Thymeleaf + Spring Data JPA + MySQL.

## Requisitos
- Java JDK 17 o superior
- Maven 3.8+
- MySQL 8+
- IDE: IntelliJ IDEA, NetBeans o Visual Studio Code con soporte Java

## Preparar MySQL
```sql
CREATE DATABASE siga_panaservice CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```
La aplicación crea/actualiza tablas mediante JPA (`ddl-auto=update`) y registra las seis categorías iniciales.

## Configuración
Variables opcionales:
- `DB_URL` (por defecto jdbc:mysql://localhost:3306/siga_panaservice...)
- `DB_USER` (por defecto root)
- `DB_PASSWORD`
- `SIGA_ADMIN_PASSWORD`
- `SIGA_ALMACEN_PASSWORD`
- `SIGA_CONSULTA_PASSWORD`

**Solo para pruebas locales:** si no se configuran variables de contraseña, los usuarios iniciales son:
- admin / Cambiar123!
- almacen / Cambiar123!
- consulta / Cambiar123!

Cambiar todas las contraseñas antes de cualquier uso compartido. No utilizar con información real de PanaService sin autorización, revisión de seguridad, copias de respaldo y aprobación del área responsable.

## Ejecutar
Desde la carpeta del proyecto:
```bash
mvn spring-boot:run
```
Abrir http://localhost:8080

## Funciones incluidas
- Inicio de sesión con roles de prueba.
- Dashboard con cantidad de materiales y alertas de stock mínimo.
- CRUD básico de materiales (desactivación lógica).
- Registro de entradas y salidas.
- Validación para impedir salidas superiores al stock calculado.
- Historial reciente de movimientos.
- Categorías iniciales: herramientas, materiales y repuestos, consumibles, materiales eléctricos, productos de limpieza y EPP.

## Limitaciones conocidas del prototipo
- El stock inicial del formulario es un dato referencial; para saldos reales se debe registrar un movimiento de entrada inicial aprobado.
- Los usuarios están configurados en memoria para la demostración; falta administración persistente de usuarios.
- Aún no incluye solicitudes, devoluciones, inventario físico, exportación de reportes ni integración con Kardex/intranet.
- La aplicación no sustituye registros oficiales ni debe conectarse a sistemas corporativos sin autorización.
- Se requiere completar pruebas, auditoría de cambios, permisos por operación y revisión de seguridad antes de un uso operativo.

## Estructura
`model`: entidades JPA
`repository`: repositorios
`service`: reglas de negocio
`controller`: rutas web
`templates`: vistas Thymeleaf
`static/css`: estilos
