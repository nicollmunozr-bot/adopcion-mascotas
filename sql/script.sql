DROP TABLE solicitud:
DROP TABLE mascota;
DROP TABLE postulante;

CREATE TABLE postulante (
                            id        NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            nombre    VARCHAR2(100) NOT NULL,
                            rut       VARCHAR2(12)  NOT NULL UNIQUE,
                            telefono  VARCHAR2(20)
);

CREATE TABLE mascota (
                         id      NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         nombre  VARCHAR2(100) NOT NULL,
                         edad    NUMBER(2)     NOT NULL,
                         tipo    VARCHAR2(10)  NOT NULL CHECK (tipo IN ('PERRO', 'GATO'))
);

CREATE TABLE solicitud (
                           id                 NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           id_postulante      NUMBER NOT NULL,
                           id_mascota         NUMBER NOT NULL,
                           fecha_solicitud    DATE   NOT NULL,
                           estado             VARCHAR2(10) NOT NULL
        CHECK (estado IN ('Pendiente', 'Aprobada', 'Rechazada')),
                           fecha_aprobacion   DATE,
                           CONSTRAINT fk_solicitud_postulante FOREIGN KEY (id_postulante) REFERENCES postulante(id),
                           CONSTRAINT fk_solicitud_mascota    FOREIGN KEY (id_mascota)    REFERENCES mascota(id)
);

INSERT INTO postulante (nombre, rut, telefono) VALUES ('Ana Pérez',  '11.111.111-1', '+56911111111');
INSERT INTO postulante (nombre, rut, telefono) VALUES ('Luis Soto',  '22.222.222-2', '+56922222222');
INSERT INTO postulante (nombre, rut, telefono) VALUES ('María Rojas','33.333.333-3', '+56933333333');

INSERT INTO mascota (nombre, edad, tipo) VALUES ('Firulais', 3, 'PERRO');
INSERT INTO mascota (nombre, edad, tipo) VALUES ('Michi',    2, 'GATO');
INSERT INTO mascota (nombre, edad, tipo) VALUES ('Rocky',    5, 'PERRO');
INSERT INTO mascota (nombre, edad, tipo) VALUES ('Luna',     1, 'GATO');

COMMIT;