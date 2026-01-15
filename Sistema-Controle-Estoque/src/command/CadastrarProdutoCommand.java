package command;

import controller.ControlerTblProduto;
import model.ModelProduto;

public class CadastrarProdutoCommand implements Command {

    private final ModelProduto produto;
    private final ControlerTblProduto controller;

    public CadastrarProdutoCommand(ModelProduto produto) {
        this.produto = produto;
        this.controller = new ControlerTblProduto();
    }

    @Override
    public boolean executar() {
        return this.controller.controlerCadastraProduto(this.produto);
    }
}

