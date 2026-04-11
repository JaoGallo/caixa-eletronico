package caixaeletronico;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Caixa Eletrônico")
class CaixaEletronicoTest {

    @Mock
    private EstoqueNotas estoque;

    private CaixaEletronico caixa;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        caixa = new CaixaEletronico(estoque);
    }

    // -------------------------------------------------------
    // Cenários de erro
    // -------------------------------------------------------

    @Test
    @DisplayName("deve lançar exceção para valor não divisível por 10")
    void deveLancarExcecaoParaValorNaoDivisivelPor10() {
        assertThrows(ValorInvalidoException.class,
                () -> caixa.sacar(35));
    }

    @Test
    @DisplayName("deve lançar exceção para valor zero")
    void deveLancarExcecaoParaValorZero() {
        assertThrows(ValorInvalidoException.class,
                () -> caixa.sacar(0));
    }

    @Test
    @DisplayName("deve lançar exceção para valor negativo")
    void deveLancarExcecaoParaValorNegativo() {
        assertThrows(ValorInvalidoException.class,
                () -> caixa.sacar(-50));
    }

    // -------------------------------------------------------
    // Cenários felizes
    // -------------------------------------------------------

    @Test
    @DisplayName("deve retornar 1x R$10 para saque de R$10")
    void deveRetornarUmaNotaDe10() {
        when(estoque.temNotas(10)).thenReturn(true);

        SaqueResult result = caixa.sacar(10);

        assertEquals(1, result.quantidadeNota(10));
    }

    @Test
    @DisplayName("deve retornar 1x R$20 + 1x R$10 para saque de R$30")
    void deveRetornarNotasParaR30() {
        when(estoque.temNotas(20)).thenReturn(true);
        when(estoque.temNotas(10)).thenReturn(true);

        SaqueResult result = caixa.sacar(30);

        assertEquals(1, result.quantidadeNota(20));
        assertEquals(1, result.quantidadeNota(10));
    }

    @Test
    @DisplayName("deve retornar 1x R$100 para saque de R$100")
    void deveRetornarUmaNotaDe100() {
        when(estoque.temNotas(100)).thenReturn(true);

        SaqueResult result = caixa.sacar(100);

        assertEquals(1, result.quantidadeNota(100));
    }

    @Test
    @DisplayName("deve retornar 3x R$100 + 1x R$50 + 1x R$20 + 1x R$10 para saque de R$380")
    void deveRetornarNotasParaR380() {
        when(estoque.temNotas(100)).thenReturn(true);
        when(estoque.temNotas(50)).thenReturn(true);
        when(estoque.temNotas(20)).thenReturn(true);
        when(estoque.temNotas(10)).thenReturn(true);

        SaqueResult result = caixa.sacar(380);

        assertEquals(3, result.quantidadeNota(100));
        assertEquals(1, result.quantidadeNota(50));
        assertEquals(1, result.quantidadeNota(20));
        assertEquals(1, result.quantidadeNota(10));
    }

    // -------------------------------------------------------
    // Cenário com nota indisponível no estoque
    // -------------------------------------------------------

    @Test
    @DisplayName("deve usar nota menor quando nota maior está indisponível")
    void deveUsarNotaMenorQuandoNotaMaiorIndisponivel() {
        when(estoque.temNotas(100)).thenReturn(false);
        when(estoque.temNotas(50)).thenReturn(true);
        when(estoque.temNotas(20)).thenReturn(true);
        when(estoque.temNotas(10)).thenReturn(true);

        SaqueResult result = caixa.sacar(100);

        assertEquals(0, result.quantidadeNota(100));
        assertEquals(2, result.quantidadeNota(50));
    }
}
