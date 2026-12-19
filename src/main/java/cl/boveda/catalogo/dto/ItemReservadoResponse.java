package cl.boveda.catalogo.dto;

public record ItemReservadoResponse(Long productoId, String sku, String nombre, Integer precioUnitario, Integer cantidad) {
}
