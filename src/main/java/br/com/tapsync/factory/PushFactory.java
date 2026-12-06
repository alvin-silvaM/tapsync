package br.com.tapsync.factory;

import br.com.tapsync.sender.NotificationSender;
import br.com.tapsync.sender.PushSender;

public class PushFactory extends NotificationFactory {
    @Override
    public NotificationSender createSender() {
        return new PushSender();
    }
}
