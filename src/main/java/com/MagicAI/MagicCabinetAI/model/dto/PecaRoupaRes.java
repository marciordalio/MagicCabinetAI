package com.MagicAI.MagicCabinetAI.model.dto;

import com.MagicAI.MagicCabinetAI.model.enums.CategoriaRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.EstampaRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.MaterialRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.TipoRoupa;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.NumberFormat;

public record PecaRoupaRes(
        @NotBlank
        @Size(max = 100)
        String nome,

        @NotBlank
        CategoriaRoupa categoriaRoupa,

        @NumberFormat
        Integer quantidade,

        @NotBlank
        String estadoRoupa,

        @NotBlank
        TipoRoupa tipoRoupa,

        @NotBlank
        EstampaRoupa estampaRoupa,

        @NotBlank
        MaterialRoupa materialRoupa

) {

}
