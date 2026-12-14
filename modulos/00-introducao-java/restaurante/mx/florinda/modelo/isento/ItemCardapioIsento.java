package restaurante.mx.florinda.modelo.isento;

import restaurante.mx.florinda.modelo.CategoriaCardapio;
import restaurante.mx.florinda.modelo.ItemCardapio;

/** Item de cardápio cuja regra de negócio isenta o imposto. */
public class ItemCardapioIsento extends ItemCardapio {

    public ItemCardapioIsento(long id, String nome, String descricao, double preco, CategoriaCardapio categoria) {
        super(id, nome, descricao, preco, categoria);
    }

    @Override
    public double getImposto() {
        // A sobrescrita substitui a regra de cálculo da classe-base pela isenção.
        return 0.0;
    }
}
