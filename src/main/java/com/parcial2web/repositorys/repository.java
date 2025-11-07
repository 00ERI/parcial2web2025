package com.parcial2web.repositorys;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    Optional<Persona> findByDocumento(String documento);
}

public interface EstadoRepository extends JpaRepository<Estado, Integer> {
    Optional<Estado> findByDescripcion(String descripcion);
}

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer> {
    // Para el filtro de la solicitud en el punto 4
    boolean existsBySolicitanteAndEstadoDescripcionIn(Persona solicitante, List<String> estados);

    // Para el filtro de solicitud rechazada en el punto 4
    Optional<Solicitud> findTopBySolicitanteAndEstadoDescripcionOrderByFechaDesc(Persona solicitante, String estado);
}

public interface ValidacionRepository extends JpaRepository<Validacion, Integer> {
    Optional<Validacion> findByToken(String token);
    Optional<Validacion> findTopByEmailAndDocumentoOrderByFechaDesc(String email, String documento);
}
