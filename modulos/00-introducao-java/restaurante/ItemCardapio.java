package restaurante;

// Classe
public class ItemCardapio {

    // Atributos
    public long id;
    public String nome;
    public String descricao;
    public boolean emPromocao;
    public double preco;
    public double precoComDesconto;
    CategoriaCardapio categoria;

    // Construtor
    ItemCardapio(long id, String nome, String descricao, double preco, CategoriaCardapio categoria) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
    }

    // Métodos
    public double calculaPorcentagemDesconto() {
        return (preco - precoComDesconto) / preco * 100;
    }

    public CategoriaCardapio obtemNomeCategoria() {
        return categoria;
    }

    void definePromocao(double precoComDesconto) {
        emPromocao = true;
        this.precoComDesconto = precoComDesconto;
    }

}