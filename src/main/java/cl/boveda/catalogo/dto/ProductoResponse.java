package cl.boveda.catalogo.dto;

import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;

public record ProductoResponse(
    Long id,
    String sku,
    String nombre,
    String descripcion,
    EdicionResponse edicion,
    TipoProducto tipo,
    Rareza rareza,
    Integer precio,
    Integer stock,
    String ilustracion,
    String imagenUrl,
    boolean destacado,
    boolean activo) {
}
