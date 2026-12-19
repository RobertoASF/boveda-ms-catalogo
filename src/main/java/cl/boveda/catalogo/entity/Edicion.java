package cl.boveda.catalogo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Formato de juego de Mitos y Leyendas: Primera Era, Primer Bloque o Imperio. */
@Entity
@Table(name = "ediciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Edicion {

    @Id
    private Integer id;

    @Column(nullable = false, unique = true, length = 30)
    private String codigo;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(length = 300)
    private String descripcion;

    @Column(nullable = false)
    private Integer orden;
}
