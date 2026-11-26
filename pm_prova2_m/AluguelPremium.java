package pm_prova2_m;

public class AluguelPremium extends Aluguel{

    public AluguelPremium(String nomeCliente, Veiculo veiculoAssociado, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, veiculoAssociado, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Detalhes Aluguel Premium");
    }
    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }
}
