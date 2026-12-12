package restaurante.mx.florinda.modelo;

public class ItemCardapioIsento extends ItemCardapio{

    ItemCardapioIsento(long id, String nome, String descricao, double preco, CategoriaCardapio categoria) {
        super(id, nome, descricao, preco, categoria);
    }

    @Override
    public double getImposto() {
        return 0.0;
    }
}
