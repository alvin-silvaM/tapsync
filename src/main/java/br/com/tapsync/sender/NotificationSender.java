package br.com.tapsync.sender;

import br.com.tapsync.model.Notification;

public interface NotificationSender {
    boolean send(Notification notification);
}
