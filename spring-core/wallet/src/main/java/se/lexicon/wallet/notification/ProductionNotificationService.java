package se.lexicon.wallet.notification;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProductionNotificationService {

    public void sendNotification() {
        IO.println("Production Notification Service is active.");
    }
}
