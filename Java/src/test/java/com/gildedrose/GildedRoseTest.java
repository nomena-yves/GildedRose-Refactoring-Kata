package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void foo() {
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals("fixme", app.items[0].name);
    }

    @Test
    void testExpiredItem() {
        Item[] items = new Item[] {
            new Item("Apple", -1, 13)
        };

        GildedRose gildedRose = new GildedRose(items);

        gildedRose.updateQuality();

        assertEquals(11, gildedRose.items[0].quality);
    }

    @Test
    void testNormalItem() {
        Item[] items = {
            new Item("Apple", 5, 13)
        };

        GildedRose gildedRose = new GildedRose(items);

        gildedRose.updateQuality();

        assertEquals(12, gildedRose.items[0].quality);
    }

    @Test
    void testZeroQuality() {
        Item[] items = {
            new Item("Apple", 5, 0)
        };

        GildedRose gildedRose = new GildedRose(items);
        gildedRose.updateQuality();

        assertEquals(0, gildedRose.items[0].quality);
    }

    @Test
    void testMaximumQuality() {
        Item[] items = {
            new Item("Aged Brie", 5, 50)
        };

        GildedRose gildedRose = new GildedRose(items);
        gildedRose.updateQuality();

        assertEquals(50, gildedRose.items[0].quality);
    }

    @Test
    void testAgedBrie() {
        Item[] items = {
            new Item("Aged Brie", 5, 10)
        };

        GildedRose gildedRose = new GildedRose(items);
        gildedRose.updateQuality();

        assertEquals(11, gildedRose.items[0].quality);
    }

    @Test
    void testSulfuras() {
        Item[] items = {
            new Item("Sulfuras, Hand of Ragnaros", 5, 80)
        };

        GildedRose gildedRose = new GildedRose(items);
        gildedRose.updateQuality();

        assertEquals(80, gildedRose.items[0].quality);
        assertEquals(5, gildedRose.items[0].sellIn);
    }

    @Test
    void testBackstageAfterConcert() {
        Item[] items = {
            new Item("Backstage passes to a TAFKAL80ETC concert", -1, 30)
        };

        GildedRose gildedRose = new GildedRose(items);
        gildedRose.updateQuality();

        assertEquals(0, gildedRose.items[0].quality);
    }

}
