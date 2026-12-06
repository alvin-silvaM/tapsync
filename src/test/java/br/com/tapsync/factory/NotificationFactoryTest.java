package br.com.tapsync.factory;

import br.com.tapsync.sender.EmailSender;
import br.com.tapsync.sender.NotificationSender;
import br.com.tapsync.sender.PushSender;
import br.com.tapsync.sender.SMSSender;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class NotificationFactoryTest {
    @Test
    public void emailFactoryCreatesEmailSender() {
        NotificationSender sender = new EmailFactory().createSender();
        assertTrue(sender instanceof EmailSender);
    }

    @Test
    public void smsFactoryCreatesSmsSender() {
        NotificationSender sender = new SMSFactory().createSender();
        assertTrue(sender instanceof SMSSender);
    }

    @Test
    public void pushFactoryCreatesPushSender() {
        NotificationSender sender = new PushFactory().createSender();
        assertTrue(sender instanceof PushSender);
    }
}
