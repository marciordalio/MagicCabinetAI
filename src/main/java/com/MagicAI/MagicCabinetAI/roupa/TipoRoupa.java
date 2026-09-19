package com.MagicAI.MagicCabinetAI.roupa;

public enum TipoRoupa {
    CAMISA(CategoriaRoupa.PARTE_DE_CIMA, "1"),
    CAMISETA(CategoriaRoupa.PARTE_DE_CIMA, "2"),
    BLUSA(CategoriaRoupa.PARTE_DE_CIMA, "3"),
    JAQUETA(CategoriaRoupa.PARTE_DE_CIMA, "4"),
    MOLETOM(CategoriaRoupa.PARTE_DE_CIMA, "5"),
    CALCA(CategoriaRoupa.PARTE_DE_BAIXO, "6"),
    BERMUDA(CategoriaRoupa.PARTE_DE_BAIXO, "7"),
    SAIA(CategoriaRoupa.PARTE_DE_BAIXO, "8"),
    TENIS(CategoriaRoupa.CALCADO, "9"),
    SAPATO(CategoriaRoupa.CALCADO, "10"),
    CHINELO(CategoriaRoupa.CALCADO, "11"),
    SANDALIA(CategoriaRoupa.CALCADO, "12"),
    BOTA(CategoriaRoupa.CALCADO, "13"),
    VESTIDO(CategoriaRoupa.PECA_UNICA, "14"),
    MACACAO(CategoriaRoupa.PECA_UNICA, "15"),
    BONE(CategoriaRoupa.ACESSORIO, "16"),
    CINTO(CategoriaRoupa.ACESSORIO, "17"),
    BOLSA(CategoriaRoupa.ACESSORIO, "18");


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
