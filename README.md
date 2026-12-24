# ACTIVIDAD DE DESARROLLO
## CURSO: APLICACIONES WEB DINÁMICAS CON JAVA
### ACTIVIDAD 1

OBJETIVO: Aplicar los conocimientos adquiridos de JSP y SERVLETS

Una empresa de venta de servicios de reparación de electrodomésticos requiere permitir que sus clientes puedan registrar y revisar posteriormente el estado de sus ordenes de servicio.
Las órdenes de servicio debe tener lo siguientes datos:
- 1. Nombre del cliente
- 2. Teléfono del cliente
- 3. Dirección del cliente
- 4. Tipo electrodoméstico, por ejemplo lavadora, refrigerador, etc.
- 5. Estado del servicio: Pendiente, En reparación, Reparado, Sin solución
- 6. Fecha solicitud
- 7. Fecha última actualización de la orden.

Las vistas mínimas que se esperan son:
- 1. Formulario de registro de la orden
- 2. Listado de Órdenes con posibilidad de ser filtradas por cliente, fecha y estado
- 3. Formulario de actualización de estado de orden, para permitir el ingreso de feedback desde el servicio técnico.
- 4. Formulario en modo solo lectura para consulta del cliente.

Como desarrollador de aplicaciones empresariales se le solicita desarrollar una aplicación que contemple el uso de paginas JSP y Servlets.
En esta oportunidad no se le exige guardar en alguna base de datos los datos, utilice los frameworks de colecciones de datos de Java y persista en la memoria del servidor.
Tip. Contemple un modelo de objetos extensible para poder transformar en almacenamiento de bases de datos en el futuro.

## Desarrollo local (proyecto académico)
 
- Java 11 o superior, Maven 3.8+ y contenedor compatible con Jakarta Servlet 5 (Tomcat 10.1 es compatible con Servlet 6).
- Desde `reparacionElectrodomesticos` ejecutar `mvn test` y `mvn package`. El WAR resulta en `target/reparacionElectrodomesticos.war`.
- La aplicación usa JSP, Servlet y JDBC con un recurso JNDI `jdbc/postgres`. Configura el DataSource y el driver PostgreSQL en el contenedor; no coloques contraseñas en el repositorio.
- El esquema existente no fue suministrado; verifica los campos de las consultas DAO contra una base local de prueba antes de conectar datos reales.

No se debe publicar este ejercicio sin incorporar autenticación, autorización, protección CSRF y pruebas de integración. Se conservó el objetivo académico original. Los archivos de compilación no son fuentes.

El flujo de órdenes sigue en desarrollo: el método POST de órdenes no implementa todavía el alta. Antes de utilizarlo, completar validación, persistencia y pruebas de las órdenes.
