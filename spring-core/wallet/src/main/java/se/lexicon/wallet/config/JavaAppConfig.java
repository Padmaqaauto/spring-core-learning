package se.lexicon.wallet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import se.lexicon.wallet.dao.TransactionDao;
import se.lexicon.wallet.dao.WalletDao;
import se.lexicon.wallet.dao.WalletDaoImpl;
import se.lexicon.wallet.dao.impl.TransactionDaoImpl;
import se.lexicon.wallet.service.WalletService;
import se.lexicon.wallet.service.WalletServiceImpl;

@Configuration
@PropertySource("classpath:application.properties")
public class JavaAppConfig {

    @Bean
    public WalletDao walletDao() {
        return new WalletDaoImpl();
    }

    @Bean
    public WalletService walletService(
            WalletDao walletDao,
            WalletLimitConfig walletLimitConfig,
            TransactionDao transactionDao
    ) {
        return new WalletServiceImpl(
                walletDao,
                walletLimitConfig,
                transactionDao
        );
    }

    @Bean
    public WalletLimitConfig walletLimitConfig() {
        return new WalletLimitConfig();
    }

    @Bean
    public TransactionDao transactionDao() {
        return new TransactionDaoImpl();
    }
}
