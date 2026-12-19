-- Ediciones y los 16 productos del catálogo: 5 de Primera Era, 5 de Primer Bloque y 6 de Imperio (expansión Drácula).
-- Precios en pesos chilenos.

INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (1, 'PRIMERA_ERA', 'Primera Era', 'Las ediciones fundadoras del juego: El Reto, Mundo Gótico, La Ira del Nahual, Ragnarök y Espíritu de Dragón.', 1);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (2, 'PRIMER_BLOQUE', 'Primer Bloque', 'Espada Sagrada, Helénica, Hijos de Daana y Dominios de Ra, con sus civilizaciones y razas.', 2);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (3, 'IMPERIO', 'Imperio', 'El formato competitivo vigente. Su expansión más reciente es Drácula.', 3);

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

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-DIS', 'Display Drácula: Rey Vampiro + 1 Buy a Box al azar', 'Caja de 24 sobres de superación de Drácula con 1 buy a box exclusiva al azar entre 4 modelos. Cada sobre trae 1 carta real o superior, 3 cortesanos, 5 vasallos, 1 carta Inmortal y 1 oro con habilidad.', 3, 'DISPLAY', 'ULTRA_RARA', 65990, 12, 'imperio', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/Display_DRACULA_3D_04ddb90c-d0b8-4624-893e-f3563d9d261a.png?v=1789587030');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-DI3', '3 Display Drácula: Rey Vampiro + 3 Buy a Box al azar', 'Pack de 3 displays de Drácula (72 sobres de superación) con 3 buy a box exclusivas al azar.', 3, 'DISPLAY', 'ULTRA_RARA', 177990, 0, 'estandarte', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/DISPLAYDRACX3.png?v=1789593694');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-KCN', 'Kit Batalla Drácula: Cazadores Nocturnos', 'Kit de batalla con 1 oro conmemorativo Drácula 2026, 6 cartas nuevas y 4 reprints exclusivos del kit, más 8 sobres de superación.', 3, 'MAZO', 'RARA', 26990, 30, 'escudo', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/kit-batalla-dracula_cazadores_nocturnos.png?v=1789585224');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-KHN', 'Kit Batalla Drácula: Hijos de la Noche', 'Kit de batalla con 1 oro conmemorativo Drácula 2026, 6 cartas nuevas y 4 reprints exclusivos del kit, más 8 sobres de superación.', 3, 'MAZO', 'RARA', 26990, 30, 'gotico', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/kit-batalla-dracula_hijos_de_la_noche.png?v=1789585287');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-RUT', 'Producto Especial: Ruthven el Vampiro', 'Producto especial con 8 cartas nuevas y 7 reprints exclusivos, más 8 sobres de Drácula, para complementar tu estrategia.', 3, 'MAZO', 'MITICA', 29990, 20, 'corona', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/prod_especial_Ruthven.png?v=1789586435');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('IM-DRAC-CAR', 'Producto Especial: Carmilla la Condesa', 'Producto especial con 8 cartas nuevas y 7 reprints exclusivos, más 8 sobres de Drácula, para complementar tu estrategia.', 3, 'MAZO', 'MITICA', 29990, 20, 'dragon', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/prod_especial_Carmilla.png?v=1789586500');

COMMIT;
