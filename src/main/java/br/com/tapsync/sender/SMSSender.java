package br.com.tapsync.sender;

import br.com.tapsync.model.Notification;

public class SMSSender implements NotificationSender {
    private final String smsProvider = "Simulador de SMS";

    @Override
    public boolean send(Notification notification) {
        if (notification == null) {
            return false;
        }

        System.out.println("\n--- Envio de SMS ---");
        System.out.println("Provedor: " + smsProvider);
        System.out.println("Destinatário: " + notification.getRecipient());
        System.out.println("Mensagem: " + notification.getMessage());
        System.out.println("Envio simulado com sucesso.");
        return true;
    }
}
