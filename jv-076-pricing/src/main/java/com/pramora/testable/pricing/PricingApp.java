package com.pramora.testable.pricing;

import com.pramora.testable.model.Customer;
import com.pramora.testable.model.LoyaltyTier;
import com.pramora.testable.model.Order;
import com.pramora.testable.model.OrderLine;
import com.pramora.testable.service.DiscountPolicy;
import com.pramora.testable.service.PricingService;

/**
 * Pricing service for the microservices layout. It has no command-line entry point
 * and writes nothing to the console: it returns the priced total.
 */
public final class PricingApp {

    private static final int DEMO_ORDER_COUNT = 9;
    private static final int DEMO_QUANTITY = 2;
    private static final long DEMO_UNIT_CENTS = 2500L;

    private PricingApp() {
    }

    /** Prices the demo order for a gold customer and returns the total in cents. */
    public static long demoTotalCents() {
        Order order = new Order("O-PRICING", new Customer("C-1", "Svc", LoyaltyTier.GOLD, DEMO_ORDER_COUNT));
        order.addLine(new OrderLine("SKU-1", DEMO_QUANTITY, DEMO_UNIT_CENTS));
        return new PricingService(new DiscountPolicy()).priceCents(order);
    }
}
