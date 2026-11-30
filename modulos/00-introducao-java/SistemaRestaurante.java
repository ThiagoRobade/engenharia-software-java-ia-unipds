void main() {
    // A criação do objeto agora usa o construtor (passando os dados direto)
    ItemCardapio item1 = new ItemCardapio(1L, "Refresco do Chaves", "Suco de limão que parece de tamarindo...", 2.99, 4);

    // Como o construtor não tem 'emPromocao' nem 'precoComDesconto', setamos depois
    item1.emPromocao = false;

    // Criando o item2 já com os dados principais
    var item2 = new ItemCardapio(3_000_000_000L, "Sanduíche de Presunto do Chaves", "Sanduíche de presunto simples...", 3.50, 2);

    // Atributos que não estão no construtor (poderiam estar, mas o PDF não pediu)
    item2.emPromocao = true;
    item2.precoComDesconto = 2.99;

    // --- IMPRIMINDO ---
    IO.println("--- DETALHES DOS ITENS ---");
    IO.println("Nome do Item 1: " + item1.nome + " | Categoria: " + item1.obtemNomeCategoria());

    IO.println("\nNome do Item 2: " + item2.nome + " | Categoria: " + item2.obtemNomeCategoria());

    if (item2.emPromocao) {
        // Chamando o MÉTODO da classe em vez de fazer a conta no main
        var porcentagemDesconto = item2.calculaPorcentagemDesconto();
        IO.println("Porcentagem de desconto: " + porcentagemDesconto + "%");
        IO.println("Preço: de R$ " + item2.preco + " por R$ " + item2.precoComDesconto);
    }
}