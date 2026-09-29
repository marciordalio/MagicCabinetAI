CREATE TABLE IF NOT EXISTS peca_de_roupa (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    quantidade INT NOT NULL,
    estado_roupa VARCHAR(50) NOT NULL,
    categoria_roupa VARCHAR(50) NOT NULL,
    tipo_roupa VARCHAR(100) NOT NULL,
    estampa_roupa VARCHAR(100) NOT NULL,
    material_roupa VARCHAR(100) NOT NULL
);

INSERT INTO peca_de_roupa
(nome, categoria_roupa, quantidade, estado_roupa, tipo_roupa, estampa_roupa, material_roupa)
VALUES
    ('Calça Jeans Azul', 'PARTE_DE_BAIXO', 2, 'Bom', 'CALCA', 'LISA', 'JEANS'),
    ('Camiseta Branca', 'PARTE_DE_CIMA', 3, 'Bom', 'CAMISETA', 'LISA', 'ALGODAO'),
    ('Camiseta Preta', 'PARTE_DE_CIMA', 2, 'Bom', 'CAMISETA', 'LISA', 'ALGODAO'),
    ('Camisa Xadrez', 'PARTE_DE_CIMA', 1, 'Bom', 'CAMISA', 'XADREZ', 'ALGODAO'),
    ('Blusa de Linho', 'PARTE_DE_CIMA', 1, 'Excelente', 'BLUSA', 'LISA', 'LINHO'),
    ('Jaqueta de Couro', 'PARTE_DE_CIMA', 1, 'Bom', 'JAQUETA', 'LISA', 'COURO'),
    ('Moletom Cinza', 'PARTE_DE_CIMA', 2, 'Bom', 'MOLETOM', 'LISA', 'MOLETOM'),
    ('Bermuda Jeans', 'PARTE_DE_BAIXO', 2, 'Bom', 'BERMUDA', 'LISA', 'JEANS'),
    ('Saia Floral', 'PARTE_DE_BAIXO', 1, 'Bom', 'SAIA', 'FLORAL', 'LINHO'),
    ('Tênis Casual', 'CALCADO', 1, 'Bom', 'TENIS', 'LISA', 'COURO'),
    ('Sapato Social', 'CALCADO', 1, 'Bom', 'SAPATO', 'LISA', 'COURO'),
    ('Chinelo Preto', 'CALCADO', 1, 'Bom', 'CHINELO', 'LISA', 'COURO'),
    ('Sandália Floral', 'CALCADO', 1, 'Bom', 'SANDALIA', 'FLORAL', 'COURO'),
    ('Bota Marrom', 'CALCADO', 1, 'Bom', 'BOTA', 'LISA', 'COURO'),
    ('Vestido Floral', 'PECA_UNICA', 1, 'Bom', 'VESTIDO', 'FLORAL', 'LINHO'),
    ('Macacão Jeans', 'PECA_UNICA', 1, 'Bom', 'MACACAO', 'LISA', 'JEANS'),
    ('Boné Preto', 'ACESSORIO', 1, 'Bom', 'BONE', 'LISA', 'ALGODAO'),
    ('Cinto de Couro', 'ACESSORIO', 1, 'Bom', 'CINTO', 'LISA', 'COURO'),
    ('Bolsa de Couro', 'ACESSORIO', 1, 'Bom', 'BOLSA', 'LISA', 'COURO');