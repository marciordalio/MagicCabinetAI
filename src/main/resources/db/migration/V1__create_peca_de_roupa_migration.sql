CREATE TABLE IF NOT EXISTS peca_de_roupa (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    quantidade INT NOT NULL,
    estado_roupa VARCHAR(50) NOT NULL,
    tipo_roupa VARCHAR(100) NOT NULL
);