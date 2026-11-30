public class ItemCardapio {
    // Atributos
    String nome;
    String descricao;
    boolean emPromocao;
    double preco;
    double precoComDesconto;
    long id;
    int categoria;

    // --- CONSTRUTOR ---
    // Inicializa os atributos essenciais na criação do objeto
    ItemCardapio(long id, String nome, String descricao, double preco, int categoria) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
    }

    // --- MÉTODOS ---
    // Calcula o desconto usando os próprios atributos
    double calculaPorcentagemDesconto() {
        return (preco - precoComDesconto) / preco * 100;
    }

    // Retorna o nome da categoria com base no número
    String obtemNomeCategoria() {
        String nomeCategoria;
        switch (categoria) {
            case 1: nomeCategoria = "Entradas"; break;
            case 2: nomeCategoria = "Pratos Principais"; break;
            case 3: nomeCategoria = "Sobremesas"; break;
            case 4: nomeCategoria = "Bebidas"; break;
            default: nomeCategoria = "Não encontrada..."; break;
        }
        return nomeCategoria;
    }
}