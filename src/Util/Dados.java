package Util;

import java.time.LocalDateTime;

import Entities.Movimentacao;
import Entities.Pessoa;

public class Dados {
	public static void carregarMovimentacoes(Pessoa pessoa) {

		pessoa.adicionarMovimentacao(new Movimentacao(85.50, "Necessidade", LocalDateTime.of(2026, 1, 3, 10, 15)));
		pessoa.adicionarMovimentacao(new Movimentacao(42.90, "Desejo", LocalDateTime.of(2026, 1, 8, 14, 20)));
		pessoa.adicionarMovimentacao(new Movimentacao(120.00, "Investimento", LocalDateTime.of(2026, 1, 17, 9, 45)));
		pessoa.adicionarMovimentacao(new Movimentacao(67.30, "Necessidade", LocalDateTime.of(2026, 1, 25, 18, 10)));

		pessoa.adicionarMovimentacao(new Movimentacao(150.00, "Necessidade", LocalDateTime.of(2026, 2, 2, 11, 30)));
		pessoa.adicionarMovimentacao(new Movimentacao(79.90, "Desejo", LocalDateTime.of(2026, 2, 7, 16, 40)));
		pessoa.adicionarMovimentacao(new Movimentacao(200.00, "Investimento", LocalDateTime.of(2026, 2, 12, 8, 15)));
		pessoa.adicionarMovimentacao(new Movimentacao(54.70, "Necessidade", LocalDateTime.of(2026, 2, 23, 13, 55)));

		pessoa.adicionarMovimentacao(new Movimentacao(92.00, "Necessidade", LocalDateTime.of(2026, 3, 1, 9, 20)));
		pessoa.adicionarMovimentacao(new Movimentacao(135.00, "Desejo", LocalDateTime.of(2026, 3, 6, 17, 5)));
		pessoa.adicionarMovimentacao(new Movimentacao(250.00, "Investimento", LocalDateTime.of(2026, 3, 11, 12, 45)));
		pessoa.adicionarMovimentacao(new Movimentacao(48.90, "Necessidade", LocalDateTime.of(2026, 3, 28, 19, 30)));

		pessoa.adicionarMovimentacao(new Movimentacao(110.00, "Necessidade", LocalDateTime.of(2026, 4, 4, 8, 10)));
		pessoa.adicionarMovimentacao(new Movimentacao(69.90, "Desejo", LocalDateTime.of(2026, 4, 9, 15, 25)));
		pessoa.adicionarMovimentacao(new Movimentacao(180.00, "Investimento", LocalDateTime.of(2026, 4, 14, 10, 50)));
		pessoa.adicionarMovimentacao(new Movimentacao(73.40, "Necessidade", LocalDateTime.of(2026, 4, 26, 18, 45)));

		pessoa.adicionarMovimentacao(new Movimentacao(95.00, "Necessidade", LocalDateTime.of(2026, 5, 3, 9, 35)));
		pessoa.adicionarMovimentacao(new Movimentacao(124.80, "Desejo", LocalDateTime.of(2026, 5, 10, 14, 15)));
		pessoa.adicionarMovimentacao(new Movimentacao(300.00, "Investimento", LocalDateTime.of(2026, 5, 19, 11, 5)));
		pessoa.adicionarMovimentacao(new Movimentacao(58.60, "Necessidade", LocalDateTime.of(2026, 5, 27, 17, 20)));
    }
}
