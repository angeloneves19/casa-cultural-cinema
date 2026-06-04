/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinema.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
/**
 *
 * @author Ângelo
 */
@Entity
@Table(name = "analises")
public class Analise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "filme_id", nullable = false)
    private Filme filme;

    @NotBlank(message = "A análise não pode estar em branco")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String analise;

    @NotNull(message = "A nota é obrigatória")
    @Min(value = 1, message = "A nota mínima é 1")
    @Max(value = 10, message = "A nota máxima é 10")
    @Column(nullable = false)
    private Integer nota;

    public Analise() {}

    public Analise(Long id, Filme filme, String analise, Integer nota) {
        this.id = id;
        this.filme = filme;
        this.analise = analise;
        this.nota = nota;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }
    public String getAnalise() { return analise; }
    public void setAnalise(String analise) { this.analise = analise; }
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
}