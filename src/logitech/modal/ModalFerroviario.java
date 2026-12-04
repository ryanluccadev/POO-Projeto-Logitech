package logitech.modal;

public class ModalFerroviario implements Modal {

    @Override
    public double getCustoPorKm() {
        return 0.80;
    }

    @Override
    public double getCustoPorKg() {
        return 0.20;
    }

    @Override
    public double getVelocidadeMedia() {
        return 100;
    }

    @Override
    public double getTempoManuseio() {
        return 12;
    }

    @Override
    public double getFatorEmissao() {
        return 0.030;
    }

    @Override
    public double getCapacidadeMaxima() {
        return 50000;
    }
}
