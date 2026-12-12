package composite;

import java.util.ArrayList;
import java.util.List;

import observer.ObservadorCasa;

public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<>();
    private Grupo pai;

    public Grupo(String nome) {
        this.nome = nome;
    }

    public String nome() {
        return nome;
    }

    public void adicionar(ElementoCasa elemento) {
        for (Grupo g = this; g != null; g = g.pai) {
            if (g == elemento) {
                throw new IllegalArgumentException(
                        "Um grupo não pode ser adicionado dentro de si mesmo: " + nome);
            }
        }
        filhos.add(elemento);
        if (elemento instanceof Grupo) {
            ((Grupo) elemento).pai = this;
        }
    }

    public void remover(ElementoCasa elemento) {
        if (filhos.remove(elemento) && elemento instanceof Grupo) {
            ((Grupo) elemento).pai = null;
        }
    }

    public void ligar() {
        for (ElementoCasa filho : filhos) {
            filho.ligar();
        }
    }

    public void desligar() {
        for (ElementoCasa filho : filhos) {
            filho.desligar();
        }
    }

    public double consumoWatts() {
        double total = 0;
        for (ElementoCasa filho : filhos) {
            total += filho.consumoWatts();
        }
        return total;
    }

    public void exibir(int nivel) {
        String recuo = "";
        for (int i = 0; i < nivel; i++) {
            recuo += "  ";
        }
        System.out.println(recuo + nome + " (" + (long) consumoWatts() + " W)");
        for (ElementoCasa filho : filhos) {
            filho.exibir(nivel + 1);
        }
    }

    public void inscreverEmTodos(ObservadorCasa o) {
        for (ElementoCasa filho : filhos) {
            filho.inscreverEmTodos(o);
        }
    }

    public List<Dispositivo> dispositivos() {
        List<Dispositivo> todos = new ArrayList<>();
        for (ElementoCasa filho : filhos) {
            todos.addAll(filho.dispositivos());
        }
        return todos;
    }
}
