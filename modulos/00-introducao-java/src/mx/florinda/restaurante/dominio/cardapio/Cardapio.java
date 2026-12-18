package src.mx.florinda.restaurante.dominio.cardapio;

import src.mx.florinda.restaurante.dominio.cardapio.CategoriaCardapio;
import src.mx.florinda.restaurante.dominio.cardapio.ItemCardapio;
import src.mx.florinda.restaurante.dominio.cardapio.isencao.ItemCardapioIsento;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Mantém os itens do cardápio e oferece consultas simples sobre eles.
 */
public class Cardapio {

    private final ItemCardapio[] itens;

    //--- Construtor agora recebe parâmetros e lança exceção
    public Cardapio(String nomeArquivo) throws IOException {

        // Cria um objeto Path para representar o caminho do arquivo
        Path arquivo = Path.of(nomeArquivo);

        // Lê o conteúdo do arquivo como uma única String
        String conteudoArquivo = Files.readString(arquivo);

        // Divide o conteúdo do arquivo em um array de linhas, usando a quebra de linha como delimitador
        String[] linhasArquivo = conteudoArquivo.split("\n");

        // Inicializa o array de itens com o tamanho correto
        itens = new ItemCardapio[linhasArquivo.length];


        for (int i = 0; i < linhasArquivo.length; i++) {
            String linha = linhasArquivo[i];

            // Trata a linha do arquivo se for um arquivo CSV
            if (nomeArquivo.endsWith(".csv")) {

                // Divide a linha do arquivo CSV em partes usando o ponto e vírgula como delimitador
                String[] partes = linha.split(";");

                // Atribui os valores das partes do arquivo CSV aos campos do objeto ItemCardapio
                long id = Long.parseLong(partes[0]);
                String nome = partes[1];
                String descricao = partes[2];
                double preco = Double.parseDouble(partes[3]);
                CategoriaCardapio categoria = CategoriaCardapio.valueOf(partes[4]);

                // Inicializa o objeto conforme o imposto
                ItemCardapio item;
                boolean impostoIsento = Boolean.parseBoolean(partes[7]);
                if (impostoIsento) {
                    item = new ItemCardapioIsento(id, nome, descricao, preco, categoria);
                } else {
                    item = new ItemCardapio(id, nome, descricao, preco, categoria);
                }

                // Verifica se o item está em promoção
                boolean emPromocao = Boolean.parseBoolean(partes[5]);
                if (emPromocao) {
                    double precoDesconto = Double.parseDouble(partes[6]);
                    item.setPromocao(precoDesconto);
                }

                // Adiciona o item ao array de itens
                itens[i] = item;

            } else if (nomeArquivo.endsWith(".json")) {
                // Processa a linha do arquivo JSON
            } else {
                IO.println("Arquivo com extensão inválida: " + nomeArquivo);
            }
        }
    }

    public double getSomaDosPrecos() {
        double totalDePrecos = 0.0;
        for (ItemCardapio item : itens) {
            totalDePrecos += item.getPreco();
        }
        return totalDePrecos;
    }

    public int getTotalDeItensEmPromocao() {
        int totalItensEmPromocao = 0;
        for (ItemCardapio item : itens) {
            if (item.isEmPromocao()) {
                totalItensEmPromocao++;
            }
        }
        return totalItensEmPromocao;
    }

    public double getPrimeiroPrecoMaiorQueLimite(double precoLimite) {
        double precoMaiorQueLimite = -1.0;
        for (ItemCardapio item : itens) {
            if (item.getPreco() > precoLimite) {
                precoMaiorQueLimite = item.getPreco();
                break;
            }
        }
        return precoMaiorQueLimite;
    }

    public ItemCardapio getItemPorId(long idSelecionado) {
        // Neste exemplo, os IDs começam em 1 e correspondem à posição do item + 1.
        return itens[(int) idSelecionado - 1];
    }

    public ItemCardapio[] getItens() {
        return itens;
    }
}