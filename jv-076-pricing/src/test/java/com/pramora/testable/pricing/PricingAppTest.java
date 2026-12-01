package com.pramora.testable.pricing;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PricingAppTest {

    @Test
    public void goldDemoOrderGetsSevenPercentAndFreeShipping() {
        assertEquals(4650L, PricingApp.demoTotalCents());
    }
}
