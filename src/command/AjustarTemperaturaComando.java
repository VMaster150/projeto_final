package command;

import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final int novaTemperatura;
    private int temperaturaAnterior;

    public AjustarTemperaturaComando(ArCondicionado ar, int novaTemperatura) {
        this.ar = ar;
        this.novaTemperatura = novaTemperatura;
    }

    public void executar() {
        temperaturaAnterior = ar.getTemperatura();
        ar.setTemperatura(novaTemperatura);
    }

    public void desfazer() {
        ar.setTemperatura(temperaturaAnterior);
    }

    public String descricao() {
        return "Ajustar " + ar.nome() + " para " + novaTemperatura + " °C";
    }
}
