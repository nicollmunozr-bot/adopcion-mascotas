# MER normalizado - Adopción de mascotas

```mermaid
erDiagram
    POSTULANTE ||--o{ SOLICITUD : realiza
    MASCOTA ||--o{ SOLICITUD : "es solicitada en"

    POSTULANTE {
        NUMBER id PK
        VARCHAR2 nombre
        VARCHAR2 rut UK
        VARCHAR2 telefono
    }

    MASCOTA {
        NUMBER id PK
        VARCHAR2 nombre
        NUMBER edad
        VARCHAR2 tipo "PERRO o GATO"
    }

    SOLICITUD {
        NUMBER id PK
        NUMBER id_postulante FK
        NUMBER id_mascota FK
        DATE fecha_solicitud
        VARCHAR2 estado "Pendiente, Aprobada o Rechazada"
        DATE fecha_aprobacion
    }
```

## Normalización

- **1FN:** todos los campos son atómicos y no hay grupos repetidos.
- **2FN:** cada tabla tiene clave primaria simple (`id`), así que no hay dependencias parciales.
- **3FN:** los datos del postulante y de la mascota están en sus propias tablas. `SOLICITUD` solo guarda sus claves foráneas, sin repetir nombres ni teléfonos.