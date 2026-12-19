package cl.boveda.catalogo.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.entity.Edicion;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.soporte.Datos;
import org.junit.jupiter.api.Test;

class ProductoMapperTest {

    private final Edicion edicion = Datos.producto(1L, "Sobre", 2990, 5).getEdicion();

    @Test
    void copiaLaImagenSinEspacios() {
        Producto destino = new Producto();
        ProductoMapper.copiar(Datos.solicitud("PE-001"), edicion, destino);
        assertThat(destino.getImagenUrl()).isEqualTo("https://cdn.ejemplo.cl/sobre.png");
        assertThat(ProductoMapper.aRespuesta(destino).imagenUrl()).isEqualTo("https://cdn.ejemplo.cl/sobre.png");
    }

    @Test
    void imagenVaciaQuedaNula() {
        ProductoRequest base = Datos.solicitud("PE-001");
        for (String imagen : new String[] {null, "  "}) {
            ProductoRequest datos = new ProductoRequest(base.sku(), base.nombre(), base.descripcion(), base.edicion(),
                base.tipo(), base.rareza(), base.precio(), base.stock(), base.ilustracion(), imagen, base.destacado());
            Producto destino = new Producto();
            destino.setImagenUrl("https://previa.cl/x.png");
            ProductoMapper.copiar(datos, edicion, destino);
            assertThat(destino.getImagenUrl()).isNull();
        }
    }
}
