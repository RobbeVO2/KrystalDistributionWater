package be.kdg.mf.water.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "bunkeroperations")
public class BunkerOperationsConfig {

    private int maxBunkerOperationsPerDay;

    public int getMaxBunkerOperationsPerDay() {
        return maxBunkerOperationsPerDay;
    }

    public void setMaxBunkerOperationsPerDay(int maxBunkerOperationsPerDay) {
        this.maxBunkerOperationsPerDay = maxBunkerOperationsPerDay;
    }
}
