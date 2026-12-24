package se.lexicon.wallet.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class JavaAppConfigTest {

    @Test
    void shouldInjectPropertiesIntoWalletLimitConfig() {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(JavaAppConfig.class)) {

            WalletLimitConfig config = context.getBean(WalletLimitConfig.class);

            assertEquals(0, new java.math.BigDecimal("50.0")
                    .compareTo(config.getMinimumBalance()));

            assertEquals(0, new java.math.BigDecimal("1000.0")
                    .compareTo(config.getMaximumDeposit()));
        }
    }
}