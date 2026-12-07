package br.edu.arena.service;

import br.edu.arena.model.Equipe;
import br.edu.arena.model.Lutador;
import br.edu.arena.repository.ArenaRepository;
import br.edu.arena.utils.Habilidade;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import static br.edu.arena.utils.Elemento.*;
import static br.edu.arena.utils.Habilidade.*;
import static br.edu.arena.utils.ValorStat.*;

@Service
public class EquipeService {
    private static final String EQUIPES = "/api/equipes";
    private static final String LUTADORES = "/api/lutadores";
    private final ArenaRepository arena;

    public EquipeService(ArenaRepository arena) {
        this.arena = arena;
    }

    public ResponseEntity<String> cadastrarModelo(String chave) {
        var ignis = new Lutador("Ignis", FOGO,
                Map.of(FORCA, CEM, VELOCIDADE, OITENTA_E_CINCO, STAMINA, SETENTA,
                        INTELIGENCIA, SESSENTA, DOMINIO_TECNICA, CINQUENTA),
                List.of(FORCA, VELOCIDADE, STAMINA));

        var nami = new Lutador("Nami", AGUA,
                Map.of(FORCA, CINQUENTA, VELOCIDADE, SESSENTA, STAMINA, OITENTA_E_CINCO,
                        INTELIGENCIA, CEM, DOMINIO_TECNICA, SETENTA),
                List.of(INTELIGENCIA, STAMINA, DOMINIO_TECNICA));

        var atlas = new Lutador("Atlas", TERRA,
                Map.of(FORCA, OITENTA_E_CINCO, VELOCIDADE, CINQUENTA, STAMINA, CEM,
                        INTELIGENCIA, SESSENTA, DOMINIO_TECNICA, SETENTA),
                List.of(STAMINA, FORCA, DOMINIO_TECNICA));

        return cadastrar(new Equipe("Guardiões da Dobra", chave, List.of(ignis, nami, atlas)), chave);
    }

    public ResponseEntity<String> cadastrar(Equipe equipe, String chave) {
        return encaminhar(HttpMethod.POST, EQUIPES, chave, equipe);
    }

    public ResponseEntity<String> listarEquipes() {
        return consultar(EQUIPES);
    }

    public ResponseEntity<String> buscarEquipe(long id) {
        return consultar(EQUIPES + "/" + id);
    }

    public ResponseEntity<String> listarLutadores(long id) {
        return consultar(EQUIPES + "/" + id + "/lutadores");
    }

    public ResponseEntity<String> buscarLutador(long id) {
        return consultar(LUTADORES + "/" + id);
    }

    public ResponseEntity<String> reporLutador(long id, String chave, Lutador lutador) {
        return encaminhar(HttpMethod.POST, EQUIPES + "/" + id + "/lutadores", chave, lutador);
    }

    public ResponseEntity<String> atualizarLutador(long id, String chave, Lutador lutador) {
        return encaminhar(HttpMethod.PUT, LUTADORES + "/" + id, chave, lutador);
    }

    public ResponseEntity<String> atualizarOrdem(long id, String chave, List<Habilidade> ordem) {
        return encaminhar(HttpMethod.PUT, LUTADORES + "/" + id + "/ordem-combate", chave, ordem);
    }

    public ResponseEntity<String> excluirLutador(long id, String chave) {
        return encaminhar(HttpMethod.DELETE, LUTADORES + "/" + id, chave, null);
    }

    public ResponseEntity<String> excluirEquipe(long id, String chave) {
        return encaminhar(HttpMethod.DELETE, EQUIPES + "/" + id, chave, null);
    }

    private ResponseEntity<String> consultar(String rota) {
        return encaminhar(HttpMethod.GET, rota, null, null);
    }

    private ResponseEntity<String> encaminhar(HttpMethod metodo, String rota, String chave, Object corpo) {
        var resposta = arena.enviar(metodo, rota, chave, corpo);
        var retorno = ResponseEntity.status(resposta.getStatusCode());
        MediaType tipo = resposta.getHeaders().getContentType();
        if (tipo != null) {
            retorno.contentType(tipo);
        }
        return retorno.body(resposta.getBody());
    }
}
