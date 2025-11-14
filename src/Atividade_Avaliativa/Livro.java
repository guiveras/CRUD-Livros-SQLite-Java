package Atividade_Avaliativa;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private double preco;

    public Livro() {}

    // Construtor para cadastro (sem ID)
    public Livro(String titulo, String autor, int ano, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.preco = preco;
    }
    
    // Construtor COMPLETO (Corrigido para o método atualizar no Main)
    public Livro(int id, String titulo, String autor, int ano, double preco) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.preco = preco;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return "ID: " + id + " | Título: " + titulo + " | Autor: " + autor + " | Ano: " + ano + " | Preço: R$" + String.format("%.2f", preco);
    }
}