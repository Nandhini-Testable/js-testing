package com.pramora.testable.catalog;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CatalogAppTest {

    @Test
    public void describesTheSanitisedSku() {
        assertEquals("SKU-7 1000", CatalogApp.describe(" SKU-7; "));
    }

    @Test
    public void fallsBackToTheDefaultSku() {
        assertEquals("SKU-1 1000", CatalogApp.describe(null));
        assertEquals("SKU-1 1000", CatalogApp.describe("  "));
    }
}
