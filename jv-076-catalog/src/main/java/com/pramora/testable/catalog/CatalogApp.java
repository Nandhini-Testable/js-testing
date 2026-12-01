package com.pramora.testable.catalog;

import com.pramora.testable.model.OrderLine;
import com.pramora.testable.util.InputSanitizer;

/**
 * Catalog service for the microservices layout. It has no command-line entry point
 * and writes nothing to the console: it returns the catalog line as text.
 */
public final class CatalogApp {

    private static final String DEFAULT_SKU = "SKU-1";
    private static final long UNIT_PRICE_CENTS = 1000L;

    private CatalogApp() {
    }

    /** Sanitises {@code sku} and returns "sku extendedCents" for one unit. */
    public static String describe(String sku) {
        String safe = InputSanitizer.sanitize(sku);
        OrderLine line = new OrderLine(safe.isEmpty() ? DEFAULT_SKU : safe, 1, UNIT_PRICE_CENTS);
        return line.sku() + " " + line.extendedCents();
    }
}
