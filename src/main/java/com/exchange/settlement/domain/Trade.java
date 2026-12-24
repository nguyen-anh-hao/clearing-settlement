package com.exchange.settlement.domain;

import java.math.BigDecimal;

/** A matched trade to settle: maker/taker identity for {@code trades}, buyer/seller identity
* for the ledger; each side has its own role-based fee (maker vs taker). */
public record Trade(
        long tradeId,
        String symbol,
        BigDecimal price,
        BigDecimal quantity,
        BigDecimal buyerFee,
        BigDecimal sellerFee,
        long makerOrderId,
        long takerOrderId,
        long makerAccountId,
        long takerAccountId,
        long buyerAccountId,
        long sellerAccountId) {
}
