package cl.boveda.catalogo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
import cl.boveda.catalogo.dto.EdicionResponse;
import cl.boveda.catalogo.dto.ProductoRequest;
import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.mapper.ProductoMapper;
import cl.boveda.catalogo.service.OrdenCatalogo;
import cl.boveda.catalogo.service.ProductoService;
import cl.boveda.catalogo.soporte.Datos;
import cl.boveda.catalogo.soporte.Tokens;

@WebMvcTest(ProductoController.class)
@Import(SeguridadConfig.class)
@ActiveProfiles("test")
class ProductoControllerTest {

    private static final String PRODUCTO = """
        {"sku":"PE-001","nombre":"Sobre El Reto","descripcion":"Sobre de 10 cartas","edicion":"PRIMERA_ERA",
         "tipo":"SOBRE","rareza":"COMUN","precio":2990,"stock":50,"ilustracion":"dragon","imagenUrl":"https://cdn.ejemplo.cl/sobre.png","destacado":true}
        """;

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private ProductoService servicio;

    @Test
    void lasEdicionesSonPublicas() throws Exception {
        when(servicio.ediciones()).thenReturn(List.of(new EdicionResponse(1, "PRIMERA_ERA", "Primera Era", null)));

        mvc.perform(get("/api/ediciones"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.datos[0].codigo").value("PRIMERA_ERA"));
    }

    @Test
    void elCatalogoEsPublicoYAceptaFiltros() throws Exception {
        when(servicio.buscar("IMPERIO", Rareza.MITICA, null, "dragón", true, OrdenCatalogo.PRECIO_DESC))
            .thenReturn(List.of(ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre", 2990, 5))));

        mvc.perform(get("/api/productos").param("edicion", "IMPERIO").param("rareza", "MITICA")
                .param("texto", "dragón").param("soloDisponibles", "true").param("orden", "PRECIO_DESC"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.datos[0].precio").value(2990));
    }

    @Test
    void unFiltroInvalidoDevuelve400() throws Exception {
        mvc.perform(get("/api/productos").param("rareza", "LEGENDARIA"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void destacadosYDetalleSonPublicos() throws Exception {
        when(servicio.destacados()).thenReturn(List.of());
        when(servicio.obtener(1L, false)).thenReturn(ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre", 2990, 5)));

        mvc.perform(get("/api/productos/destacados")).andExpect(status().isOk());
        mvc.perform(get("/api/productos/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.datos.nombre").value("Sobre"));
    }

    @Test
    void elAdministradorVeProductosInactivos() throws Exception {
        when(servicio.obtener(1L, true)).thenReturn(ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre", 2990, 5)));

        mvc.perform(get("/api/productos/1").with(Tokens.como(1, "ADMIN"))).andExpect(status().isOk());
    }

    @Test
    void unClienteConTokenNoEsAdministrador() throws Exception {
        when(servicio.obtener(1L, false)).thenReturn(ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre", 2990, 5)));

        mvc.perform(get("/api/productos/1").with(Tokens.como(5, "CLIENTE"))).andExpect(status().isOk());
    }

    @Test
    void soloElAdministradorListaTodo() throws Exception {
        when(servicio.todos()).thenReturn(List.of());

        mvc.perform(get("/api/productos/admin").with(Tokens.como(5, "CLIENTE"))).andExpect(status().isForbidden());
        mvc.perform(get("/api/productos/admin").with(Tokens.como(1, "ADMIN"))).andExpect(status().isOk());
    }

    @Test
    void crearSinTokenDevuelve401() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void elAdministradorCreaProductos() throws Exception {
        when(servicio.crear(any(ProductoRequest.class)))
            .thenReturn(ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre El Reto", 2990, 50)));

        mvc.perform(post("/api/productos").with(Tokens.como(1, "ADMIN"))
                .contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.mensaje").value("Producto creado"));
    }

    @Test
    void crearValidaLosCampos() throws Exception {
        mvc.perform(post("/api/productos").with(Tokens.como(1, "ADMIN")).contentType(MediaType.APPLICATION_JSON)
                .content("{\"sku\":\"x\",\"nombre\":\"\",\"precio\":10,\"stock\":-1}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.datos.sku").exists())
            .andExpect(jsonPath("$.datos.precio").exists())
            .andExpect(jsonPath("$.datos.stock").exists())
            .andExpect(jsonPath("$.datos.tipo").exists());
    }

    @Test
    void elAdministradorEditaStockYEstado() throws Exception {
        var respuesta = ProductoMapper.aRespuesta(Datos.producto(1L, "Sobre", 2990, 5));
        when(servicio.actualizar(eq(1L), any(ProductoRequest.class))).thenReturn(respuesta);
        when(servicio.ajustarStock(1L, 40)).thenReturn(respuesta);
        when(servicio.cambiarEstado(1L, true)).thenReturn(respuesta);
        when(servicio.cambiarEstado(1L, false)).thenReturn(respuesta);

        mvc.perform(put("/api/productos/1").with(Tokens.como(1, "ADMIN"))
                .contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isOk());
        mvc.perform(patch("/api/productos/1/stock").with(Tokens.como(1, "ADMIN"))
                .contentType(MediaType.APPLICATION_JSON).content("{\"stock\":40}"))
            .andExpect(status().isOk());
        mvc.perform(patch("/api/productos/1/activar").with(Tokens.como(1, "ADMIN"))).andExpect(status().isOk());
        mvc.perform(patch("/api/productos/1/desactivar").with(Tokens.como(1, "ADMIN")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.mensaje").value("Producto retirado de la venta"));
    }

    @Test
    void unClienteNoEditaProductos() throws Exception {
        mvc.perform(patch("/api/productos/1/desactivar").with(Tokens.como(5, "CLIENTE")))
            .andExpect(status().isForbidden());
    }
}
