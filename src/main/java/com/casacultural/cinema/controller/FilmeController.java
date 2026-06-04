/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinema.controller;
import com.casacultural.cinema.model.Analise;
import com.casacultural.cinema.model.Filme;
import com.casacultural.cinema.repository.AnaliseRepository;
import com.casacultural.cinema.repository.FilmeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

/**
 *
 * @author Ângelo
 */
@Controller
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeRepository filmeRepository;
    private final AnaliseRepository analiseRepository;

    public FilmeController(FilmeRepository filmeRepository,
                           AnaliseRepository analiseRepository) {
        this.filmeRepository = filmeRepository;
        this.analiseRepository = analiseRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("filmes", filmeRepository.findAll());
        model.addAttribute("totalFilmes", filmeRepository.count());
        return "filmes/lista";
    }

    @GetMapping("/novo")
    public String formularioCadastro(Model model) {
        model.addAttribute("filme", new Filme());
        return "filmes/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("filme") Filme filme,
                         BindingResult resultado,
                         RedirectAttributes redirectAttributes) {
        if (resultado.hasErrors()) {
            return "filmes/cadastro";
        }
        filmeRepository.save(filme);
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Filme \"" + filme.getTitulo() + "\" cadastrado com sucesso!");
        return "redirect:/filmes";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return "redirect:/filmes";
        }
        Filme filme = filmeOpt.get();
        filme.setAnalises(analiseRepository.findByFilmeId(id));
        model.addAttribute("filme", filme);
        model.addAttribute("novaAnalise", new Analise());
        return "filmes/detalhes";
    }

    @PostMapping("/{id}/analise")
    public String adicionarAnalise(@PathVariable Long id,
                                   @Valid @ModelAttribute("novaAnalise") Analise analise,
                                   BindingResult resultado,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return "redirect:/filmes";
        }
        Filme filme = filmeOpt.get();
        if (resultado.hasErrors()) {
            filme.setAnalises(analiseRepository.findByFilmeId(id));
            model.addAttribute("filme", filme);
            return "filmes/detalhes";
        }
        Analise novaAnalise = new Analise();
        novaAnalise.setFilme(filme);
        novaAnalise.setAnalise(analise.getAnalise());
        novaAnalise.setNota(analise.getNota());
        analiseRepository.save(novaAnalise);
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Análise adicionada com sucesso!");
        return "redirect:/filmes/" + id;
    }

    @GetMapping("/{id}/editar")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return "redirect:/filmes";
        }
        model.addAttribute("filme", filmeOpt.get());
        return "filmes/editar";
    }

    @PostMapping("/{id}/editar")
    public String salvarEdicao(@PathVariable Long id,
                               @Valid @ModelAttribute("filme") Filme filmeAtualizado,
                               BindingResult resultado,
                               RedirectAttributes redirectAttributes) {
        if (resultado.hasErrors()) {
            return "filmes/editar";
        }
        Optional<Filme> filmeOpt = filmeRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return "redirect:/filmes";
        }
        Filme filme = filmeOpt.get();
        filme.setTitulo(filmeAtualizado.getTitulo());
        filme.setSinopse(filmeAtualizado.getSinopse());
        filme.setGenero(filmeAtualizado.getGenero());
        filme.setAnoLancamento(filmeAtualizado.getAnoLancamento());
        filmeRepository.save(filme);
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Filme atualizado com sucesso!");
        return "redirect:/filmes/" + id;
    }
}