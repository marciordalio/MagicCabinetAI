package com.MagicAI.MagicCabinetAI.controller;


import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaReq;
import com.MagicAI.MagicCabinetAI.model.dto.PecaRoupaRes;
import com.MagicAI.MagicCabinetAI.service.PecaDeRoupaService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/roupa")
@RestController
public class RoupaController {


    private PecaDeRoupaService roupaService;

    public RoupaController(PecaDeRoupaService roupaService) {
        this.roupaService = roupaService;
    }

    @GetMapping
    public ResponseEntity<List<PecaRoupaRes>> l (){
        return ResponseEntity
                .ok(roupaService.listarTodasPecasDeRoupas());

    }

    @GetMapping("/{id}")
    public ResponseEntity<PecaRoupaRes> getById(
            @Parameter(name = "id", description = "Busca a Peça de roupa pelo id", example = "1")
            @PathVariable Long id){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(roupaService.findById(id));
    }


    @PostMapping()
    public ResponseEntity<PecaRoupaRes> createPecaDeRoupa(@RequestBody PecaRoupaReq req){
       return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roupaService.createPecaRoupa(req));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> atualizarPecaDeRoupa(
            @PathVariable Long id,
            @RequestBody PecaRoupaReq req){
        roupaService.atlterarPecaDeRoupa(id, req);
        return ResponseEntity.status(HttpStatus.CREATED).body(String.format("Os campos %s foram atualizados", roupaService.getNomesCampos()));
    }


    @DeleteMapping
    public ResponseEntity<String> deletaPorId(
            @Parameter (name = "id", description = "Deleta por id")
            @PathVariable Long id
            ) {
        roupaService.deletaPorId(id);
        return ResponseEntity.ok(String.format("O %d deletado com sucesso!", id));
    }

}

