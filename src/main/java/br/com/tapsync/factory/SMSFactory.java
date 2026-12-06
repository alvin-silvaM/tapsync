package br.com.tapsync.factory;

import br.com.tapsync.sender.NotificationSender;
import br.com.tapsync.sender.SMSSender;

public class SMSFactory extends NotificationFactory {
    @Override
    public NotificationSender createSender() {
        return new SMSSender();
    }
}
