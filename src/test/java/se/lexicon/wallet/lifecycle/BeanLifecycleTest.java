
package se.lexicon.wallet.lifecycle;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AnnotationAppConfig;

import static org.junit.jupiter.api.Assertions.*;

class BeanLifecycleTest {

    @Test
    void shouldRunInitializationAndDestructionCallbacks() {

        BeanLifecycleDemo bean;

        var context =
                new AnnotationConfigApplicationContext(AnnotationAppConfig.class);

        try {
            bean = context.getBean(BeanLifecycleDemo.class);

            // Verify that @PostConstruct was executed.
            assertTrue(bean.isInitialized());

            // The bean has not been destroyed yet.
            assertFalse(bean.isDestroyed());

        } finally {
            // Close the Spring context.
            context.close();
        }

        // Verify that @PreDestroy was executed.
        assertTrue(bean.isDestroyed());
    }
}
