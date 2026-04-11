package caixaeletronico;

import java.util.Map;

public class SaqueResult {

    private final Map<Integer, Integer> notas;

    public SaqueResult(Map<Integer, Integer> notas) {
        this.notas = notas;
    }

    public int quantidadeNota(int denominacao) {
        return notas.getOrDefault(denominacao, 0);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("SaqueResult{");
        notas.forEach((nota, qtd) -> sb.append(qtd).append("x").append(nota).append(" "));
        sb.append("}");
        return sb.toString().trim();
    }
}
