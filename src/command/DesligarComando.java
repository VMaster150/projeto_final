package command;

import java.util.LinkedHashMap;
import java.util.Map;

import composite.Dispositivo;
import composite.ElementoCasa;

public class DesligarComando implements Comando {
    private final ElementoCasa alvo;
    private final Map<Dispositivo, Boolean> antes = new LinkedHashMap<>();

    public DesligarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    public void executar() {
        antes.clear();
        for (Dispositivo d : alvo.dispositivos()) {
            antes.put(d, d.isLigado());
        }
        alvo.desligar();
    }

    public void desfazer() {
        for (Dispositivo d : alvo.dispositivos()) {
            if (antes.get(d)) {
                d.ligar();
            } else {
                d.desligar();
            }
        }
    }

    public String descricao() {
        return "Desligar " + alvo.nome();
    }
}
