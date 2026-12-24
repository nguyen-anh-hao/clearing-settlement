package com.exchange.settlement.outbox;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Writes {@code outbox} rows in the same DB transaction as the ledger/trades/balances writes,
* so an accounting event is durable only when the business change commits. */
@Repository
public class OutboxRepository {

    private final JdbcTemplate jdbc;

    public OutboxRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(String aggregateType, String aggregateId, String eventType, byte[] payload) {
        jdbc.update(
                "INSERT INTO outbox(aggregatetype, aggregateid, type, payload) VALUES (?, ?, ?, ?)",
                aggregateType, aggregateId, eventType, payload);
    }
}
