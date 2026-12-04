package logitech.notificacao;

import logitech.rastreamento.Interessado;
import logitech.rastreamento.StatusTransporte;
import logitech.rastreamento.Transporte;
import logitech.rastreamento.TipoEvento;

public class AlertaEntrega implements Interessado {

    @Override
    public void atualizar(Transporte t, TipoEvento evento) {

        if (evento == TipoEvento.STATUS && t.getStatus() == StatusTransporte.ENTREGUE) {

            System.out.println("Encomenda " + t.getEncomenda().getId() + " foi entregue!");
        }

    }


}
