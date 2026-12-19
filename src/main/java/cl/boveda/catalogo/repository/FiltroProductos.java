package cl.boveda.catalogo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import jakarta.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;

import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;

/** Arma la consulta del catálogo solo con los filtros que llegaron. */
public final class FiltroProductos {

    private FiltroProductos() {
    }

    public static Specification<Producto> con(String edicion, Rareza rareza, TipoProducto tipo, String texto,
                                              boolean soloDisponibles, boolean incluirInactivos) {
        return (raiz, consulta, cb) -> {
            List<Predicate> condiciones = new ArrayList<>();
            if (!incluirInactivos) {
                condiciones.add(cb.isTrue(raiz.get("activo")));
            }
            if (edicion != null && !edicion.isBlank()) {
                condiciones.add(cb.equal(raiz.get("edicion").get("codigo"), edicion));
            }
            if (rareza != null) {
                condiciones.add(cb.equal(raiz.get("rareza"), rareza));
            }
            if (tipo != null) {
                condiciones.add(cb.equal(raiz.get("tipo"), tipo));
            }
            if (texto != null && !texto.isBlank()) {
                String patron = "%" + texto.trim().toLowerCase(Locale.ROOT) + "%";
                condiciones.add(cb.or(
                    cb.like(cb.lower(raiz.get("nombre")), patron),
                    cb.like(cb.lower(raiz.get("descripcion")), patron)));
            }
            if (soloDisponibles) {
                condiciones.add(cb.greaterThan(raiz.get("stock"), 0));
            }
            return cb.and(condiciones.toArray(Predicate[]::new));
        };
    }
}
