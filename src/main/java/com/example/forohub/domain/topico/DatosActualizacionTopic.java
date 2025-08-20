package com.example.forohub.domain.topico;

public record DatosActualizacionTopic(
        /*@NotNull Long id,*/ // Tópico a actualizar, aunque usaremos @PathVariable
        String titulo,
        String mensaje
) {
}
