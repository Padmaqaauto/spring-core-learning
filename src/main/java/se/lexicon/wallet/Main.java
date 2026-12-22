package se.lexicon.wallet;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AppConfig;
import se.lexicon.wallet.model.Wallet;
import se.lexicon.wallet.service.WalletService;
import se.lexicon.wallet.lifecycle.BeanLifecycleDemo;

public class Main {

    public static void main(String[] args){
        try (var context =
                new AnnotationConfigApplicationContext(AppConfig.class)){

            context.getBean(BeanLifecycleDemo.class);

            WalletService walletService = context.getBean(WalletService.class);

            Wallet wallet = new Wallet(1L, "Alex", 100.0);

            walletService.createWallet(wallet);

            walletService.deposit(1L, 50.0);

            IO.println("Wallet Balance: " +
                    + walletService.findWallet(1L)
                            .orElseThrow()
                            .getBalance());
        }
    }
}
