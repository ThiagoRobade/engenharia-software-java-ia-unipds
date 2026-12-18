package src.mx.florinda.restaurante.apresentacao.cli;


import src.mx.florinda.restaurante.dominio.cardapio.Cardapio;
import src.mx.florinda.restaurante.dominio.cardapio.ItemCardapio;

import java.io.IOException;

public class SistemaRestaurante {
    void main(String[] args) throws IOException {

        String caminho = "/home/thiago/IdeaProjects/Java Elite/modulos/00-introducao-java/src/mx/florinda/restaurante/recursos/cardapio/";
        String nomeArquivo = IO.readln("Digite o nome do arquivo de itens de cardápio ");

        Cardapio cardapio = new Cardapio(caminho + nomeArquivo);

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

        IO.println("Soma dos preços: " + cardapio.getSomaDosPrecos());
        IO.println("Total de itens em promoção: " + cardapio.getTotalDeItensEmPromocao());

        double precoLimite = 10.0;
        IO.println("O primeiro preço que é maior que " + precoLimite + ": " + cardapio.getPrimeiroPrecoMaiorQueLimite(precoLimite));
        IO.println("-------");

        for (ItemCardapio item : cardapio.getItens()) {
            if (item.getPreco() <= precoLimite) {
                IO.println("Preço menor que " + precoLimite + ": " + item.getPreco());
            }
        }
    }
}