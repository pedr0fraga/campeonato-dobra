package br.edu.arena.utils;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;

public enum ValorStat {
    CINQUENTA(50),
    SESSENTA(60),
    SETENTA(70),
    OITENTA_E_CINCO(85),
    CEM(100);

    private final int pontos;

    ValorStat(int pontos) {
        this.pontos = pontos;
    }

    @JsonValue
    public int getPontos() {
        return pontos;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ValorStat deJson(JsonNode valor) {
        if (valor.isIntegralNumber() && valor.canConvertToInt()) {
            for (ValorStat stat : values()) {
                if (stat.pontos == valor.intValue()) {
                    return stat;
                }
            }
        }
        throw new IllegalArgumentException("Use 50, 60, 70, 85 ou 100 como número inteiro.");
    }
}
