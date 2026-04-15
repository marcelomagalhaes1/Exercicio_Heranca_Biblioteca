import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in);
	static Biblioteca biblioteca;

	public static void main(String[] args) {
		System.out.println("Bem-vindo ao sistema de biblioteca!");
		System.out.print("Digite o nome da biblioteca: ");
		String nome = sc.nextLine();
		System.out.print("Digite o endereco: ");
		String endereco = sc.nextLine();
		biblioteca = new Biblioteca(nome, endereco);

		int opcao = -1;
		while (opcao != 0) {
			menu();
			opcao = lerInt("Escolha uma opcao: ");
			sc.nextLine();

			if (opcao == 1) {
				cadastrarLivro();
			} else if (opcao == 2) {
				cadastrarArtigo();
			} else if (opcao == 3) {
				cadastrarTese();
			} else if (opcao == 4) {
				cadastrarUsuario();
			} else if (opcao == 5) {
				cadastrarUsuarioEspecial();
			} else if (opcao == 6) {
				realizarEmprestimo();
			} else if (opcao == 7) {
				renovarEmprestimo();
			} else if (opcao == 8) {
				devolverEmprestimo();
			} else if (opcao == 9) {
				biblioteca.listarPublicacoes();
			} else if (opcao == 10) {
				biblioteca.listarUsuarios();
			} else if (opcao == 11) {
				biblioteca.listarEmprestimos();
			} else if (opcao == 0) {
				System.out.println("Saindo do sistema...");
			} else {
				System.out.println("Opcao invalida, tente novamente.");
			}
		}
		sc.close();
	}

	static void menu() {
		System.out.println("\n---- Menu ----");
		System.out.println("1  - Cadastrar Livro");
		System.out.println("2  - Cadastrar Artigo");
		System.out.println("3  - Cadastrar Tese");
		System.out.println("4  - Cadastrar Usuario");
		System.out.println("5  - Cadastrar Usuario Especial");
		System.out.println("6  - Realizar Emprestimo");
		System.out.println("7  - Renovar Emprestimo");
		System.out.println("8  - Devolver Emprestimo");
		System.out.println("9  - Listar Publicacoes");
		System.out.println("10 - Listar Usuarios");
		System.out.println("11 - Listar Emprestimos");
		System.out.println("0  - Sair");
	}

	static void cadastrarLivro() {
		System.out.println("\n-- Novo Livro --");
		System.out.print("Titulo: ");
		String titulo = sc.nextLine();
		System.out.print("Data de publicacao: ");
		String data = sc.nextLine();
		double multa = lerDouble("Valor da multa por renovacao: ");
		sc.nextLine();
		int edicao = lerInt("Edicao: ");
		sc.nextLine();
		System.out.print("Editora: ");
		String editora = sc.nextLine();
		System.out.print("ISBN: ");
		String isbn = sc.nextLine();

		Livro livro = new Livro(titulo, data, multa, edicao, editora, isbn);
		adicionarAutores(livro);
		biblioteca.adicionarPublicacao(livro);
	}

	static void cadastrarArtigo() {
		System.out.println("\n-- Novo Artigo --");
		System.out.print("Titulo: ");
		String titulo = sc.nextLine();
		System.out.print("Data de publicacao: ");
		String data = sc.nextLine();
		double multa = lerDouble("Valor da multa por renovacao: ");
		sc.nextLine();
		System.out.print("Resumo: ");
		String resumo = sc.nextLine();

		Artigo artigo = new Artigo(titulo, data, multa, resumo);
		adicionarAutores(artigo);
		biblioteca.adicionarPublicacao(artigo);
	}

	static void cadastrarTese() {
		System.out.println("\n-- Nova Tese --");
		System.out.print("Titulo: ");
		String titulo = sc.nextLine();
		System.out.print("Data de publicacao: ");
		String data = sc.nextLine();
		double multa = lerDouble("Valor da multa por renovacao: ");
		sc.nextLine();
		int paginas = lerInt("Numero de paginas: ");
		sc.nextLine();
		System.out.print("Resumo: ");
		String resumo = sc.nextLine();
		System.out.print("Data da defesa: ");
		String dataDefesa = sc.nextLine();
		System.out.print("Instituicao: ");
		String instituicao = sc.nextLine();

		Tese tese = new Tese(titulo, data, multa, paginas, resumo, dataDefesa, instituicao);
		adicionarAutores(tese);
		biblioteca.adicionarPublicacao(tese);
	}

	static void adicionarAutores(Publicacao p) {
		int qtd = lerInt("Quantos autores tem essa publicacao? ");
		sc.nextLine();
		for (int i = 0; i < qtd; i++) {
			System.out.print("Nome do autor " + (i + 1) + ": ");
			String nomeAutor = sc.nextLine();
			System.out.print("Titulacao: ");
			String titulacao = sc.nextLine();
			p.adicionarAutor(new Autor(nomeAutor, titulacao));
		}
	}

	static void cadastrarUsuario() {
		System.out.println("\n-- Novo Usuario --");
		System.out.print("Nome: ");
		String nome = sc.nextLine();
		System.out.print("Telefone: ");
		String tel = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("CPF: ");
		String cpf = sc.nextLine();
		biblioteca.adicionarUsuario(new Usuario(nome, tel, email, cpf));
	}

	static void cadastrarUsuarioEspecial() {
		System.out.println("\n-- Novo Usuario Especial --");
		System.out.print("Nome: ");
		String nome = sc.nextLine();
		System.out.print("Telefone: ");
		String tel = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("CPF: ");
		String cpf = sc.nextLine();
		biblioteca.adicionarUsuario(new UsuarioEspecial(nome, tel, email, cpf));
	}

	static void realizarEmprestimo() {
		biblioteca.listarPublicacoes();
		int indPub = lerInt("Numero da publicacao: ");
		sc.nextLine();
		biblioteca.listarUsuarios();
		int indUsu = lerInt("Numero do usuario: ");
		sc.nextLine();
		biblioteca.realizarEmprestimo(indPub, indUsu);
	}

	static void renovarEmprestimo() {
		biblioteca.listarEmprestimos();
		int ind = lerInt("Numero do emprestimo: ");
		sc.nextLine();
		Emprestimo e = biblioteca.getEmprestimo(ind);
		if (e != null) {
			e.renovar();
		}
	}

	static void devolverEmprestimo() {
		biblioteca.listarEmprestimos();
		int ind = lerInt("Numero do emprestimo: ");
		sc.nextLine();
		Emprestimo e = biblioteca.getEmprestimo(ind);
		if (e != null) {
			e.devolver();
		}
	}

	static int lerInt(String msg) {
		System.out.print(msg);
		while (!sc.hasNextInt()) {
			System.out.print("Digite um numero valido: ");
			sc.next();
		}
		return sc.nextInt();
	}

	static double lerDouble(String msg) {
		System.out.print(msg);
		while (!sc.hasNextDouble()) {
			System.out.print("Digite um valor valido: ");
			sc.next();
		}
		return sc.nextDouble();
	}
}
