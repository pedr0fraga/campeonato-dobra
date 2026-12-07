package br.edu.arena.model;

import java.util.List;

public record Equipe(String nome, String teamKey, List<Lutador> lutadores) {}
