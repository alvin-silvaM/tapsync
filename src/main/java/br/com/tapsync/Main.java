package br.com.tapsync;

import br.com.tapsync.factory.EmailFactory;
import br.com.tapsync.factory.NotificationFactory;
import br.com.tapsync.factory.PushFactory;
import br.com.tapsync.factory.SMSFactory;
import br.com.tapsync.model.Notification;
import br.com.tapsync.service.NotificationService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("       TapSync - Notificações");
            System.out.println("================================");
            System.out.println("Selecione o canal:");
            System.out.println("1 - E-mail");
            System.out.println("2 - SMS");
            System.out.println("3 - Push");
            System.out.print("Opção: ");

            String option = scanner.nextLine().trim();

            NotificationFactory factory = switch (option) {
                case "1" -> new EmailFactory();
                case "2" -> new SMSFactory();
                case "3" -> new PushFactory();
                default -> null;
            };

            if (factory == null) {
                System.out.println("Opção inválida. Encerrando a aplicação.");
                return;
            }

            System.out.print("Digite a mensagem: ");
            String message = scanner.nextLine().trim();

            if (message.isBlank()) {
                System.out.println("A mensagem não pode ficar vazia.");
                return;
            }

            System.out.print("Digite o destinatário: ");
            String recipient = scanner.nextLine().trim();

            if (!isValidRecipient(option, recipient)) {
                System.out.println("Destinatário inválido para o canal selecionado.");
                return;
            }

            Notification notification = new Notification(recipient, message);
            NotificationService service = new NotificationService();

            boolean sent = service.send(notification, factory);

            if (sent) {
                System.out.println("\nResultado: notificação processada com sucesso.");
            } else {
                System.out.println("\nResultado: não foi possível processar a notificação.");
            }
        }
    }

    private static boolean isValidRecipient(String option, String recipient) {
        if (recipient == null || recipient.isBlank()) {
            return false;
        }

        return switch (option) {
            case "1" -> recipient.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
            case "2" -> {
                String digits = recipient.replaceAll("\\D", "");
                yield digits.length() >= 10 && digits.length() <= 13;
            }
            case "3" -> true;
            default -> false;
        };
    }
}
