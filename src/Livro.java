public class Livro implements LivroDigital {
    private String titulo;
    private String autor;
    private int totalPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;

    public Livro(String titulo, String autor, int totalPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totalPaginas = totalPaginas;
        this.leitor = leitor;
        this.aberto = false;
        this.pagAtual = 0;
    }

    public void gettitulo() {System.out.println(this.titulo);
    }

    public void getautor() {System.out.println(this.autor);
    }

    public void gettotalPaginas() {System.out.println(this.totalPaginas);
    }

    public void getpagAtual() {System.out.println(this.pagAtual);
    }

    public void getaberto() {System.out.println(this.aberto);
    }

    public void getleitor() {System.out.println(this.leitor.getNome());
    }

    public void setpagAtual(int pagAtual) {this.pagAtual = pagAtual;
    }

    public void settotalPaginas(int totalPaginas) {this.totalPaginas = totalPaginas;
    }

    public void settitulo(String titulo) {this.titulo = titulo;
    }

    public void setautor(String autor) {this.autor = autor;
    }

    public void setaberto(boolean aberto) {this.aberto = aberto;
    }

    public void setleitor(Pessoa leitor) {this.leitor = leitor;
    }

    public String detalhes() {
        return "Livro{" + "titulo: '" + titulo  + "\n, autor: '" + autor +  "\n," +
                " totalPaginas=" + totalPaginas + "\n," +
                " pagAtual: " + pagAtual + "\n, aberto=" + aberto + "\n, " +
                "leitor: " + leitor.getNome() + ",idade" + leitor.getIdade() + '}';
    }

    @Override
    public void abrir() {this.aberto = true;
    }

    @Override
    public void fechar() {this.aberto = false;
    }

    @Override
    public void folhear(int p) {
        if (p > this.totalPaginas) {
            this.pagAtual = 0;
        }else{
            this.pagAtual = p;}
    }

    @Override
    public void avancarPag() {this.pagAtual++;

    }

    @Override
    public void voltarPag() { this.pagAtual--;
    }


}
