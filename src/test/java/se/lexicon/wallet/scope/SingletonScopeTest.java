package se.lexicon.wallet.scope;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AnnotationAppConfig;

import static org.junit.jupiter.api.Assertions.assertSame;

class SingletonScopeTest {

    @Test
    void shouldReturnSameSingletonBeanInstance() {

        try (var context =
                     new AnnotationConfigApplicationContext(AnnotationAppConfig.class)) {

            SingletonDemo firstBean =
                    context.getBean(SingletonDemo.class);

            SingletonDemo secondBean =
                    context.getBean(SingletonDemo.class);

            assertSame(firstBean, secondBean);
        }
    }
}