package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limite;
    private boolean acimaDoLimite;

    public AlertaConsumo(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
    }

    public void dispositivoMudou(Dispositivo d) {
        double total = casa.consumoWatts();
        if (total > limite && !acimaDoLimite) {
            System.out.println("ALERTA: consumo passou de " + (long) limite + " W (agora " + (long) total + " W)");
            acimaDoLimite = true;
        } else if (total <= limite) {
            acimaDoLimite = false;
        }
    }
}
