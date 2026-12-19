-- Ediciones y los 16 productos del catálogo: 5 de Primera Era, 5 de Primer Bloque y 6 de Imperio (expansión Drácula).
-- Precios en pesos chilenos.

INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (1, 'PRIMERA_ERA', 'Primera Era', 'Las ediciones fundadoras del juego: El Reto, Mundo Gótico, La Ira del Nahual, Ragnarök y Espíritu de Dragón.', 1);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (2, 'PRIMER_BLOQUE', 'Primer Bloque', 'Espada Sagrada, Helénica, Hijos de Daana y Dominios de Ra, con sus civilizaciones y razas.', 2);
INSERT INTO ediciones (id, codigo, nombre, descripcion, orden) VALUES
    (3, 'IMPERIO', 'Imperio', 'El formato competitivo vigente. Su expansión más reciente es Drácula.', 3);

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PE-LOOT-2026', 'Lootbox Primera Era 2026 + 2 Buy a Box', 'Caja con 15 cartas exclusivas seleccionadas entre las mejores del formato Primera Era, con premios sorpresa en su interior. Pensada para comenzar o retomar el formato. Incluye 2 buy a box.', 1, 'SOBRE', 'RARA', 29990, 25, 'reto', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/MockupCajaCofre.png?v=1795728639');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PE-HALL-ABI', 'Producto Especial Halloween: Abismo + 1 Buy a Box', 'Edición de Halloween con 24 cartas nuevas para Ragnarök, Mundo Gótico y Espíritu de Dragón, con opciones para todas las razas y cartas de soporte. Trae 8 sobres de Leyendas Primera Era 4.0 y 1 buy a box.', 1, 'MAZO', 'MITICA', 29990, 20, 'gotico', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/RenderAbismo_a732582a-e172-46d9-833d-698d50828c22.png?v=1790286640');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PE-HALL-TIN', 'Producto Especial Halloween: Tinieblas + 1 Buy a Box', 'Edición de Halloween con 24 cartas nuevas para El Reto, La Ira del Nahual y Espíritu de Dragón, con opciones para todas las razas y cartas de soporte. Trae 8 sobres de Leyendas Primera Era 4.0 y 1 buy a box.', 1, 'MAZO', 'MITICA', 29990, 20, 'nahual', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/RenderTinieblas.png?v=1790286498');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PE-MUPE-HOR', 'Mundos Perdidos 2026: Horda Esteparia + Buy a Box', 'Expansión para el formato Primera Era Extendido centrada en Espíritu de Dragón: 15 cartas nuevas, 3 cartas rework y sobres de la edición. Incluye buy a box.', 1, 'MAZO', 'RARA', 26990, 30, 'dragon', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/mphorda.png?v=1782501215');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PE-MUPE-LOC', 'Mundos Perdidos 2026: Locura de Dragón + Buy a Box', 'Expansión para el formato Primera Era Extendido centrada en Ragnarök: 15 cartas nuevas, 3 cartas rework y sobres de la edición. Incluye buy a box.', 1, 'MAZO', 'RARA', 26990, 30, 'ragnarok', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/mplocura.png?v=1782501216');

INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PB-LPB45-DIS', 'Display Leyendas Primer Bloque 4.5 + 2 Buy a Box', 'Caja de sobres de la versión 4.5 de Leyendas Primer Bloque, marcados con el sello de la nueva versión. Suma cartas Secretas y sube a frecuencia Legendaria algunas cartas del meta actual. Incluye 2 buy a box.', 2, 'DISPLAY', 'ULTRA_RARA', 65990, 10, 'espada', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/Display-Leyendas-PB-4.5.png?v=1795467036');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PB-RAC-OLIM', 'Colección Racial Primer Bloque 2026: Olímpico + 4 Buy a Box', 'Base de Aliados Olímpicos para el formato Racial: 3 reprints, 3 reprints con arte alternativo, 2 reworks y 4 cartas nuevas. Incluye 4 buy a box.', 2, 'MAZO', 'RARA', 26990, 25, 'olimpo', 1, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/Coleccion_Racial_Olimpico_2026.png?v=1793132464');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PB-RAC-CABA', 'Colección Racial Primer Bloque 2026: Caballero + 4 Buy a Box', 'Base de Aliados Caballero para el formato Racial: 3 reprints, 3 reprints con arte alternativo, 2 reworks y 4 cartas nuevas. Incluye 4 buy a box.', 2, 'MAZO', 'RARA', 26990, 25, 'escudo', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/ColeccionRacialCaballero2026.png?v=1793127132');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PB-RAC-DRAG', 'Colección Racial Primer Bloque 2026: Dragón + 4 Buy a Box', 'Base de Aliados Dragón para el formato Racial: 3 reprints, 3 reprints con arte alternativo, 2 reworks y 4 cartas nuevas. Incluye 4 buy a box.', 2, 'MAZO', 'RARA', 26990, 25, 'dragon', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/Coleccion_Racial_Dragon_2026.png?v=1793128731');
INSERT INTO productos (sku, nombre, descripcion, edicion_id, tipo, rareza, precio, stock, ilustracion, destacado, imagen_url) VALUES
    ('PB-RAC-FAER', 'Colección Racial Primer Bloque 2026: Faerie + 4 Buy a Box', 'Base de Aliados Faerie para el formato Racial: 3 reprints, 3 reprints con arte alternativo, 2 reworks y 4 cartas nuevas. Incluye 4 buy a box.', 2, 'MAZO', 'RARA', 26990, 25, 'daana', 0, 'https://cdn.shopify.com/s/files/1/0103/3601/0303/files/Coleccion_Racial_Faerie_2026.png?v=1793132283');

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
