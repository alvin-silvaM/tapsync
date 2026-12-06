package br.com.tapsync.factory;

import br.com.tapsync.sender.NotificationSender;

public abstract class NotificationFactory {
    public abstract NotificationSender createSender();
}
