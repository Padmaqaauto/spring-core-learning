package se.lexicon.wallet.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BeanLifecycleDemo {

    private boolean initialized;
    private boolean destroyed;

    @PostConstruct
    public void initialize() {
        initialized = true;
        IO.println("BeanLifecycleDemo: Bean initialization completed.");
    }

    @PreDestroy
    public void cleanup() {
        destroyed = true;
        IO.println("BeanLifecycleDemo: Bean is being destroyed.");
    }

    public boolean isInitialized() {
        return initialized;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

}
