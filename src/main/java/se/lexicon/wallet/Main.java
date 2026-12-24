package se.lexicon.wallet;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AppConfig;
import se.lexicon.wallet.model.Wallet;
import se.lexicon.wallet.notification.DevelopmentNotificationService;
import se.lexicon.wallet.notification.ProductionNotificationService;
import se.lexicon.wallet.service.WalletService;
import se.lexicon.wallet.lifecycle.BeanLifecycleDemo;

public class Main {

    void main() {
        try (var context = new AnnotationConfigApplicationContext()) {

            // Activate development and production profiles
            context.getEnvironment().setActiveProfiles("dev", "prod");

            // Register Spring configuration
            context.register(AppConfig.class);

            // Initialize Spring context
            context.refresh();

            // Retrieve development notification bean
            var developmentBeans =
                    context.getBeansOfType(DevelopmentNotificationService.class);

            developmentBeans.values()
                    .forEach(DevelopmentNotificationService::sendNotification);

// Retrieve production notification bean
            var productionBeans =
                    context.getBeansOfType(ProductionNotificationService.class);

            productionBeans.values()
                    .forEach(ProductionNotificationService::sendNotification);

            // Retrieve lifecycle bean
            context.getBean(BeanLifecycleDemo.class);

            // Retrieve wallet service
            WalletService walletService =
                    context.getBean(WalletService.class);

            // Create wallet
            Wallet wallet = new Wallet(1L, "Alex", 100.0);
            walletService.createWallet(wallet);

            // Deposit money
            walletService.deposit(1L, 50.0);

            // Display wallet balance
            IO.println("Wallet Balance: "
                    + walletService.findWallet(1L)
                    .orElseThrow()
                    .getBalance());
        }
    }
}