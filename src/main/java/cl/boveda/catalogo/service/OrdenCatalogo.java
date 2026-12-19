package cl.boveda.catalogo.service;

import org.springframework.data.domain.Sort;

/** Criterios de orden que ofrece el catálogo. */
public enum OrdenCatalogo {
    RELEVANCIA(Sort.by(Sort.Order.desc("destacado"), Sort.Order.asc("id"))),
    NOMBRE(Sort.by("nombre")),
    PRECIO_ASC(Sort.by(Sort.Order.asc("precio"))),
    PRECIO_DESC(Sort.by(Sort.Order.desc("precio"))),
    RECIENTES(Sort.by(Sort.Order.desc("fechaCreacion"), Sort.Order.desc("id")));

    private final Sort orden;

    OrdenCatalogo(Sort orden) {
        this.orden = orden;
    }

    public Sort orden() {
        return orden;
    }
}
