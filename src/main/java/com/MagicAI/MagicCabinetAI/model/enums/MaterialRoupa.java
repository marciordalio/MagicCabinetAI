package com.MagicAI.MagicCabinetAI.model.enums;

public enum MaterialRoupa {
    JEANS("JEANS"),
    ALGODAO("ALGODAO"),
    LINHO("LINHO"),
    COURO("COURO"),
    MOLETOM("MOLETOM");

    private final String nomeMaterial;

    MaterialRoupa(String nomeMaterial) {
        this.nomeMaterial = nomeMaterial;
    }

    public String getNomeMaterial() {
        return nomeMaterial;
    }
}
