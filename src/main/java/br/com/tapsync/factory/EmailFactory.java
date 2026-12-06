package br.com.tapsync.factory;

import br.com.tapsync.sender.EmailSender;
import br.com.tapsync.sender.NotificationSender;

public class EmailFactory extends NotificationFactory {
    @Override
    public NotificationSender createSender() {
        return new EmailSender();
    }
}
