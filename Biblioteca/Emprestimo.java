public class Emprestimo {

    private Publicacao publicacao;
    private Usuario usuario;
    private int renovacoes;
    private boolean devolvido;

    public Emprestimo(Publicacao publicacao, Usuario usuario) {
        this.publicacao = publicacao;
        this.usuario = usuario;
        this.renovacoes = 0;
        this.devolvido = false;
    }

    public void renovar() {
        if (devolvido) {
            System.out.println("Esse emprestimo ja foi encerrado.");
            return;
        }
        renovacoes++;
        System.out.println("Emprestimo renovado! Total de renovacoes: " + renovacoes);
    }

    public double devolver() {
        if (devolvido) {
            System.out.println("Esse emprestimo ja foi encerrado.");
            return 0;
        }
        devolvido = true;
        double multa = calcularMulta();
        if (multa > 0) {
            System.out.println("Publicacao devolvida com multa de R$" + multa);
        } else {
            System.out.println("Publicacao devolvida sem multa.");
        }
        return multa;
    }

    private double calcularMulta() {
        if (renovacoes > 3) {
            int renovacoesComMulta = renovacoes - 3;
            return renovacoesComMulta * publicacao.getValorMulta();
        }
        return 0;
    }

    public Publicacao getPublicacao() {
        return publicacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public int getRenovacoes() {
        return renovacoes;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public String toString() {
        String status;
        if (devolvido) {
            status = "Encerrado";
        } else {
            status = "Ativo";
        }
        return "Publicacao: " + publicacao.getTitulo() + " | Usuario: " + usuario.getNome() + " | Renovacoes: "
                + renovacoes + " | Status: " + status;
    }
}
