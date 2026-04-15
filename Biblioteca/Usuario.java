public class Usuario {

	private String nome;
	private String telefone;
	private String email;
	private String cpf;

	public Usuario(String nome, String telefone, String email, String cpf) {
		this.nome = nome;
		this.telefone = telefone;
		this.email = email;
		this.cpf = cpf;
	}

	public boolean podeEmprestar(int emprestimosAtivos) {
		if (emprestimosAtivos == 0) {
			return true;
		}
		return false;
	}

	public String getNome() {
		return nome;
	}

	public String getTelefone() {
		return telefone;
	}

	public String getEmail() {
		return email;
	}

	public String getCpf() {
		return cpf;
	}

	public String toString() {
		return "Nome: " + nome + " | CPF: " + cpf + " | Telefone: " + telefone + " | Email: " + email;
	}
}
