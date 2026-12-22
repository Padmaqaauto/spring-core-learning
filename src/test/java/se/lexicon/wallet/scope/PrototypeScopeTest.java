package se.lexicon.wallet.scope;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AppConfig;

import static org.junit.jupiter.api.Assertions.assertNotSame;

class PrototypeScopeTest {

    @Test
    void shouldReturnDifferentPrototypeBeanInstances() {

        try (var context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            PrototypeDemo firstBean =
                    context.getBean(PrototypeDemo.class);

            PrototypeDemo secondBean =
                    context.getBean(PrototypeDemo.class);

            assertNotSame(firstBean, secondBean);
        }
    }
}