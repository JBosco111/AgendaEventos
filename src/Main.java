import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

// Enum com os dias da semana
enum DiaDaSemana {
    SEGUNDA,
    TERCA,
    QUARTA,
    QUINTA,
    SEXTA,
    SABADO,
    DOMINGO
}

// Classe Evento
class Evento {

    String nome;
    LocalDateTime dataHora;
    DiaDaSemana diaDaSemana;

    // Construtor
    public Evento(String nome,
                  LocalDateTime dataHora,
                  DiaDaSemana diaDaSemana) {

        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    // Exibindo os dados da nova data do evento
    public void exibirEvento() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Nome do Evento: " + nome);

        System.out.println(
                "Data e Hora: " +
                        dataHora.format(formatter)
        );

        System.out.println(
                "Dia da Semana: " +
                        diaDaSemana
        );
    }
}

// Classe principal
public class Main {

    public static void main(String[] args) {

        // Formatter para exibir datas formatadas
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // Criando um evento na data atual
        Evento evento = new Evento(
                "Reunião de Projeto",
                LocalDateTime.now(),
                DiaDaSemana.QUARTA
        );

        // Exibindo evento original
        System.out.println("===== EVENTO ORIGINAL =====");

        evento.exibirEvento();

        // Adicionando 5 dias
        LocalDateTime novaData =
                evento.dataHora.plusDays(5);

        System.out.println("\n===== EVENTO +5 DIAS =====");

        System.out.println(
                "Nova Data e Hora: " +
                        novaData.format(formatter)
        );

        // Convertendo para timezone de São Paulo
        ZonedDateTime saoPaulo =
                novaData.atZone(
                        ZoneId.of("America/Sao_Paulo")
                );

        // Convertendo para GMT
        ZonedDateTime gmt =
                saoPaulo.withZoneSameInstant(
                        ZoneId.of("GMT")
                );

        // Exibindo horários convertidos
        System.out.println("\n===== FUSOS HORÁRIOS =====");

        System.out.println(
                "São Paulo (BRT): " +
                        saoPaulo.format(formatter)
        );

        System.out.println(
                "GMT: " +
                        gmt.format(formatter)
        );
    }
}