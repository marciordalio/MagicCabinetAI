package com.MagicAI.MagicCabinetAI.model.enums;

public enum CategoriaRoupa {
    PARTE_DE_CIMA("PARTE_DE_CIMA"),
    PARTE_DE_BAIXO("PARTE_DE_BAIXO"),
    CALCADO("CALCADO"),
    ACESSORIO("ACESSORIO"),
    PECA_UNICA("PECA_UNICA");

    private String nomeCategoria;

    CategoriaRoupa(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public String nomeCategoria() {
        return nomeCategoria;
    }
}
