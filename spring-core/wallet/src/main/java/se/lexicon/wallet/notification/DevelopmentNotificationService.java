package se.lexicon.wallet.notification;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevelopmentNotificationService {

    public void sendNotification() {
        IO.println("Development notification service is active");
    }
}
