package br.edu.arena.model;

import br.edu.arena.utils.Elemento;
import br.edu.arena.utils.Habilidade;
import br.edu.arena.utils.ValorStat;

import java.util.List;
import java.util.Map;

public record Lutador(
        String nome,
        Elemento elemento,
        Map<Habilidade, ValorStat> habilidades,
        List<Habilidade> ordemCombate
) {}
