package se.lexicon.wallet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import se.lexicon.wallet.dao.WalletDao;
import se.lexicon.wallet.dao.WalletDaoImpl;
import se.lexicon.wallet.service.WalletService;
import se.lexicon.wallet.service.WalletServiceImpl;

@Configuration
public class JavaAppConfig {

    @Bean
    public WalletDao walletDao() {
        return new WalletDaoImpl();
    }

    @Bean
    public WalletService walletService() {
        return new WalletServiceImpl(walletDao());
    }
}
