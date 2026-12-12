package composite;

public class ArCondicionado extends Dispositivo {
    private int temperatura;

    public ArCondicionado(String nome) {
        super(nome, 1200);
        this.temperatura = 24;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
}
