package com.pramora.testable.service;

import com.pramora.testable.model.OrderStatus;
import com.pramora.testable.model.PricingEvent;

/**
 * Renders a pricing event as text.
 *
 * Java 21 source level. Pattern matching for switch and record patterns were still
 * PREVIEW in Java 17 and are final in 21, so this file cannot compile under
 * --release 17 - which is the point.
 * Example: {@code a 10 percent discount is classified as deep}.
 * Example: {@code free shipping is described as charged at 0c}.
 * Example: {@code a zero percent discount is not favourable}.
 * Example: {@code a rejection is never favourable}.
 */
public final class PricingNarrator {

    // Named constants (checkstyle MagicNumber).
    private static final int N_10 = 10;
    private static final int N_3 = 3;

    private static final String TEMPLATE = """
            order   : %s
            outcome : %s
            terminal: %s
            """;

    /** Pattern matching for switch over a sealed type: exhaustive with no default. */
    public String describe(PricingEvent event) {
        return switch (event) {
            case PricingEvent.Discounted d ->
                    "discount of %dc applied (%d%%)".formatted(d.amountCents(), d.percent());
            case PricingEvent.ShippingCharged s ->
                    "shipping charged at %dc".formatted(s.amountCents());
            case PricingEvent.Rejected r ->
                    "rejected: " + r.reason();
        };
    }

    /** Record deconstruction patterns, plus a guarded pattern with `when`. */
    public String classify(PricingEvent event) {
        return switch (event) {
            case PricingEvent.Discounted(String id, long cents, int pct) when pct >= N_10 ->
                    "deep discount on " + id + " (" + cents + "c)";
            case PricingEvent.Discounted(String id, long cents, int ignored) ->
                    "modest discount on " + id + " (" + cents + "c)";
            case PricingEvent.ShippingCharged(String id, long cents) when cents == 0L ->
                    "free shipping on " + id;
            case PricingEvent.ShippingCharged(String id, long cents) ->
                    "shipping " + cents + "c on " + id;
            case PricingEvent.Rejected(String id, String reason) ->
                    id + " rejected: " + reason;
        };
    }

    public String report(PricingEvent event, OrderStatus status) {
        return TEMPLATE.formatted(event.orderId(), describe(event), status.isTerminal());
    }

    public int severity(OrderStatus status) {
        return switch (status) {
            case DRAFT, SUBMITTED -> 0;
            case PRICED -> 1;
            case FULFILLED -> 2;
            case REJECTED -> N_3;
        };
    }

    public boolean isFavourable(Object candidate) {
        return switch (candidate) {
            case PricingEvent.Discounted d when d.percent() > 0 -> true;
            case PricingEvent.ShippingCharged s -> s.amountCents() == 0L;
            case null, default -> false;
        };
    }
}
