import java.util.List;

import command.AjustarTemperaturaComando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import composite.ArCondicionado;
import composite.ElementoCasa;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;

public class Main {

    public static void main(String[] args) {
        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo superior = new Grupo("Andar superior");
        Grupo quarto = new Grupo("Quarto");

        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);
        superior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(superior);

        LogEventos log = new LogEventos();
        casa.inscreverEmTodos(new PainelConsumo(casa));
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(new AlertaConsumo(casa, 1000));

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, new MacroComando("Cena Boa noite", List.of(
                new DesligarComando(terreo),
                new DesligarComando(lampadaQuarto),
                new AjustarTemperaturaComando(arQuarto, 22),
                new LigarComando(arQuarto))));
        controle.definirBotao(3, new AjustarTemperaturaComando(arQuarto, 18));

        System.out.println("----------------Ligar------------");
        casa.exibir(0);
        mostrarConsumo(casa);

        passo("2. pressionar(0)");
        controle.pressionar(0);
        mostrarConsumo(casa);

        passo("3. pressionar(1)");
        controle.pressionar(1);
        mostrarConsumo(casa);

        passo("4. pressionar(2)");
        controle.pressionar(2);
        mostrarConsumo(casa);
        mostrarTemperatura(arQuarto);

        passo("5. desfazer()");
        controle.desfazer();
        mostrarConsumo(casa);
        mostrarTemperatura(arQuarto);

        passo("6. refazer()");
        controle.refazer();
        mostrarConsumo(casa);

        passo("7. pressionar(3)");
        controle.pressionar(3);
        mostrarConsumo(casa);
        mostrarTemperatura(arQuarto);

        passo("8. desfazer()");
        controle.desfazer();
        mostrarConsumo(casa);
        mostrarTemperatura(arQuarto);

        passo("9. desfazer()");
        controle.desfazer();
        mostrarConsumo(casa);

        passo("10. desfazer() duas vezes");
        controle.desfazer();
        mostrarConsumo(casa);
        controle.desfazer();
        mostrarConsumo(casa);

        passo("11. desfazer()");
        controle.desfazer();
        mostrarConsumo(casa);

        log.imprimir();
    }

    private static void passo(String texto) {
        System.out.println();
        System.out.println("-------- " + texto + "--------");
    }

    private static void mostrarConsumo(ElementoCasa casa) {
        System.out.println("consumo total = " + (long) casa.consumoWatts() + " W");
    }

    private static void mostrarTemperatura(ArCondicionado ar) {
        System.out.println("temperatura do ar = " + ar.getTemperatura() + " °C");
    }
}
