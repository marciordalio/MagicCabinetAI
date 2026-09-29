package com.MagicAI.MagicCabinetAI.model.enums;

public enum TipoRoupa {
    CAMISA(CategoriaRoupa.PARTE_DE_CIMA, "CAMISA"),
    CAMISETA(CategoriaRoupa.PARTE_DE_CIMA, "CAMISETA"),
    BLUSA(CategoriaRoupa.PARTE_DE_CIMA, "BLUSA"),
    JAQUETA(CategoriaRoupa.PARTE_DE_CIMA, "JAQUETA"),
    MOLETOM(CategoriaRoupa.PARTE_DE_CIMA, "MOLETOM"),
    CALCA(CategoriaRoupa.PARTE_DE_BAIXO, "CALCA"),
    BERMUDA(CategoriaRoupa.PARTE_DE_BAIXO, "BERMUDA"),
    SAIA(CategoriaRoupa.PARTE_DE_BAIXO, "SAIA"),
    TENIS(CategoriaRoupa.CALCADO, "TENIS"),
    SAPATO(CategoriaRoupa.CALCADO, "SAPATO"),
    CHINELO(CategoriaRoupa.CALCADO, "CHINELO"),
    SANDALIA(CategoriaRoupa.CALCADO, "SANDALIA"),
    BOTA(CategoriaRoupa.CALCADO, "BOTA"),
    VESTIDO(CategoriaRoupa.PECA_UNICA, "VESTIDO"),
    MACACAO(CategoriaRoupa.PECA_UNICA, "MACACAO"),
    BONE(CategoriaRoupa.ACESSORIO, "BONE"),
    CINTO(CategoriaRoupa.ACESSORIO, "CINTO"),
    BOLSA(CategoriaRoupa.ACESSORIO, "BOLSA");


    private CategoriaRoupa categoriaRoupa;
    private String value;

    TipoRoupa(CategoriaRoupa categoriaRoupa, String value) {
        this.categoriaRoupa = categoriaRoupa;
        this.value = value;
    }


    public CategoriaRoupa getCategoriaRoupa() {
        return categoriaRoupa;
    }

    public String getValue() {
        return value;
    }
}
