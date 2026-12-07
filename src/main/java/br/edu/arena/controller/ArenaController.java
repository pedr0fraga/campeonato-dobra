package br.edu.arena.controller;

import br.edu.arena.model.Equipe;
import br.edu.arena.model.Lutador;
import br.edu.arena.service.EquipeService;
import br.edu.arena.utils.Habilidade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ArenaController {
    private static final String CHAVE = "X-Team-Key";
    private final EquipeService service;

    public ArenaController(EquipeService service) {
        this.service = service;
    }

    @PostMapping("/equipes/modelo")
    public ResponseEntity<String> cadastrarModelo(@RequestHeader(CHAVE) String chave) {
        return service.cadastrarModelo(chave);
    }

    @PostMapping("/equipes")
    public ResponseEntity<String> cadastrar(@RequestHeader(CHAVE) String chave, @RequestBody Equipe equipe) {
        return service.cadastrar(equipe, chave);
    }

    @GetMapping("/equipes")
    public ResponseEntity<String> listarEquipes() {
        return service.listarEquipes();
    }

    @GetMapping("/equipes/{id}")
    public ResponseEntity<String> buscarEquipe(@PathVariable long id) {
        return service.buscarEquipe(id);
    }

    @GetMapping("/equipes/{id}/lutadores")
    public ResponseEntity<String> listarLutadores(@PathVariable long id) {
        return service.listarLutadores(id);
    }

    @GetMapping("/lutadores/{id}")
    public ResponseEntity<String> buscarLutador(@PathVariable long id) {
        return service.buscarLutador(id);
    }

    @PostMapping("/equipes/{id}/lutadores")
    public ResponseEntity<String> reporLutador(@PathVariable long id, @RequestHeader(CHAVE) String chave,
                                               @RequestBody Lutador lutador) {
        return service.reporLutador(id, chave, lutador);
    }

    @PutMapping("/lutadores/{id}")
    public ResponseEntity<String> atualizarLutador(@PathVariable long id, @RequestHeader(CHAVE) String chave,
                                                    @RequestBody Lutador lutador) {
        return service.atualizarLutador(id, chave, lutador);
    }

    @PutMapping("/lutadores/{id}/ordem-combate")
    public ResponseEntity<String> atualizarOrdem(@PathVariable long id, @RequestHeader(CHAVE) String chave,
                                                  @RequestBody List<Habilidade> ordem) {
        return service.atualizarOrdem(id, chave, ordem);
    }

    @DeleteMapping("/lutadores/{id}")
    public ResponseEntity<String> excluirLutador(@PathVariable long id, @RequestHeader(CHAVE) String chave) {
        return service.excluirLutador(id, chave);
    }

    @DeleteMapping("/equipes/{id}")
    public ResponseEntity<String> excluirEquipe(@PathVariable long id, @RequestHeader(CHAVE) String chave) {
        return service.excluirEquipe(id, chave);
    }
}
