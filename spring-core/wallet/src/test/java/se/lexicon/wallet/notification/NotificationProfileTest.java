package se.lexicon.wallet.notification;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.wallet.config.AnnotationAppConfig;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationProfileTest {

    @Test
    void shouldRegisterDevelopmentNotificationWhenDevProfileIsActive() {

        try (var context = new AnnotationConfigApplicationContext()) {

            context.getEnvironment().setActiveProfiles("dev");

            context.register(AnnotationAppConfig.class);

            context.refresh();

            assertNotNull(
                    context.getBean(DevelopmentNotificationService.class)
            );

            assertThrows(
                    NoSuchBeanDefinitionException.class,
                    () -> context.getBean(ProductionNotificationService.class)
            );
        }
    }


    @Test
    void shouldRegisterProductionNotificationWhenProdProfileIsActive() {

        try (var context = new AnnotationConfigApplicationContext()) {

            context.getEnvironment().setActiveProfiles("prod");

            context.register(AnnotationAppConfig.class);

            context.refresh();

            assertNotNull(
                    context.getBean(ProductionNotificationService.class)
            );

            assertThrows(
                    NoSuchBeanDefinitionException.class,
                    () -> context.getBean(DevelopmentNotificationService.class)
            );
        }
    }

    @Test
    void shouldRegisterBothNotificationServicesWhenBothProfilesAreActive() {

        try (var context = new AnnotationConfigApplicationContext()) {

            context.getEnvironment().setActiveProfiles("dev", "prod");

            context.register(AnnotationAppConfig.class);

            context.refresh();

            assertNotNull(
                    context.getBean(DevelopmentNotificationService.class)
            );

            assertNotNull(
                    context.getBean(ProductionNotificationService.class)
            );
        }
    }
}
