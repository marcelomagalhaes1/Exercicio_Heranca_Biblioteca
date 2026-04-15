public class Artigo extends Publicacao {

	private String resumo;

	public Artigo(String titulo, String dataPublicacao, double valorMulta, String resumo) {
		super(titulo, dataPublicacao, valorMulta);
		this.resumo = resumo;
	}

	public String getResumo() {
		return resumo;
	}

	public String getDetalhes() {
		return "Artigo: " + getTitulo() +
				"\nData de publicacao: " + getDataPublicacao() +
				"\nResumo: " + resumo +
				"\nValor da multa: R$" + getValorMulta();
	}
}
