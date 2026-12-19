package cl.boveda.catalogo.soporte;

import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.entity.Edicion;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;

/** Productos sintéticos para las pruebas; no son los del catálogo real. */
public final class Datos {

    private Datos() {
    }

    public static Edicion primeraEra() {
        return new Edicion(1, "PRIMERA_ERA", "Primera Era", "Formato clásico", 1);
    }

    public static Producto producto(Long id, String nombre, int precio, int stock) {
        Producto producto = new Producto();
        producto.setId(id);
        producto.setSku("SKU-" + id);
        producto.setNombre(nombre);
        producto.setDescripcion("Descripción de " + nombre);
        producto.setEdicion(primeraEra());
        producto.setTipo(TipoProducto.SOBRE);
        producto.setRareza(Rareza.COMUN);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setIlustracion("dragon");
        producto.setActivo(true);
        return producto;
    }

    public static ProductoRequest solicitud(String sku) {
        return new ProductoRequest(sku, "Sobre de prueba", "Sobre sintético para pruebas", "PRIMERA_ERA",
            TipoProducto.SOBRE, Rareza.RARA, 3990, 10, "dragon", " https://cdn.ejemplo.cl/sobre.png ", true);
    }
}
