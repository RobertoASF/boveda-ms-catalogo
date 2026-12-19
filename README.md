# boveda-ms-catalogo

Microservicio del catálogo de Bóveda Mítica: ediciones, productos de Mitos y Leyendas, búsqueda con filtros, administración del catálogo y control de stock para los pedidos. Puerto 8082, esquema Oracle `BOVEDA_CATALOGO`.

Lo generé con `boveda-arquetipo` 1.0.0:

```bash
mvn archetype:generate -DarchetypeGroupId=cl.boveda -DarchetypeArtifactId=boveda-microservicio-archetype \
  -DarchetypeVersion=1.0.0 -DgroupId=cl.boveda -DartifactId=boveda-ms-catalogo -Dversion=1.0.0 \
  -Dpackage=cl.boveda.catalogo -DnombreServicio=catalogo -Dpuerto=8082 -Desquema=BOVEDA_CATALOGO \
  -DinteractiveMode=false
```

## Endpoints

Todas las respuestas usan el formato `{exito, mensaje, datos, fecha}`.

| Método | Ruta | Acceso | Descripción |
| --- | --- | --- | --- |
| GET | `/api/ediciones` | Público | Primera Era, Primer Bloque e Imperio |
| GET | `/api/productos` | Público | Catálogo de productos activos con filtros |
| GET | `/api/productos/destacados` | Público | Productos destacados para la portada |
| GET | `/api/productos/{id}` | Público | Detalle; un producto retirado solo lo ve ADMIN |
| GET | `/api/productos/admin` | ADMIN | Todos los productos, incluidos los retirados |
| POST | `/api/productos` | ADMIN | Crea un producto |
| PUT | `/api/productos/{id}` | ADMIN | Edita un producto |
| PATCH | `/api/productos/{id}/stock` | ADMIN | Fija el stock |
| PATCH | `/api/productos/{id}/activar` | ADMIN | Vuelve a publicar un producto |
| PATCH | `/api/productos/{id}/desactivar` | ADMIN | Retira un producto de la venta sin borrar su historial |
| POST | `/interno/productos/reservar` | ms-pedidos | Descuenta stock y devuelve los precios vigentes |
| POST | `/interno/productos/liberar` | ms-pedidos | Devuelve stock de un pedido cancelado |

Filtros de `GET /api/productos`:

| Parámetro | Valores |
| --- | --- |
| `edicion` | `PRIMERA_ERA`, `PRIMER_BLOQUE`, `IMPERIO` |
| `rareza` | `COMUN`, `RARA`, `ULTRA_RARA`, `MITICA`, `PROMOCIONAL` |
| `tipo` | `CARTA`, `SOBRE`, `MAZO`, `DISPLAY`, `ACCESORIO` |
| `texto` | Busca en nombre y descripción, sin distinguir mayúsculas |
| `soloDisponibles` | `true` para ocultar productos sin stock |
| `orden` | `RELEVANCIA` (por defecto), `NOMBRE`, `PRECIO_ASC`, `PRECIO_DESC`, `RECIENTES` |

Swagger UI: `http://localhost:8082/swagger-ui.html`.

## Comunicación con ms-pedidos

Cuando un cliente confirma un pedido, ms-pedidos llama a `/interno/productos/reservar` con los productos y cantidades del carrito:

- El descuento de stock es una actualización condicional (`stock = stock - n` solo si `stock >= n`), así dos compras simultáneas no pueden dejar stock negativo.
- La reserva es todo o nada: si un producto no alcanza, la transacción revierte los descuentos anteriores y responde 409 con el motivo.
- La respuesta trae el precio vigente de cada producto, que ms-pedidos guarda en el detalle del pedido. El precio nunca viene del navegador.

Las rutas `/interno/**` no pasan por el gateway y exigen la cabecera `X-Clave-Interna` con el valor de `CLAVE_INTERNA`.

## Patrones

- Capas controller, service, repository, entity, dto y mapper, heredadas del arquetipo.
- Specification (`FiltroProductos`): la consulta del catálogo se arma solo con los filtros recibidos.
- Enum con estrategia de orden (`OrdenCatalogo`): cada criterio sabe cómo ordenar.

## Base de datos

Ejecutar conectado como `BOVEDA_CATALOGO`:

1. `db/01_esquema.sql`: tablas `ediciones` y `productos`.
2. `db/02_datos.sql`: las 3 ediciones y los 16 productos (5 de Primera Era, 5 de Primer Bloque y 6 de Imperio).

## Variables de entorno

| Variable | Uso |
| --- | --- |
| `PUERTO` | Puerto HTTP (8082) |
| `DB_URL` | URL JDBC con `TNS_ADMIN` apuntando al Wallet |
| `DB_USUARIO` | Usuario del esquema (`BOVEDA_CATALOGO`) |
| `DB_CLAVE` | Clave del esquema |
| `JWT_SECRETO` | Secreto HS256 compartido con ms-usuarios |
| `CLAVE_INTERNA` | Clave que deben enviar los microservicios en `X-Clave-Interna` |

## Ejecución

```bash
mvn spring-boot:run
```

## Pruebas y cobertura

```bash
mvn verify
```

Las pruebas usan H2 en modo Oracle. Cubren los servicios con Mockito, los controladores con MockMvc y la seguridad por rol, la clave interna, los filtros del catálogo y el descuento condicional de stock contra la base. JaCoCo falla el build bajo 80% de líneas.

```bash
mvn verify sonar:sonar -Dsonar.token=TU_TOKEN
```
