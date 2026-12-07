# Plataforma de pedidos con OpenXava

Primera fase de implementación del proyecto (P3-TA1, Proyecto 6), Grupo 8.
Verificación y Validación de Software, UDLA.

La aplicación implementa las clases del dominio. OpenXava genera a partir de ellas las pantallas de gestión y las tablas.

## Requisitos

JDK 17 o superior y Maven. La base de datos HSQLDB viene incluida.

## Ejecución

```
mvn spring-boot:run
```

Abrir http://localhost:8080/plataforma e ingresar con `admin` / `admin` (usuario de desarrollo del arquetipo, solo para uso local).

## Diagrama de clases

El documento de arquitectura 1.0 tenía esta sección vacía. El modelo se dedujo de los requisitos RF01 a RF06 y de los cinco servicios.

```mermaid
classDiagram
direction LR
class Usuario {
  String nombre
  String email
  String telefono
  RolUsuario rol
  boolean activo
}
class Pedido {
  String codigo
  LocalDate fecha
  EstadoPedido estado
  long marcaLamport
  String relojVectorial
  getTotal() BigDecimal
}
class DetallePedido {
  <<Embeddable>>
  String descripcion
  int cantidad
  BigDecimal precioUnitario
  getImporte() BigDecimal
}
class Pago {
  LocalDate fecha
  BigDecimal monto
  MetodoPago metodo
  EstadoPago estado
  String referencia
}
class Notificacion {
  CanalNotificacion canal
  LocalDateTime fechaEnvio
  boolean leida
  String mensaje
}
class Ubicacion {
  LocalDateTime registradaEn
  String direccion
  String coordenadas
}
Usuario "1" <-- "0..*" Pedido : realiza
Usuario "1" <-- "0..*" Notificacion : recibe
Pedido "1" *-- "1..*" DetallePedido : detalles
Pedido "1" <-- "0..*" Pago : pagos
Pedido "1" <-- "0..*" Ubicacion : ubicaciones
Pedido "0..1" <-- "0..*" Notificacion : origina
```

## Modelo entidad-relación

```mermaid
erDiagram
USUARIO ||--o{ PEDIDO : realiza
USUARIO ||--o{ NOTIFICACION : recibe
PEDIDO ||--|{ PEDIDO_DETALLES : contiene
PEDIDO ||--o{ PAGO : registra
PEDIDO ||--o{ UBICACION : registra
PEDIDO |o--o{ NOTIFICACION : origina
USUARIO {
  varchar32 id PK
  varchar60 nombre
  varchar80 email UK
  varchar15 telefono
  varchar15 rol
  boolean activo
}
PEDIDO {
  varchar32 id PK
  varchar10 codigo UK
  date fecha
  varchar15 estado
  bigint marcaLamport
  varchar200 relojVectorial
  varchar32 usuario_id FK
}
PEDIDO_DETALLES {
  varchar32 pedido_id FK
  varchar60 descripcion
  integer cantidad
  numeric precioUnitario
}
PAGO {
  varchar32 id PK
  date fecha
  numeric monto
  varchar15 metodo
  varchar15 estado
  varchar40 referencia
  varchar32 pedido_id FK
}
NOTIFICACION {
  varchar32 id PK
  varchar10 canal
  timestamp fechaEnvio
  boolean leida
  varchar500 mensaje
  varchar32 usuario_id FK
  varchar32 pedido_id FK
}
UBICACION {
  varchar32 id PK
  timestamp registradaEn
  varchar120 direccion
  varchar50 coordenadas
  varchar32 pedido_id FK
}
```

## Estructura

- `src/main/java/ec/edu/udla/plataforma/modelo`: entidades y enumerados.
- `src/main/resources/i18n`: etiquetas y mensajes en español.
