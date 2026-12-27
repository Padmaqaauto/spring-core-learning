package se.lexicon.wallet.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.dao.WalletDao;
import se.lexicon.wallet.service.WalletService;

import static org.junit.jupiter.api.Assertions.*;

class SpringContextTest {

    @Test
    void shouldRegisterWalletBeans() {

        try (var context =
                     new AnnotationConfigApplicationContext(AnnotationAppConfig.class)) {

            assertNotNull(context.getBean(WalletDao.class));
            assertNotNull(context.getBean(WalletService.class));
        }
    }

    @Test
    void shouldReturnSameWalletDaoInstance() {

        try (var context =
                     new AnnotationConfigApplicationContext(AnnotationAppConfig.class)) {

            WalletDao firstBean = context.getBean(WalletDao.class);
            WalletDao secondBean = context.getBean(WalletDao.class);

            assertSame(firstBean, secondBean);
        }
    }
}