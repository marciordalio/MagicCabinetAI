package com.MagicAI.MagicCabinetAI.roupa.dto;

import com.MagicAI.MagicCabinetAI.roupa.CategoriaRoupa;
import com.MagicAI.MagicCabinetAI.roupa.TipoRoupa;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.NumberFormat;

public record PecaRoupaRes(
        @NotBlank
        @Size(max = 100)
        String nome,

        @NotBlank
        CategoriaRoupa categoria,

        @NumberFormat
        Integer quantidade,

        @NotBlank
        String estadoRoupa,

        @NotBlank
        TipoRoupa tipoRoupa

) {



}
