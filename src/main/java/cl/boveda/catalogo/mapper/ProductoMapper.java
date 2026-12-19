package cl.boveda.catalogo.mapper;

import cl.boveda.catalogo.dto.EdicionResponse;
import cl.boveda.catalogo.dto.ItemReservadoResponse;
import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.dto.ProductoResponse;
import cl.boveda.catalogo.entity.Edicion;
import cl.boveda.catalogo.entity.Producto;

public final class ProductoMapper {

    private ProductoMapper() {
    }

    public static EdicionResponse aRespuesta(Edicion edicion) {
        return new EdicionResponse(edicion.getId(), edicion.getCodigo(), edicion.getNombre(), edicion.getDescripcion());
    }

    public static ProductoResponse aRespuesta(Producto producto) {
        return new ProductoResponse(
            producto.getId(),
            producto.getSku(),
            producto.getNombre(),
            producto.getDescripcion(),
            aRespuesta(producto.getEdicion()),
            producto.getTipo(),
            producto.getRareza(),
            producto.getPrecio(),
            producto.getStock(),
            producto.getIlustracion(),
            producto.getImagenUrl(),
            producto.isDestacado(),
            producto.isActivo());
    }

    public static ItemReservadoResponse aReservado(Producto producto, int cantidad) {
        return new ItemReservadoResponse(producto.getId(), producto.getSku(), producto.getNombre(), producto.getPrecio(), cantidad);
    }

    /** Copia los datos editables; la edición se resuelve aparte porque llega como código. */
    public static void copiar(ProductoRequest datos, Edicion edicion, Producto destino) {
        destino.setSku(datos.sku());
        destino.setNombre(datos.nombre().trim());
        destino.setDescripcion(datos.descripcion().trim());
        destino.setEdicion(edicion);
        destino.setTipo(datos.tipo());
        destino.setRareza(datos.rareza());
        destino.setPrecio(datos.precio());
        destino.setStock(datos.stock());
        destino.setIlustracion(datos.ilustracion());
        destino.setImagenUrl(datos.imagenUrl() == null || datos.imagenUrl().isBlank() ? null : datos.imagenUrl().trim());
        destino.setDestacado(Boolean.TRUE.equals(datos.destacado()));
    }
}
