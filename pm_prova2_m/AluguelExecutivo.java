package pm_prova2_m;

public class AluguelExecutivo extends Aluguel implements Avaliavel{

    private boolean motoristaParticular;
    private int nota;

    public AluguelExecutivo(boolean motoristaParticular, int nota, String nomeCliente, Veiculo veiculoAssociado, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, veiculoAssociado, quantidadeDias, valorTotal, status);
        this.motoristaParticular = motoristaParticular;
        this.nota = nota;
    }

    
    public boolean isMotoristaParticular() {
        return motoristaParticular;
    }

    public void setMotoristaParticular(boolean motoristaParticular) {
        this.motoristaParticular = motoristaParticular;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }
    
    @Override
    public void exibirDetalhes() {
        System.out.println("Detalhes Aluguel Executivo");
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }

    @Override
    public void avaliar(int nota) {
        this.nota = nota;
    }
    
}
