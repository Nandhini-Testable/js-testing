package com.pramora.testable.risk;

import com.pramora.testable.analysis.RiskScorer;
import com.pramora.testable.model.Customer;
import com.pramora.testable.model.LoyaltyTier;
import com.pramora.testable.model.Order;
import com.pramora.testable.model.OrderLine;

/**
 * Risk service for the microservices layout. It has no command-line entry point
 * and writes nothing to the console: it returns the risk score.
 */
public final class RiskApp {

    private static final int DEMO_QUANTITY = 80;
    private static final long DEMO_UNIT_CENTS = 90000L;

    private RiskApp() {
    }

    /** Scores the demo order of a new standard customer. */
    public static int demoScore() {
        Order order = new Order("O-RISK", new Customer("C-2", "Svc", LoyaltyTier.STANDARD, 0));
        order.addLine(new OrderLine("SKU-9", DEMO_QUANTITY, DEMO_UNIT_CENTS));
        return new RiskScorer().score(order);
    }
}
