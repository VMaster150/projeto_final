package composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import observer.ObservadorCasa;

public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potencia;
    private final List<ObservadorCasa> observadores = new ArrayList<>();
    private boolean ligado;

    protected Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
    }

    public String nome() {
        return nome;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        if (ligado) {
            return;
        }
        ligado = true;
        avisar();
    }

    public void desligar() {
        if (!ligado) {
            return;
        }
        ligado = false;
        avisar();
    }

    public double consumoWatts() {
        return ligado ? potencia : 0;
    }

    public void exibir(int nivel) {
        String recuo = "";
        for (int i = 0; i < nivel; i++) {
            recuo += "  ";
        }
        System.out.println(recuo + nome + " [" + (ligado ? "ligado" : "desligado") + "]");
    }

    public void inscreverEmTodos(ObservadorCasa o) {
        observadores.add(o);
    }

    public List<Dispositivo> dispositivos() {
        return Collections.singletonList(this);
    }

    private void avisar() {
        for (ObservadorCasa o : observadores) {
            o.dispositivoMudou(this);
        }
    }
}
