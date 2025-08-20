ALTER TABLE topico
MODIFY mensaje VARCHAR(500) NOT NULL;

ALTER TABLE topico
ADD CONSTRAINT uk_titulo_mensaje UNIQUE (titulo, mensaje);