package ua.vk.ucu.ddb.server.config;

import com.datastax.oss.driver.api.core.CqlSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class CassandraConfig {

    @Bean(destroyMethod = "close")
    @Primary
    public CqlSession cqlSession() {
        try (CqlSession initSession = CqlSession.builder()
                .withLocalDatacenter("datacenter1")
                .build()) {

            initSession.execute(
                """
                CREATE KEYSPACE IF NOT EXISTS counter_ks
                WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1}
                """);

            initSession.execute(
                """
                CREATE TABLE IF NOT EXISTS counter_ks.counters (
                            name text PRIMARY KEY,
                            value counter
                        )
                """);
        }

        return CqlSession.builder()
                .withLocalDatacenter("datacenter1")
                .withKeyspace("counter_ks")
                .build();
    }
}