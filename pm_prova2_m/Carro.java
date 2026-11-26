package pm_prova2_m;

public class Carro extends Veiculo implements Avaliavel {
    private int qtdPortas;
    private int nota;

    public Carro(int qtdPortas, int nota, String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdPortas = qtdPortas;
        this.nota = nota;
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }

    public int getNota() {
        return nota;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Detalhes Carro");
    }

    @Override
    public void avaliar(int nota) {
        this.nota = nota;
    }
    


}
