import java.util.ArrayList;

public class Biblioteca {

    private String nome;
    private String endereco;
    private ArrayList<Publicacao> publicacoes;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        publicacoes = new ArrayList<Publicacao>();
        usuarios = new ArrayList<Usuario>();
        emprestimos = new ArrayList<Emprestimo>();
    }

    public void adicionarPublicacao(Publicacao p) {
        publicacoes.add(p);
        System.out.println("Publicacao adicionada com sucesso!");
    }

    public void adicionarUsuario(Usuario u) {
        usuarios.add(u);
        System.out.println("Usuario cadastrado com sucesso!");
    }

    public void realizarEmprestimo(int indicePublicacao, int indiceUsuario) {
        if (indicePublicacao < 0 || indicePublicacao >= publicacoes.size()) {
            System.out.println("Publicacao nao encontrada.");
            return;
        }
        if (indiceUsuario < 0 || indiceUsuario >= usuarios.size()) {
            System.out.println("Usuario nao encontrado.");
            return;
        }

        Publicacao publicacao = publicacoes.get(indicePublicacao);
        Usuario usuario = usuarios.get(indiceUsuario);

        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.getPublicacao() == publicacao && !e.isDevolvido()) {
                System.out.println("Essa publicacao ja esta emprestada.");
                return;
            }
        }

        int ativos = contarEmprestimosAtivos(usuario);
        if (!usuario.podeEmprestar(ativos)) {
            System.out.println("O usuario " + usuario.getNome() + " ja possui um emprestimo ativo.");
            return;
        }

        Emprestimo emprestimo = new Emprestimo(publicacao, usuario);
        emprestimos.add(emprestimo);
        System.out.println("Emprestimo realizado com sucesso!");
    }

    private int contarEmprestimosAtivos(Usuario usuario) {
        int count = 0;
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getUsuario() == usuario && !emprestimos.get(i).isDevolvido()) {
                count++;
            }
        }
        return count;
    }

    public void listarPublicacoes() {
        if (publicacoes.isEmpty()) {
            System.out.println("Nenhuma publicacao cadastrada.");
            return;
        }
        System.out.println("\nPublicacoes da " + nome + ":");
        for (int i = 0; i < publicacoes.size(); i++) {
            System.out.println("\n[" + i + "] " + publicacoes.get(i).getDetalhes());
        }
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
            return;
        }
        System.out.println("\nUsuarios cadastrados:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println("[" + i + "] " + usuarios.get(i));
        }
    }

    public void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado.");
            return;
        }
        System.out.println("\nEmprestimos:");
        for (int i = 0; i < emprestimos.size(); i++) {
            System.out.println("[" + i + "] " + emprestimos.get(i));
        }
    }

    public Emprestimo getEmprestimo(int indice) {
        if (indice < 0 || indice >= emprestimos.size()) {
            System.out.println("Emprestimo nao encontrado.");
            return null;
        }
        return emprestimos.get(indice);
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }
}
