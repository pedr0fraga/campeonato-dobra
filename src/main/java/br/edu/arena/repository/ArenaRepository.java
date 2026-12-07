package br.edu.arena.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Repository
public class ArenaRepository {
    private final RestClient arena;

    public ArenaRepository(RestClient.Builder builder, @Value("${arena.url}") String url) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(10000);
        arena = builder.baseUrl(url).requestFactory(factory).build();
    }

    public ResponseEntity<String> enviar(HttpMethod metodo, String rota, String chave, Object corpo) {
        var requisicao = arena.method(metodo).uri(rota)
                .header("X-Tunnel-Skip-AntiPhishing-Page", "true")
                .accept(MediaType.APPLICATION_JSON);

        if (chave != null) {
            requisicao.header("X-Team-Key", chave).contentType(MediaType.APPLICATION_JSON);
        }
        if (corpo != null) {
            requisicao.body(corpo);
        }

        return requisicao
                .retrieve()
                .onStatus(status -> status.isError(), (pedido, resposta) -> {
                    // Os erros de negócio da arena também são respostas da API local.
                })
                .toEntity(String.class);
    }
}
