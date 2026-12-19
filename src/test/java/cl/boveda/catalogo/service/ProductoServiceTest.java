package cl.boveda.catalogo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import cl.boveda.catalogo.comun.RecursoNoEncontradoException;
import cl.boveda.catalogo.comun.ReglaNegocioException;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.repository.EdicionRepository;
import cl.boveda.catalogo.repository.ProductoRepository;
import cl.boveda.catalogo.soporte.Datos;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productos;
    @Mock
    private EdicionRepository ediciones;
    @InjectMocks
    private ProductoService servicio;

    @Test
    void listaLasEdicionesEnOrden() {
        when(ediciones.findAllByOrderByOrdenAsc()).thenReturn(List.of(Datos.primeraEra()));
        assertThat(servicio.ediciones()).extracting("codigo").containsExactly("PRIMERA_ERA");
    }

    @Test
    @SuppressWarnings("unchecked")
    void buscaConElOrdenPedido() {
        when(productos.findAll(any(Specification.class), eq(OrdenCatalogo.PRECIO_ASC.orden())))
            .thenReturn(List.of(Datos.producto(1L, "Sobre", 2990, 5)));

        var resultado = servicio.buscar("PRIMERA_ERA", Rareza.COMUN, null, "sobre", true, OrdenCatalogo.PRECIO_ASC);

        assertThat(resultado).extracting("nombre").containsExactly("Sobre");
    }

    @Test
    void listaTodosYDestacados() {
        when(productos.findAllByOrderByIdAsc()).thenReturn(List.of(Datos.producto(1L, "A", 1000, 1)));
        when(productos.findByDestacadoTrueAndActivoTrueOrderByIdAsc()).thenReturn(List.of(Datos.producto(2L, "B", 1000, 1)));

        assertThat(servicio.todos()).hasSize(1);
        assertThat(servicio.destacados()).extracting("id").containsExactly(2L);
    }

    @Test
    void obtieneUnProductoActivo() {
        when(productos.findById(1L)).thenReturn(Optional.of(Datos.producto(1L, "Sobre", 2990, 5)));
        assertThat(servicio.obtener(1L, false).precio()).isEqualTo(2990);
    }

    @Test
    void unProductoInactivoNoSeMuestraAlPublico() {
        Producto inactivo = Datos.producto(1L, "Sobre", 2990, 5);
        inactivo.setActivo(false);
        when(productos.findById(1L)).thenReturn(Optional.of(inactivo));

        assertThatThrownBy(() -> servicio.obtener(1L, false)).isInstanceOf(RecursoNoEncontradoException.class);
        assertThat(servicio.obtener(1L, true).activo()).isFalse();
    }

    @Test
    void obtenerFallaSiNoExiste() {
        when(productos.findById(9L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> servicio.obtener(9L, true)).isInstanceOf(RecursoNoEncontradoException.class);
    }

    @Test
    void creaUnProducto() {
        when(productos.existsBySku("PE-001")).thenReturn(false);
        when(ediciones.findByCodigo("PRIMERA_ERA")).thenReturn(Optional.of(Datos.primeraEra()));
        when(productos.save(any(Producto.class))).thenAnswer(inv -> inv.getArgument(0));

        var creado = servicio.crear(Datos.solicitud("PE-001"));

        assertThat(creado.sku()).isEqualTo("PE-001");
        assertThat(creado.edicion().codigo()).isEqualTo("PRIMERA_ERA");
        assertThat(creado.destacado()).isTrue();
    }

    @Test
    void crearRechazaSkuRepetido() {
        when(productos.existsBySku("PE-001")).thenReturn(true);
        assertThatThrownBy(() -> servicio.crear(Datos.solicitud("PE-001"))).isInstanceOf(ReglaNegocioException.class);
    }

    @Test
    void crearRechazaEdicionInexistente() {
        when(ediciones.findByCodigo("PRIMERA_ERA")).thenReturn(Optional.empty());
        assertThatThrownBy(() -> servicio.crear(Datos.solicitud("PE-001"))).hasMessageContaining("no existe");
    }

    @Test
    void actualizaUnProducto() {
        Producto actual = Datos.producto(1L, "Antiguo", 1000, 1);
        when(productos.findById(1L)).thenReturn(Optional.of(actual));
        when(productos.existsBySkuAndIdNot("PE-001", 1L)).thenReturn(false);
        when(ediciones.findByCodigo("PRIMERA_ERA")).thenReturn(Optional.of(Datos.primeraEra()));

        var actualizado = servicio.actualizar(1L, Datos.solicitud("PE-001"));

        assertThat(actualizado.nombre()).isEqualTo("Sobre de prueba");
        assertThat(actualizado.stock()).isEqualTo(10);
    }

    @Test
    void actualizarRechazaSkuDeOtroProducto() {
        when(productos.findById(1L)).thenReturn(Optional.of(Datos.producto(1L, "A", 1000, 1)));
        when(productos.existsBySkuAndIdNot("PE-001", 1L)).thenReturn(true);

        assertThatThrownBy(() -> servicio.actualizar(1L, Datos.solicitud("PE-001"))).isInstanceOf(ReglaNegocioException.class);
    }

    @Test
    void cambiaEstadoYStock() {
        Producto producto = Datos.producto(1L, "A", 1000, 1);
        when(productos.findById(1L)).thenReturn(Optional.of(producto));

        assertThat(servicio.cambiarEstado(1L, false).activo()).isFalse();
        assertThat(servicio.ajustarStock(1L, 25).stock()).isEqualTo(25);
    }

    @Test
    void cadaOrdenTieneSuCriterio() {
        assertThat(OrdenCatalogo.NOMBRE.orden()).isEqualTo(Sort.by("nombre"));
        assertThat(OrdenCatalogo.PRECIO_DESC.orden().getOrderFor("precio").isDescending()).isTrue();
        assertThat(OrdenCatalogo.RECIENTES.orden().getOrderFor("fechaCreacion")).isNotNull();
        assertThat(OrdenCatalogo.RELEVANCIA.orden().getOrderFor("destacado").isDescending()).isTrue();
    }
}
