package cl.boveda.catalogo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import cl.boveda.catalogo.entity.Rareza;
import cl.boveda.catalogo.entity.TipoProducto;

public record ProductoRequest(
    @NotBlank(message = "El SKU es obligatorio")
    @Pattern(regexp = "^[A-Z0-9-]{3,30}$", message = "El SKU usa de 3 a 30 mayúsculas, números o guiones")
    String sku,

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    String nombre,

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 10, max = 1000, message = "La descripción debe tener entre 10 y 1000 caracteres")
    String descripcion,

    @NotBlank(message = "La edición es obligatoria")
    String edicion,

    @NotNull(message = "El tipo es obligatorio")
    TipoProducto tipo,

    @NotNull(message = "La rareza es obligatoria")
    Rareza rareza,

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 100, message = "El precio mínimo es $100")
    @Max(value = 5_000_000, message = "El precio máximo es $5.000.000")
    Integer precio,

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Max(value = 10_000, message = "El stock máximo es 10.000")
    Integer stock,

    @NotBlank(message = "La ilustración es obligatoria")
    @Pattern(regexp = "^[a-z0-9-]{2,40}$", message = "La ilustración usa minúsculas, números o guiones")
    String ilustracion,

    @Size(max = 500, message = "La URL de la imagen admite hasta 500 caracteres")
    @Pattern(regexp = "^$|^https://\\S+$", message = "La imagen debe ser una URL https")
    String imagenUrl,

    Boolean destacado) {
}
