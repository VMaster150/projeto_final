package command;

import java.util.List;

public class MacroComando implements Comando {
    private final String nome;
    private final List<Comando> comandos;

    public MacroComando(String nome, List<Comando> comandos) {
        this.nome = nome;
        this.comandos = comandos;
    }

    public void executar() {
        for (Comando c : comandos) {
            c.executar();
        }
    }

    public void desfazer() {
        for (int i = comandos.size() - 1; i >= 0; i--) {
            comandos.get(i).desfazer();
        }
    }

    public String descricao() {
        return nome;
    }
}
