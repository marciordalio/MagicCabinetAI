package com.MagicAI.MagicCabinetAI.model;

import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaReq;
import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaRes;
import org.springframework.stereotype.Component;

@Component
public class PecaDeRoupaMapper {


    public PecaRoupaRes map(PecaDeRoupa roupa){

        return new PecaRoupaRes(
                roupa.getNome(),
                roupa.getCategoriaRoupa(),
                roupa.getQuantidade(),
                roupa.getEstadoRoupa(),
                roupa.getTipoRoupa(),
                roupa.getEstampaRoupa(),
                roupa.getMaterialRoupa()
        );
    }

    public PecaDeRoupa map(PecaRoupaReq req){
        PecaDeRoupa pecaDeRoupa = new PecaDeRoupa();
        pecaDeRoupa.setCategoriaRoupa(req.categoriaRoupa());
        pecaDeRoupa.setNome(req.nome());
        pecaDeRoupa.setEstadoRoupa(req.estadoRoupa());
        pecaDeRoupa.setQuantidade(req.quantidade());
        pecaDeRoupa.setTipoRoupa(req.tipoRoupa());
        pecaDeRoupa.setEstampaRoupa(req.estampaRoupa());
        pecaDeRoupa.setMaterialRoupa(req.materialRoupa());
        return pecaDeRoupa;
    }

}
