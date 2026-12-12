import restaurante.mx.florinda.modelo.Cardapio;
import restaurante.mx.florinda.modelo.ItemCardapio;

void main() {

    Cardapio cardapio = new Cardapio();

    String linha = IO.readln("Digite um id de um item de cardápio: ");
    long idSelecionado = Long.parseLong(linha);

    ItemCardapio itemSelecionado = cardapio.getItemPorId(idSelecionado);



    // --- TESTANDO A CLASSE ITEMCARDAPIO ---
    IO.println("== Item do Cardápio ==");
    IO.println("Id: " + itemSelecionado.getId());
    IO.println("Nome: " + itemSelecionado.getNome());
    IO.println("Descrição: " + itemSelecionado.getDescricao());
    if (itemSelecionado.isEmPromocao()) {
        IO.println("Item em promoção! 🤑");
        double porcentagemDesconto = itemSelecionado.getPorcentagemDesconto();
        IO.println("Preco: de " + itemSelecionado.getPreco() + " por " + itemSelecionado.getPrecoComDesconto());
        IO.println("Porcentagem de desconto: " + porcentagemDesconto);
    } else {
        IO.println("Preco: " + itemSelecionado.getPreco());
        IO.println("Item não está em promoção");
    }
    IO.println("Categoria: " + itemSelecionado.getCategoria());
    IO.println("Imposto: " + itemSelecionado.getImposto());

    IO.println("-------");

    double[] precos = new double[7];

    precos[0] = 2.99;
    precos[1] = 3.50;
    precos[2] = 12.99;
    precos[3] = 4.99;
    precos[4] = 2.50;
    precos[5] = 4.99;
    precos[6] = 25.90;

    boolean[] emPromocao = { false, true, true, true, true, true, false };

    IO.println("Soma dos preços: " + cardapio.getSomaDosPrecos());
    IO.println("Total de itens em promoção: " + cardapio.getTotalDeItensEmPromocao());

    double precoLimite = 10.0;
    IO.println("O primeiro preço que é maior que " + precoLimite + ": " + cardapio.getPrimeiroPrecoMaiorQueLimite(precoLimite));

    IO.println("-------");

    for (ItemCardapio item : cardapio.getItens()) {
        if (item.getPreco() <= precoLimite) {
            IO.println("Preço menor que " + precoLimite + ": " + item.getPreco());
            continue;
        }
    }
}