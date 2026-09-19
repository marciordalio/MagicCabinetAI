package com.MagicAI.MagicCabinetAI.roupa;

import com.MagicAI.MagicCabinetAI.roupa.dto.PecaRoupaReq;
import com.MagicAI.MagicCabinetAI.roupa.dto.PecaRoupaRes;
import org.springframework.stereotype.Component;

@Component
public class PecaDeRoupaMapper {


    public PecaRoupaRes map(PecaDeRoupa roupa){

        return new PecaRoupaRes(
                roupa.getNome(),
                roupa.getCategoria(),
                roupa.getQuantidade(),
                roupa.getEstadoRoupa(),
                roupa.getTipoRoupa()
        );
    }

    public PecaDeRoupa map(PecaRoupaReq req){
        PecaDeRoupa pecaDeRoupa = new PecaDeRoupa();
        pecaDeRoupa.setCategoria(req.categoria());
        pecaDeRoupa.setNome(req.nome());
        pecaDeRoupa.setEstadoRoupa(req.estadoRoupa());
        pecaDeRoupa.setQuantidade(req.quantidade());
        pecaDeRoupa.setTipoRoupa(req.tipoRoupa());
        return pecaDeRoupa;
    }

}
