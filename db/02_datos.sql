-- Ediciones y los 15 productos del catálogo: 5 de Primera Era, 5 de Primer Bloque y 5 de Imperio.
-- Precios en pesos chilenos.

INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (1, 'PRIMERA_ERA', 'Primera Era', 'Las ediciones fundadoras del juego: El Reto, Mundo Gótico, La Ira del Nahual, Ragnarök y Espíritu de Dragón.', 1);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (2, 'PRIMER_BLOQUE', 'Primer Bloque', 'Espada Sagrada, Helénica, Hijos de Daana y Dominios de Ra, con sus civilizaciones y razas.', 2);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (3, 'IMPERIO', 'Imperio', 'El formato competitivo vigente, con reglas y productos actuales.', 3);

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PE-RETO-SOB', 'Sobre El Reto', 'Sobre de 10 cartas de la edición que dio inicio a Mitos y Leyendas.', 1, 'SOBRE', 'COMUN', 2990, 120, 'reto', 1);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PE-GOTI-MAZ', 'Mazo Mundo Gótico', 'Mazo preconstruido de 50 cartas con vampiros, licántropos y criaturas de la noche.', 1, 'MAZO', 'RARA', 12990, 35, 'gotico', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PE-NAHU-DIS', 'Display La Ira del Nahual', 'Caja sellada de 24 sobres de La Ira del Nahual, inspirada en las culturas mesoamericanas.', 1, 'DISPLAY', 'ULTRA_RARA', 64990, 8, 'nahual', 1);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PE-RAGN-SOB', 'Sobre Ragnarök', 'Sobre de 10 cartas con los dioses y guerreros de la mitología nórdica.', 1, 'SOBRE', 'COMUN', 2990, 90, 'ragnarok', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PE-DRAG-PRO', 'Carta promocional Espíritu de Dragón', 'Carta promocional con acabado foil de la edición Espíritu de Dragón, en protector rígido.', 1, 'CARTA', 'PROMOCIONAL', 19990, 5, 'dragon', 0);

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PB-ESPA-SOB', 'Sobre Espada Sagrada', 'Sobre de 11 cartas con caballeros, faeries y la leyenda artúrica.', 2, 'SOBRE', 'COMUN', 3490, 100, 'espada', 1);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PB-HELE-MAZ', 'Mazo Helénica', 'Mazo preconstruido de 50 cartas con héroes, titanes y dioses del Olimpo.', 2, 'MAZO', 'RARA', 13990, 30, 'helenica', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PB-DAAN-SOB', 'Sobre Hijos de Daana', 'Sobre de 11 cartas con druidas, sidhes y guerreros de la tradición celta.', 2, 'SOBRE', 'COMUN', 3490, 80, 'daana', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PB-RA-DIS', 'Display Dominios de Ra', 'Caja sellada de 24 sobres de Dominios de Ra, con faraones, sacerdotes y dioses egipcios.', 2, 'DISPLAY', 'ULTRA_RARA', 72990, 6, 'ra', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('PB-OLIM-MIT', 'Carta mítica foil Primer Bloque', 'Carta de rareza mítica con acabado foil, seleccionada de las ediciones de Primer Bloque.', 2, 'CARTA', 'MITICA', 24990, 4, 'olimpo', 1);

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('IM-BASE-SOB', 'Sobre Imperio', 'Sobre de 11 cartas del formato Imperio, legal para torneos vigentes.', 3, 'SOBRE', 'COMUN', 3990, 150, 'imperio', 1);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('IM-INIC-MAZ', 'Mazo de inicio Imperio', 'Mazo listo para jugar de 50 cartas con guía de reglas del formato Imperio.', 3, 'MAZO', 'RARA', 15990, 40, 'corona', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('IM-BASE-DIS', 'Display Imperio', 'Caja sellada de 24 sobres del formato Imperio, ideal para drafts y sellados.', 3, 'DISPLAY', 'ULTRA_RARA', 84990, 10, 'estandarte', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('IM-CARP-ACC', 'Carpeta coleccionista Imperio', 'Carpeta de 20 páginas con 9 bolsillos por página para guardar la colección.', 3, 'ACCESORIO', 'COMUN', 9990, 25, 'carpeta', 0);
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado) VALUES
    ('IM-PROT-ACC', 'Protectores Imperio', 'Paquete de 100 protectores mate de tamaño estándar para cartas.', 3, 'ACCESORIO', 'COMUN', 4990, 60, 'escudo', 0);

COMMIT;
