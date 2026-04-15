import java.util.ArrayList;

public abstract class Publicacao {

	private String titulo;
	private String dataPublicacao;
	private double valorMulta;
	private ArrayList<Autor> autores;
	private ArrayList<Publicacao> referencias;

	public Publicacao(String titulo, String dataPublicacao, double valorMulta) {
		this.titulo = titulo;
		this.dataPublicacao = dataPublicacao;
		this.valorMulta = valorMulta;
		autores = new ArrayList<Autor>();
		referencias = new ArrayList<Publicacao>();
	}

	public void adicionarAutor(Autor a) {
		autores.add(a);
	}

	public void adicionarReferencia(Publicacao p) {
		referencias.add(p);
	}

	public String getTitulo() {
		return titulo;
	}

	public String getDataPublicacao() {
		return dataPublicacao;
	}

	public double getValorMulta() {
		return valorMulta;
	}

	public ArrayList<Autor> getAutores() {
		return autores;
	}

	public ArrayList<Publicacao> getReferencias() {
		return referencias;
	}

	public abstract String getDetalhes();

	public String toString() {
		return titulo + " (" + dataPublicacao + ")";
	}
}
