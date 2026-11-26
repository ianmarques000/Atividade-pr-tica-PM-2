
package pm_prova2_m;

public class AluguelBasico extends Aluguel{
    private int quilometragemMax = 100;
    private boolean seguro = false;

    public AluguelBasico(String nomeCliente, Veiculo veiculoAssociado, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, veiculoAssociado, quantidadeDias, valorTotal, status);
    }



    public int getQuilometragemMax() {
        return quilometragemMax;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Detalhes Aluguel Basico");
    }   

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
}
