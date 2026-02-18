package ua.vk.ucu.ddb.server.controller.hw5;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.datastax.oss.driver.api.core.CqlSession;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/counter/cassandra")
@RequiredArgsConstructor
public class CassandraCounterController {

    private static final String COUNTER_NAME = "global";
    private final CqlSession session;

    @PostMapping
    public void increment() {
        session.execute(
            "UPDATE counter_ks.counters SET value = value + 1 WHERE name = ?",
            COUNTER_NAME
        );
    }

    @GetMapping
    public long count() {
        var row = session.execute(
            "SELECT value FROM counter_ks.counters WHERE name = ?",
            COUNTER_NAME
        ).one();
        return row != null ? row.getLong("value") : 0L;
    }

    @DeleteMapping
    public void reset() {
        session.execute(
            "DELETE FROM counter_ks.counters WHERE name = ?",
            COUNTER_NAME
        );
    }
}
