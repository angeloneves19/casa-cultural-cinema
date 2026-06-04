/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinema.controller;
import com.casacultural.cinema.model.Analise;
import com.casacultural.cinema.model.Filme;
import com.casacultural.cinema.repository.AnaliseRepository;
import com.casacultural.cinema.repository.FilmeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author Ângelo
 */
@RestController
@RequestMapping("/api")
public class FilmeRestController {

    private final FilmeRepository filmeRepository;
    private final AnaliseRepository analiseRepository;

    public FilmeRestController(FilmeRepository filmeRepository,
                               AnaliseRepository analiseRepository) {
        this.filmeRepository = filmeRepository;
        this.analiseRepository = analiseRepository;
    }

    @GetMapping("/filmes")
    public ResponseEntity<List<Filme>> listarFilmes() {
        return ResponseEntity.ok(filmeRepository.findAll());
    }

    @GetMapping("/filmes/{id}")
    public ResponseEntity<Filme> buscarFilme(@PathVariable Long id) {
        Optional<Filme> filme = filmeRepository.findById(id);
        return filme.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/filmes")
    public ResponseEntity<Filme> cadastrarFilme(@RequestBody Filme filme) {
        Filme salvo = filmeRepository.save(filme);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/filmes/{id}")
    public ResponseEntity<Filme> atualizarFilme(@PathVariable Long id,
                                                 @RequestBody Filme filmeAtualizado) {
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Filme filme = filmeOpt.get();
        filme.setTitulo(filmeAtualizado.getTitulo());
        filme.setSinopse(filmeAtualizado.getSinopse());
        filme.setGenero(filmeAtualizado.getGenero());
        filme.setAnoLancamento(filmeAtualizado.getAnoLancamento());
        return ResponseEntity.ok(filmeRepository.save(filme));
    }

    @DeleteMapping("/filmes/{id}")
    public ResponseEntity<Void> removerFilme(@PathVariable Long id) {
        if (!filmeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        filmeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filmes/{id}/analises")
    public ResponseEntity<List<Analise>> listarAnalises(@PathVariable Long id) {
        if (!filmeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(analiseRepository.findByFilmeId(id));
    }

    @PostMapping("/filmes/{id}/analises")
    public ResponseEntity<Analise> adicionarAnalise(@PathVariable Long id,
                                                     @RequestBody Analise analise) {
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        analise.setFilme(filmeOpt.get());
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(analiseRepository.save(analise));
    }

    @PutMapping("/analises/{id}")
    public ResponseEntity<Analise> atualizarAnalise(@PathVariable Long id,
                                                     @RequestBody Analise analiseAtualizada) {
        Optional<Analise> analiseOpt = analiseRepository.findById(id);
        if (analiseOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Analise analise = analiseOpt.get();
        analise.setAnalise(analiseAtualizada.getAnalise());
        analise.setNota(analiseAtualizada.getNota());
        return ResponseEntity.ok(analiseRepository.save(analise));
    }

    @DeleteMapping("/analises/{id}")
    public ResponseEntity<Void> removerAnalise(@PathVariable Long id) {
        if (!analiseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        analiseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}