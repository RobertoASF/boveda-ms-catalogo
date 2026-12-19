package cl.boveda.catalogo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;

import cl.boveda.catalogo.entity.Edicion;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;

@DataJpaTest
@ActiveProfiles("test")
class ProductoRepositoryTest {

    @Autowired
    private ProductoRepository productos;

    @Autowired
    private EdicionRepository ediciones;

    private Producto sobre;

    @BeforeEach
    void preparar() {
        Edicion primeraEra = ediciones.save(new Edicion(1, "PRIMERA_ERA", "Primera Era", null, 1));
        Edicion imperio = ediciones.save(new Edicion(3, "IMPERIO", "Imperio", null, 3));
        sobre = productos.save(nuevo("PE-1", "Sobre Dragón", primeraEra, TipoProducto.SOBRE, Rareza.COMUN, 2990, 5, true));
        productos.save(nuevo("IM-1", "Mazo Imperio", imperio, TipoProducto.MAZO, Rareza.RARA, 14990, 0, true));
        productos.save(nuevo("IM-2", "Carta retirada", imperio, TipoProducto.CARTA, Rareza.MITICA, 9990, 3, false));
    }

    private Producto nuevo(String sku, String nombre, Edicion edicion, TipoProducto tipo, Rareza rareza,
                           int precio, int stock, boolean activo) {
        Producto producto = new Producto();
        producto.setSku(sku);
        producto.setNombre(nombre);
        producto.setDescripcion("Producto " + nombre);
        producto.setEdicion(edicion);
        producto.setTipo(tipo);
        producto.setRareza(rareza);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setIlustracion("dragon");
        producto.setActivo(activo);
        return producto;
    }

    @Test
    void elFiltroSinCriteriosExcluyeLosInactivos() {
        assertThat(productos.findAll(FiltroProductos.con(null, null, null, null, false, false))).hasSize(2);
        assertThat(productos.findAll(FiltroProductos.con(null, null, null, null, false, true))).hasSize(3);
    }

    @Test
    void filtraPorEdicionTipoYRareza() {
        assertThat(productos.findAll(FiltroProductos.con("IMPERIO", Rareza.RARA, TipoProducto.MAZO, " ", false, false)))
            .extracting(Producto::getSku).containsExactly("IM-1");
    }

    @Test
    void buscaTextoSinDistinguirMayusculasYSoloDisponibles() {
        assertThat(productos.findAll(FiltroProductos.con("", null, null, "DRAGÓN", true, false)))
            .extracting(Producto::getSku).containsExactly("PE-1");
        assertThat(productos.findAll(FiltroProductos.con(null, null, null, null, true, false), Sort.by("precio")))
            .extracting(Producto::getSku).containsExactly("PE-1");
    }

    @Test
    void descuentaStockSoloSiAlcanza() {
        assertThat(productos.descontarStock(sobre.getId(), 6)).isZero();
        assertThat(productos.descontarStock(sobre.getId(), 5)).isEqualTo(1);
        assertThat(productos.findById(sobre.getId()).orElseThrow().getStock()).isZero();
    }

    @Test
    void devuelveStock() {
        assertThat(productos.devolverStock(sobre.getId(), 2)).isEqualTo(1);
        assertThat(productos.findById(sobre.getId()).orElseThrow().getStock()).isEqualTo(7);
    }

    @Test
    void consultasDerivadas() {
        assertThat(productos.existsBySku("PE-1")).isTrue();
        assertThat(productos.existsBySkuAndIdNot("PE-1", sobre.getId())).isFalse();
        assertThat(productos.findByDestacadoTrueAndActivoTrueOrderByIdAsc()).isEmpty();
        assertThat(productos.findAllByOrderByIdAsc()).hasSize(3);
        assertThat(sobre.getFechaCreacion()).isNotNull();
        assertThat(ediciones.findAllByOrderByOrdenAsc()).extracting(Edicion::getCodigo).containsExactly("PRIMERA_ERA", "IMPERIO");
        assertThat(ediciones.findByCodigo("IMPERIO")).isPresent();
    }
}
