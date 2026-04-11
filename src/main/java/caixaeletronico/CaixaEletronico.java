package caixaeletronico;

import java.util.LinkedHashMap;
import java.util.Map;

public class CaixaEletronico {

    private final EstoqueNotas estoque;
    private final int[] NOTAS = {100, 50, 20, 10};

    public CaixaEletronico(EstoqueNotas estoque) {
        this.estoque = estoque;
    }

    public SaqueResult sacar(int valor) {
        if (valor <= 0 || valor % 10 != 0) {
            throw new ValorInvalidoException("Valor inválido: R$ " + valor);
        }

        Map<Integer, Integer> notas = new LinkedHashMap<>();
        int restante = valor;

        for (int nota : NOTAS) {
            if (estoque.temNotas(nota) && restante >= nota) {
                int quantidade = restante / nota;
                notas.put(nota, quantidade);
                restante -= nota * quantidade;
            }
        }

        return new SaqueResult(notas);
    }
}
