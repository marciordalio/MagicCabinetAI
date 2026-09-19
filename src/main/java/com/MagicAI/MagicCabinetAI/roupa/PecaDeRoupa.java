package com.MagicAI.MagicCabinetAI.roupa;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", nullable = false)
    private CategoriaRoupa categoria;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "estado_roupa", nullable = false)
    private String estadoRoupa;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_roupa", nullable = false)
    private TipoRoupa tipoRoupa;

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

    public CategoriaRoupa getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaRoupa categoria) {
        this.categoria = categoria;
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
}
