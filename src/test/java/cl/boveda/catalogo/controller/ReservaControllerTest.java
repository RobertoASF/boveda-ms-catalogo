package cl.boveda.catalogo.controller;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import cl.boveda.catalogo.config.SeguridadConfig;
import cl.boveda.catalogo.dto.ItemReservadoResponse;
import cl.boveda.catalogo.service.ReservaService;

@WebMvcTest(ReservaController.class)
@Import(SeguridadConfig.class)
@ActiveProfiles("test")
class ReservaControllerTest {

    private static final String RESERVA = "{\"items\":[{\"productoId\":1,\"cantidad\":2}]}";

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private ReservaService servicio;

    @Test
    void reservaConLaClaveInterna() throws Exception {
        when(servicio.reservar(anyList())).thenReturn(List.of(new ItemReservadoResponse(1L, "PE-1", "Sobre", 2990, 2)));

        mvc.perform(post("/interno/productos/reservar").header(ReservaController.CABECERA, "clave-interna-pruebas")
                .contentType(MediaType.APPLICATION_JSON).content(RESERVA))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.datos[0].precioUnitario").value(2990));
    }

    @Test
    void sinClaveInternaDevuelve403() throws Exception {
        mvc.perform(post("/interno/productos/reservar").contentType(MediaType.APPLICATION_JSON).content(RESERVA))
            .andExpect(status().isForbidden());
    }

    @Test
    void conClaveIncorrectaDevuelve403() throws Exception {
        mvc.perform(post("/interno/productos/liberar").header(ReservaController.CABECERA, "otra")
                .contentType(MediaType.APPLICATION_JSON).content(RESERVA))
            .andExpect(status().isForbidden());
    }

    @Test
    void liberaElStock() throws Exception {
        mvc.perform(post("/interno/productos/liberar").header(ReservaController.CABECERA, "clave-interna-pruebas")
                .contentType(MediaType.APPLICATION_JSON).content(RESERVA))
            .andExpect(status().isOk());
        verify(servicio).liberar(anyList());
    }

    @Test
    void validaLasCantidades() throws Exception {
        mvc.perform(post("/interno/productos/reservar").header(ReservaController.CABECERA, "clave-interna-pruebas")
                .contentType(MediaType.APPLICATION_JSON).content("{\"items\":[{\"productoId\":1,\"cantidad\":0}]}"))
            .andExpect(status().isBadRequest());
    }
}
