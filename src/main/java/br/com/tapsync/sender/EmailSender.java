package br.com.tapsync.sender;

import br.com.tapsync.model.Notification;

public class EmailSender implements NotificationSender {
    private final String emailProvider = "Simulador de E-mail";

    @Override
    public boolean send(Notification notification) {
        if (notification == null) {
            return false;
        }

        System.out.println("\n--- Envio de E-mail ---");
        System.out.println("Provedor: " + emailProvider);
        System.out.println("Destinatário: " + notification.getRecipient());
        System.out.println("Mensagem: " + notification.getMessage());
        System.out.println("Envio simulado com sucesso.");
        return true;
    }
}
