package com.MagicAI.MagicCabinetAI.roupa;

public enum CategoriaRoupa {
    PARTE_DE_CIMA(0),
    PARTE_DE_BAIXO(1),
    CALCADO(2),
    ACESSORIO(3),
    PECA_UNICA(4);

    private int value;

    CategoriaRoupa(int value) {
        this.value = value;
    }


    public int getValue() {
        return value;
    }
}
