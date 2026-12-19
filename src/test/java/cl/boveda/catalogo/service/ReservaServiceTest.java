package cl.boveda.catalogo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.boveda.catalogo.comun.RecursoNoEncontradoException;
import cl.boveda.catalogo.comun.ReglaNegocioException;
import cl.boveda.catalogo.dto.ItemReservaRequest;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.repository.ProductoRepository;
import cl.boveda.catalogo.soporte.Datos;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ProductoRepository productos;
    @InjectMocks
    private ReservaService servicio;

    @Test
    void reservaAgrupandoLineasDelMismoProducto() {
        when(productos.descontarStock(1L, 3)).thenReturn(1);
        when(productos.descontarStock(2L, 1)).thenReturn(1);
        when(productos.findById(1L)).thenReturn(Optional.of(Datos.producto(1L, "Sobre", 2990, 7)));
        when(productos.findById(2L)).thenReturn(Optional.of(Datos.producto(2L, "Mazo", 12990, 4)));

        var reservados = servicio.reservar(List.of(
            new ItemReservaRequest(1L, 2), new ItemReservaRequest(2L, 1), new ItemReservaRequest(1L, 1)));

        assertThat(reservados).hasSize(2);
        assertThat(reservados.get(0).cantidad()).isEqualTo(3);
        assertThat(reservados.get(0).precioUnitario()).isEqualTo(2990);
        assertThat(reservados.get(1).nombre()).isEqualTo("Mazo");
    }

    @Test
    void rechazaCuandoNoAlcanzaElStock() {
        when(productos.descontarStock(1L, 5)).thenReturn(0);
        when(productos.findById(1L)).thenReturn(Optional.of(Datos.producto(1L, "Sobre", 2990, 2)));

        assertThatThrownBy(() -> servicio.reservar(List.of(new ItemReservaRequest(1L, 5))))
            .isInstanceOf(ReglaNegocioException.class)
            .hasMessageContaining("quedan 2");
    }

    @Test
    void rechazaProductosRetirados() {
        Producto retirado = Datos.producto(1L, "Sobre", 2990, 9);
        retirado.setActivo(false);
        when(productos.descontarStock(1L, 1)).thenReturn(0);
        when(productos.findById(1L)).thenReturn(Optional.of(retirado));

        assertThatThrownBy(() -> servicio.reservar(List.of(new ItemReservaRequest(1L, 1))))
            .hasMessageContaining("ya no está a la venta");
    }

    @Test
    void rechazaProductosInexistentes() {
        when(productos.descontarStock(9L, 1)).thenReturn(0);
        when(productos.findById(9L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> servicio.reservar(List.of(new ItemReservaRequest(9L, 1))))
            .isInstanceOf(RecursoNoEncontradoException.class);
    }

    @Test
    void liberaElStock() {
        when(productos.devolverStock(1L, 2)).thenReturn(1);

        servicio.liberar(List.of(new ItemReservaRequest(1L, 2)));

        verify(productos).devolverStock(1L, 2);
    }

    @Test
    void liberarFallaConProductoInexistente() {
        when(productos.devolverStock(9L, 1)).thenReturn(0);

        assertThatThrownBy(() -> servicio.liberar(List.of(new ItemReservaRequest(9L, 1))))
            .isInstanceOf(RecursoNoEncontradoException.class);
    }
}
