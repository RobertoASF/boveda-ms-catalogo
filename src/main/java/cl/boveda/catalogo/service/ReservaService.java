package cl.boveda.catalogo.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.boveda.catalogo.comun.RecursoNoEncontradoException;
import cl.boveda.catalogo.comun.ReglaNegocioException;
import cl.boveda.catalogo.dto.ItemReservaRequest;
import cl.boveda.catalogo.dto.ItemReservadoResponse;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.mapper.ProductoMapper;
import cl.boveda.catalogo.repository.ProductoRepository;

/**
 * Stock que consume ms-pedidos. La reserva es todo o nada: si un producto no alcanza,
 * la transacción revierte los descuentos ya hechos.
 */
@Service
public class ReservaService {

    private final ProductoRepository productos;

    public ReservaService(ProductoRepository productos) {
        this.productos = productos;
    }

    @Transactional
    public List<ItemReservadoResponse> reservar(List<ItemReservaRequest> items) {
        Map<Long, Integer> cantidades = agrupar(items);
        cantidades.forEach((id, cantidad) -> {
            if (productos.descontarStock(id, cantidad) == 0) {
                throw motivoRechazo(id, cantidad);
            }
        });
        return cantidades.entrySet().stream()
            .map(item -> ProductoMapper.aReservado(buscar(item.getKey()), item.getValue()))
            .toList();
    }

    @Transactional
    public void liberar(List<ItemReservaRequest> items) {
        agrupar(items).forEach((id, cantidad) -> {
            if (productos.devolverStock(id, cantidad) == 0) {
                throw new RecursoNoEncontradoException("Producto", id);
            }
        });
    }

    private static Map<Long, Integer> agrupar(List<ItemReservaRequest> items) {
        Map<Long, Integer> cantidades = new LinkedHashMap<>();
        items.forEach(item -> cantidades.merge(item.productoId(), item.cantidad(), Integer::sum));
        return cantidades;
    }

    private ReglaNegocioException motivoRechazo(Long id, int cantidad) {
        Producto producto = buscar(id);
        if (!producto.isActivo()) {
            return new ReglaNegocioException(producto.getNombre() + " ya no está a la venta", HttpStatus.CONFLICT);
        }
        return new ReglaNegocioException("Stock insuficiente de " + producto.getNombre()
            + ": quedan " + producto.getStock() + " y pediste " + cantidad, HttpStatus.CONFLICT);
    }

    private Producto buscar(Long id) {
        return productos.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
    }
}
