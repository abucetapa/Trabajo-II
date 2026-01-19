-- 1. LIMPIEZA (Borrar tablas antiguas en orden correcto para no romper relaciones)
DROP TABLE IF EXISTS menus_platos;
DROP TABLE IF EXISTS platos_ingredientes;
DROP TABLE IF EXISTS menus;
DROP TABLE IF EXISTS platos;
DROP TABLE IF EXISTS ingredientes;

-- 2. CREACIÓN DE TABLAS

-- Tabla: INGREDIENTES
CREATE TABLE ingredientes (
                              id BIGINT GENERATED ALWAYS AS IDENTITY,
                              nombre VARCHAR(150) NOT NULL,
                              unidad VARCHAR(20) NOT NULL,
                              CONSTRAINT "PK_INGREDIENTES" PRIMARY KEY (id),
                              CONSTRAINT "UK_INGREDIENTES_NOMBRE" UNIQUE (nombre),
    -- Restricción para asegurar que solo entran las unidades permitidas
                              CONSTRAINT "CK_INGREDIENTES_UNIDAD" CHECK (unidad IN ('GRAMO', 'UNIDAD', 'CENTILITRO'))
);

-- Tabla: PLATOS
CREATE TABLE platos (
                        id BIGINT GENERATED ALWAYS AS IDENTITY,
                        nombre VARCHAR(150) NOT NULL,
                        descripcion VARCHAR(450) NOT NULL,
                        precio NUMERIC(5, 2) NOT NULL, -- 3 dígitos enteros, 2 decimales (ej: 999.99)
                        tipo VARCHAR(20) NOT NULL,
                        CONSTRAINT "PK_PLATOS" PRIMARY KEY (id),
                        CONSTRAINT "UK_PLATOS_NOMBRE" UNIQUE (nombre),
    -- Restricción para los tipos de plato permitidos
                        CONSTRAINT "CK_PLATOS_TIPO" CHECK (tipo IN ('ENTRANTE', 'PRINCIPAL', 'POSTRE', 'INFANTIL'))
);

-- Tabla: MENUS
CREATE TABLE menus (
                       id BIGINT GENERATED ALWAYS AS IDENTITY,
                       nombre VARCHAR(100) NOT NULL,
                       precio NUMERIC(5, 2) NOT NULL,
                       fecha_desde DATE NOT NULL,
                       fecha_hasta DATE NOT NULL,
                       CONSTRAINT "PK_MENUS" PRIMARY KEY (id)
);

-- Tabla: RELACIÓN PLATOS - INGREDIENTES (Con cantidad)
CREATE TABLE platos_ingredientes (
                                     id_plato BIGINT NOT NULL,
                                     id_ingrediente BIGINT NOT NULL,
                                     cantidad INTEGER NOT NULL,
                                     CONSTRAINT "PK_PLATOS_INGREDIENTES" PRIMARY KEY (id_plato, id_ingrediente),
                                     CONSTRAINT "FK_PI_PLATO" FOREIGN KEY (id_plato) REFERENCES platos(id),
                                     CONSTRAINT "FK_PI_INGREDIENTE" FOREIGN KEY (id_ingrediente) REFERENCES ingredientes(id),
    -- La cantidad debe ser positiva y menor de 10.000 (4 dígitos)
                                     CONSTRAINT "CK_CANTIDAD_MAX" CHECK (cantidad > 0 AND cantidad < 10000)
);

-- Tabla: RELACIÓN MENUS - PLATOS
CREATE TABLE menus_platos (
                              id_menu BIGINT NOT NULL,
                              id_plato BIGINT NOT NULL,
                              CONSTRAINT "PK_MENUS_PLATOS" PRIMARY KEY (id_menu, id_plato),
                              CONSTRAINT "FK_MP_MENU" FOREIGN KEY (id_menu) REFERENCES menus(id),
                              CONSTRAINT "FK_MP_PLATO" FOREIGN KEY (id_plato) REFERENCES platos(id)
);