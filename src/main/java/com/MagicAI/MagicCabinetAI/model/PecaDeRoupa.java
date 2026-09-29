package com.MagicAI.MagicCabinetAI.model;
import com.MagicAI.MagicCabinetAI.model.enums.CategoriaRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.EstampaRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.MaterialRoupa;
import com.MagicAI.MagicCabinetAI.model.enums.TipoRoupa;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "peca_de_roupa")
public class PecaDeRoupa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;


    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "estado_roupa", nullable = false)
    private String estadoRoupa;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_roupa", nullable = false)
    private TipoRoupa tipoRoupa;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_roupa", nullable = false)
    private CategoriaRoupa categoriaRoupa;

    @Enumerated(EnumType.STRING)
    @Column(name = "estampa_roupa")
    private EstampaRoupa estampaRoupa;

    @Enumerated(EnumType.STRING)
    @Column(name = "material_roupa")
    private MaterialRoupa materialRoupa;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public CategoriaRoupa getCategoriaRoupa() {
        return categoriaRoupa;
    }

    public void setCategoriaRoupa(CategoriaRoupa categoriaRoupa) {
        this.categoriaRoupa = categoriaRoupa;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getEstadoRoupa() {
        return estadoRoupa;
    }

    public void setEstadoRoupa(String estadoRoupa) {
        this.estadoRoupa = estadoRoupa;
    }

    public TipoRoupa getTipoRoupa() {
        return tipoRoupa;
    }

    public void setTipoRoupa(TipoRoupa tipoRoupa) {
        this.tipoRoupa = tipoRoupa;
    }

    public EstampaRoupa getEstampaRoupa() {
        return estampaRoupa;
    }

    public void setEstampaRoupa(EstampaRoupa estampaRoupa) {
        this.estampaRoupa = estampaRoupa;
    }

    public MaterialRoupa getMaterialRoupa() {
        return materialRoupa;
    }

    public void setMaterialRoupa(MaterialRoupa materialRoupa) {
        this.materialRoupa = materialRoupa;
    }
}
