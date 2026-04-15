public class Livro extends Publicacao {

	private int edicao;
	private String editora;
	private String isbn;

	public Livro(String titulo, String dataPublicacao, double valorMulta, int edicao, String editora, String isbn) {
		super(titulo, dataPublicacao, valorMulta);
		this.edicao = edicao;
		this.editora = editora;
		this.isbn = isbn;
	}

	public int getEdicao() {
		return edicao;
	}

	public String getEditora() {
		return editora;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getDetalhes() {
		return "Livro: " + getTitulo() +
				"\nData de publicacao: " + getDataPublicacao() +
				"\nEditora: " + editora +
				"\nISBN: " + isbn +
				"\nEdicao: " + edicao +
				"\nValor da multa: R$" + getValorMulta();
	}
}
