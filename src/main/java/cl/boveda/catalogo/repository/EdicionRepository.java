package cl.boveda.catalogo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.boveda.catalogo.entity.Edicion;

public interface EdicionRepository extends JpaRepository<Edicion, Integer> {

    Optional<Edicion> findByCodigo(String codigo);

    List<Edicion> findAllByOrderByOrdenAsc();
}
