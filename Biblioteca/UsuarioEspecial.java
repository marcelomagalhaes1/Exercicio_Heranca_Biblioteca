public class UsuarioEspecial extends Usuario {

	public UsuarioEspecial(String nome, String telefone, String email, String cpf) {
		super(nome, telefone, email, cpf);
	}

	public boolean podeEmprestar(int emprestimosAtivos) {
		return true;
	}

	public String toString() {
		return "Nome: " + getNome() + " | CPF: " + getCpf() + " | Telefone: " + getTelefone() + " | Email: " + getEmail() + " | Tipo: Especial";
	}
}
