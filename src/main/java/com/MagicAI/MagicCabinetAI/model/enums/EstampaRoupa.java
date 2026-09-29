package com.MagicAI.MagicCabinetAI.model.enums;

public enum EstampaRoupa {
    LISA("LISA"),
    LISTRADA("LISTRADA"),
    XADREZ("XADREZ"),
    FLORAL("FLORAL"),
    POA("POA");

    public String nomeEstampa;

    EstampaRoupa(String nomeEstampa) {
        this.nomeEstampa = nomeEstampa;
    }

    public void setNomeEstampa(String nomeEstampa) {
        this.nomeEstampa = nomeEstampa;
    }
}
