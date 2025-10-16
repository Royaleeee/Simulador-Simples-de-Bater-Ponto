import java.time.Clock;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Scanner;

public class BaterPonto {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String cpf;

        // Cria um relógio baseado no fuso horário local (por exemplo, o do Brasil)
        Clock clock = Clock.systemDefaultZone();  // Ou use Clock.system(ZoneId.of("America/Sao_Paulo")) para um fuso específico

        // Obtém o instante atual
        Instant now = clock.instant();

        // Converte para um formato legível, com data, hora e fuso horário
        ZonedDateTime horarioAtual = ZonedDateTime.now(clock);

        while (true) {

            System.out.println("Digite seu CPF: ");
            cpf = scan.nextLine();

            if (cpf.length() == 11) {
                System.out.println("Confirmar ponto?");
                System.out.println("1 - Sim");
                System.out.println("2 - Não");
                int confirmar = scan.nextInt();

                if (confirmar == 1) {
                    System.out.println("Ponto confirmado.");
                    System.out.println("Horário de batida de ponto: " + horarioAtual);

                } else {
                    System.out.println("Ponto não confirmado.Até mais!");
                    break;

                }

            } else {
                System.out.println("CPF inválido. Tente novamente.");

            }

        }

    }

}
