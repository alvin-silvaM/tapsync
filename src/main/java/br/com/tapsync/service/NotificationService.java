package br.com.tapsync.service;

import br.com.tapsync.factory.NotificationFactory;
import br.com.tapsync.model.Notification;
import br.com.tapsync.sender.NotificationSender;

public class NotificationService {
    public boolean send(Notification notification, NotificationFactory factory) {
        if (notification == null || factory == null) {
            return false;
        }

        NotificationSender sender = factory.createSender();
        return sender.send(notification);
    }
}
