package br.com.tapsync.sender;

import br.com.tapsync.model.Notification;

public class PushSender implements NotificationSender {
    private final String pushProvider = "Simulador de Push";

    @Override
    public boolean send(Notification notification) {
        if (notification == null) {
            return false;
        }

        System.out.println("\n--- Envio de notificação Push ---");
        System.out.println("Provedor: " + pushProvider);
        System.out.println("Destinatário: " + notification.getRecipient());
        System.out.println("Mensagem: " + notification.getMessage());
        System.out.println("Envio simulado com sucesso.");
        return true;
    }
}
