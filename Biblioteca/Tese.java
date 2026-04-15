public class Tese extends Publicacao {

	private int numeroPaginas;
	private String resumo;
	private String dataDefesa;
	private String instituicao;

	public Tese(String titulo, String dataPublicacao, double valorMulta, int numeroPaginas, String resumo, String dataDefesa, String instituicao) {
		super(titulo, dataPublicacao, valorMulta);
		this.numeroPaginas = numeroPaginas;
		this.resumo = resumo;
		this.dataDefesa = dataDefesa;
		this.instituicao = instituicao;
	}

	public int getNumeroPaginas() {
		return numeroPaginas;
	}

	public String getResumo() {
		return resumo;
	}

	public String getDataDefesa() {
		return dataDefesa;
	}

	public String getInstituicao() {
		return instituicao;
	}

	public String getDetalhes() {
		return "Tese: " + getTitulo() +
				"\nData de publicacao: " + getDataPublicacao() +
				"\nInstituicao: " + instituicao +
				"\nData da defesa: " + dataDefesa +
				"\nNumero de paginas: " + numeroPaginas +
				"\nResumo: " + resumo +
				"\nValor da multa: R$" + getValorMulta();
	}
}
