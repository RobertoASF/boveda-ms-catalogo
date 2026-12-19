package cl.boveda.catalogo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import cl.boveda.catalogo.comun.RespuestaApi;
import cl.boveda.catalogo.dto.EdicionResponse;
import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.dto.ProductoResponse;
import cl.boveda.catalogo.dto.StockRequest;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;
import cl.boveda.catalogo.service.OrdenCatalogo;
import cl.boveda.catalogo.service.ProductoService;

@RestController
@RequestMapping("/api")
public class ProductoController {

    private final ProductoService servicio;

    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/ediciones")
    public RespuestaApi<List<EdicionResponse>> ediciones() {
        return RespuestaApi.ok(servicio.ediciones());
    }

    @GetMapping("/productos")
    public RespuestaApi<List<ProductoResponse>> buscar(
            @RequestParam(required = false) String edicion,
            @RequestParam(required = false) Rareza rareza,
            @RequestParam(required = false) TipoProducto tipo,
            @RequestParam(required = false) String texto,
            @RequestParam(defaultValue = "false") boolean soloDisponibles,
            @RequestParam(defaultValue = "RELEVANCIA") OrdenCatalogo orden) {
        return RespuestaApi.ok(servicio.buscar(edicion, rareza, tipo, texto, soloDisponibles, orden));
    }

    @GetMapping("/productos/destacados")
    public RespuestaApi<List<ProductoResponse>> destacados() {
        return RespuestaApi.ok(servicio.destacados());
    }

    @GetMapping("/productos/{id}")
    public RespuestaApi<ProductoResponse> obtener(@PathVariable Long id, Authentication autenticacion) {
        return RespuestaApi.ok(servicio.obtener(id, esAdministrador(autenticacion)));
    }

    @GetMapping("/productos/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public RespuestaApi<List<ProductoResponse>> todos() {
        return RespuestaApi.ok(servicio.todos());
    }

    @PostMapping("/productos")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public RespuestaApi<ProductoResponse> crear(@Valid @RequestBody ProductoRequest datos) {
        return RespuestaApi.ok("Producto creado", servicio.crear(datos));
    }

    @PutMapping("/productos/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public RespuestaApi<ProductoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest datos) {
        return RespuestaApi.ok("Producto actualizado", servicio.actualizar(id, datos));
    }

    @PatchMapping("/productos/{id}/stock")
    @PreAuthorize("hasRole('ADMIN')")
    public RespuestaApi<ProductoResponse> ajustarStock(@PathVariable Long id, @Valid @RequestBody StockRequest datos) {
        return RespuestaApi.ok("Stock actualizado", servicio.ajustarStock(id, datos.stock()));
    }

    @PatchMapping("/productos/{id}/activar")
    @PreAuthorize("hasRole('ADMIN')")
    public RespuestaApi<ProductoResponse> activar(@PathVariable Long id) {
        return RespuestaApi.ok("Producto publicado", servicio.cambiarEstado(id, true));
    }

    @PatchMapping("/productos/{id}/desactivar")
    @PreAuthorize("hasRole('ADMIN')")
    public RespuestaApi<ProductoResponse> desactivar(@PathVariable Long id) {
        return RespuestaApi.ok("Producto retirado de la venta", servicio.cambiarEstado(id, false));
    }

    private static boolean esAdministrador(Authentication autenticacion) {
        return autenticacion != null && autenticacion.getAuthorities().stream()
            .anyMatch(permiso -> "ROLE_ADMIN".equals(permiso.getAuthority()));
    }
}
