package cl.boveda.catalogo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.boveda.catalogo.comun.RecursoNoEncontradoException;
import cl.boveda.catalogo.comun.ReglaNegocioException;
import cl.boveda.catalogo.dto.EdicionResponse;
import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.dto.ProductoResponse;
import cl.boveda.catalogo.entity.Edicion;
import cl.boveda.catalogo.entity.Producto;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;
import cl.boveda.catalogo.mapper.ProductoMapper;
import cl.boveda.catalogo.repository.EdicionRepository;
import cl.boveda.catalogo.repository.FiltroProductos;
import cl.boveda.catalogo.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productos;
    private final EdicionRepository ediciones;

    public ProductoService(ProductoRepository productos, EdicionRepository ediciones) {
        this.productos = productos;
        this.ediciones = ediciones;
    }

    @Transactional(readOnly = true)
    public List<EdicionResponse> ediciones() {
        return ediciones.findAllByOrderByOrdenAsc().stream().map(ProductoMapper::aRespuesta).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> buscar(String edicion, Rareza rareza, TipoProducto tipo, String texto,
                                         boolean soloDisponibles, OrdenCatalogo orden) {
        var filtro = FiltroProductos.con(edicion, rareza, tipo, texto, soloDisponibles, false);
        return productos.findAll(filtro, orden.orden()).stream().map(ProductoMapper::aRespuesta).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> todos() {
        return productos.findAllByOrderByIdAsc().stream().map(ProductoMapper::aRespuesta).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> destacados() {
        return productos.findByDestacadoTrueAndActivoTrueOrderByIdAsc().stream().map(ProductoMapper::aRespuesta).toList();
    }

    /** Un producto desactivado solo lo ve el administrador. */
    @Transactional(readOnly = true)
    public ProductoResponse obtener(Long id, boolean esAdministrador) {
        Producto producto = buscarProducto(id);
        if (!producto.isActivo() && !esAdministrador) {
            throw new RecursoNoEncontradoException("Producto", id);
        }
        return ProductoMapper.aRespuesta(producto);
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest datos) {
        if (productos.existsBySku(datos.sku())) {
            throw new ReglaNegocioException("Ya existe un producto con el SKU " + datos.sku(), HttpStatus.CONFLICT);
        }
        Producto producto = new Producto();
        ProductoMapper.copiar(datos, buscarEdicion(datos.edicion()), producto);
        return ProductoMapper.aRespuesta(productos.save(producto));
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest datos) {
        Producto producto = buscarProducto(id);
        if (productos.existsBySkuAndIdNot(datos.sku(), id)) {
            throw new ReglaNegocioException("Ya existe un producto con el SKU " + datos.sku(), HttpStatus.CONFLICT);
        }
        ProductoMapper.copiar(datos, buscarEdicion(datos.edicion()), producto);
        return ProductoMapper.aRespuesta(producto);
    }

    @Transactional
    public ProductoResponse cambiarEstado(Long id, boolean activo) {
        Producto producto = buscarProducto(id);
        producto.setActivo(activo);
        return ProductoMapper.aRespuesta(producto);
    }

    @Transactional
    public ProductoResponse ajustarStock(Long id, int stock) {
        Producto producto = buscarProducto(id);
        producto.setStock(stock);
        return ProductoMapper.aRespuesta(producto);
    }

    private Producto buscarProducto(Long id) {
        return productos.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
    }

    private Edicion buscarEdicion(String codigo) {
        return ediciones.findByCodigo(codigo)
            .orElseThrow(() -> new ReglaNegocioException("La edición " + codigo + " no existe"));
    }
}
