package cl.boveda.catalogo.controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.boveda.catalogo.comun.ReglaNegocioException;
import cl.boveda.catalogo.comun.RespuestaApi;
import cl.boveda.catalogo.dto.ItemReservadoResponse;
import cl.boveda.catalogo.dto.ReservaRequest;
import cl.boveda.catalogo.service.ReservaService;

/**
 * Endpoints que solo llama ms-pedidos dentro de la red de Docker. El gateway no publica
 * /interno y cada llamada debe traer la clave compartida en X-Clave-Interna.
 */
@RestController
@RequestMapping("/interno/productos")
public class ReservaController {

    public static final String CABECERA = "X-Clave-Interna";

    private final ReservaService servicio;
    private final byte[] claveInterna;

    public ReservaController(ReservaService servicio, @Value("${servicio.clave-interna}") String claveInterna) {
        this.servicio = servicio;
        this.claveInterna = claveInterna.getBytes(StandardCharsets.UTF_8);
    }

    @PostMapping("/reservar")
    public RespuestaApi<List<ItemReservadoResponse>> reservar(@RequestHeader(value = CABECERA, required = false) String clave,
                                                             @Valid @RequestBody ReservaRequest datos) {
        validarClave(clave);
        return RespuestaApi.ok("Stock reservado", servicio.reservar(datos.items()));
    }

    @PostMapping("/liberar")
    public RespuestaApi<Void> liberar(@RequestHeader(value = CABECERA, required = false) String clave,
                                     @Valid @RequestBody ReservaRequest datos) {
        validarClave(clave);
        servicio.liberar(datos.items());
        return RespuestaApi.ok("Stock devuelto", null);
    }

    private void validarClave(String clave) {
        if (clave == null || !MessageDigest.isEqual(claveInterna, clave.getBytes(StandardCharsets.UTF_8))) {
            throw new ReglaNegocioException("Clave interna inválida", HttpStatus.FORBIDDEN);
        }
    }
}
