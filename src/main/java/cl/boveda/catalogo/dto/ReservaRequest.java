package cl.boveda.catalogo.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record ReservaRequest(
    @NotEmpty(message = "La reserva necesita al menos un producto")
    @Size(max = 30, message = "La reserva admite hasta 30 productos distintos")
    List<@Valid ItemReservaRequest> items) {
}
