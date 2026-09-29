package com.MagicAI.MagicCabinetAI.service;

import com.MagicAI.MagicCabinetAI.repository.RoupaRepository;
import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaReq;
import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaRes;
import com.MagicAI.MagicCabinetAI.model.PecaDeRoupa;
import com.MagicAI.MagicCabinetAI.model.PecaDeRoupaMapper;
import com.MagicAI.MagicCabinetAI.excpetions.NotFound;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;




import java.util.ArrayList;
import java.util.List;

@Service
public class PecaDeRoupaService {

    private RoupaRepository roupaRepository;

    private PecaDeRoupaMapper pecaDeRoupaMapper;


    public PecaDeRoupaService(RoupaRepository roupaRepository, PecaDeRoupaMapper pecaDeRoupaMapper ) {
        this.roupaRepository = roupaRepository;
        this.pecaDeRoupaMapper = pecaDeRoupaMapper;
    }

    List<String> nomesCampos = new ArrayList<>();


    public PecaRoupaRes createPecaRoupa(PecaRoupaReq req){
        PecaDeRoupa pecaDeRoupa = pecaDeRoupaMapper.map(req);
        roupaRepository.save(pecaDeRoupa);

        return pecaDeRoupaMapper.map(pecaDeRoupa);
    }

    public PecaRoupaRes findById(Long id){
        PecaDeRoupa roupa = roupaRepository
                .findById(id)
                .orElseThrow(()-> new NotFound("Não encontrado o id"));

        return pecaDeRoupaMapper.map(roupa);
    }

    public PecaRoupaRes atlterarPecaDeRoupa(@RequestParam Long id, @RequestBody PecaRoupaReq req){

        PecaDeRoupa pecaDeRoupa = roupaRepository
                .findById(id)
                .orElseThrow(() -> new NotFound("Peça de roupa não encontrada!"));

        if (req.nome() != null){
            pecaDeRoupa.setNome(req.nome());
            nomesCampos.add("nome,");
        }

        if (req.categoriaRoupa() != null){
            pecaDeRoupa.setCategoriaRoupa(req.categoriaRoupa());
            nomesCampos.add("cateoria,");
        }

        if (req.estadoRoupa() != null){
            pecaDeRoupa.setCategoriaRoupa(req.categoriaRoupa());
            nomesCampos.add("estado da roupa,");
        }

        if (req.quantidade() != null){
            pecaDeRoupa.setQuantidade(req.quantidade());
            nomesCampos.add("quantidade,");
        }

        if (req.tipoRoupa() != null){
            pecaDeRoupa.setTipoRoupa(req.tipoRoupa());
            nomesCampos.add("tipo da roupa, ");
        }

        roupaRepository.save(pecaDeRoupa);
        return pecaDeRoupaMapper.map(pecaDeRoupa);
    }

    public void deletaPorId(Long id){
         roupaRepository.deleteById(id);
    }

    public List<PecaRoupaRes> listarPecasDeRoupas (){
        List<PecaDeRoupa> pecasDeRoupas = roupaRepository.findAll();
        List<PecaRoupaRes> pecaRoupaRes = new ArrayList<>();
        pecasDeRoupas.forEach(pecaDeRoupa -> pecaRoupaRes.add(pecaDeRoupaMapper.map(pecaDeRoupa)));
        return pecaRoupaRes;
    }

    public List<PecaRoupaRes> listarTodasPecasDeRoupas (){
        return roupaRepository
                .findAll()
                .stream()
                .map(x-> pecaDeRoupaMapper.map(x))
                .toList();
    }

    public List<String> getNomesCampos(){
        return nomesCampos;
    }

}
