package observer;

import java.util.ArrayList;
import java.util.List;

import composite.Dispositivo;

public class LogEventos implements ObservadorCasa {
    private final List<String> eventos = new ArrayList<>();

    public void dispositivoMudou(Dispositivo d) {
        eventos.add(d.nome() + ": " + (d.isLigado() ? "ligado" : "desligado"));
    }

    public void imprimir() {
        System.out.println();
        System.out.println("=== Log de eventos ===");
        for (String evento : eventos) {
            System.out.println(evento);
        }
    }
}
