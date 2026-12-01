package com.pramora.testable.risk;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class RiskAppTest {

    @Test
    public void newStandardCustomerWithAHugeLineScoresEighty() {
        assertEquals(80, RiskApp.demoScore());
    }
}
