package com.gildedrose;

class GildedRose {
    Item[] items;
    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int BACKSTAGE_FIRST_THRESHOLD = 11;
    private static final int BACKSTAGE_NORMAL_INCREMENT = 1;
    private static final int DAYS_PER_UPDATE = 1;
    private static final int BACKSTAGE_SECOND_THRESHOLD = 6;
    private static final int EXPIRED_SELL_IN_THRESHOLD = 0;
    private static final String AGED_BRIE = "Aged Brie";

    private static final String BACKSTAGE_PASSES =
        "Backstage passes to a TAFKAL80ETC concert";

    private static final String SULFURAS =
        "Sulfuras, Hand of Ragnaros";
    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals(AGED_BRIE)
                    && !items[i].name.equals(BACKSTAGE_PASSES)) {
                if (items[i].quality > 0) {
                    if (!items[i].name.equals(SULFURAS)) {
                        items[i].quality = items[i].quality - BACKSTAGE_NORMAL_INCREMENT;
                    }
                }
            } else {
                if (items[i].quality < MAX_QUALITY) {
                    items[i].quality = items[i].quality + BACKSTAGE_NORMAL_INCREMENT;

                    if (items[i].name.equals(BACKSTAGE_PASSES)) {
                        if (items[i].sellIn < BACKSTAGE_FIRST_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality = items[i].quality + BACKSTAGE_NORMAL_INCREMENT;
                            }
                        }

                        if (items[i].sellIn < BACKSTAGE_SECOND_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality = items[i].quality + BACKSTAGE_NORMAL_INCREMENT;
                            }
                        }
                    }
                }
            }

            if (!items[i].name.equals(SULFURAS)) {
                items[i].sellIn = items[i].sellIn - DAYS_PER_UPDATE;
            }

            if (items[i].sellIn < EXPIRED_SELL_IN_THRESHOLD) {
                if (!items[i].name.equals(AGED_BRIE)) {
                    if (!items[i].name.equals(BACKSTAGE_PASSES)) {
                        if (items[i].quality > MIN_QUALITY) {
                            if (!items[i].name.equals(SULFURAS)) {
                                items[i].quality = items[i].quality - BACKSTAGE_NORMAL_INCREMENT;
                            }
                        }
                    } else {
                        items[i].quality = items[i].quality - items[i].quality;
                    }
                } else {
                    if (items[i].quality < MAX_QUALITY) {
                        items[i].quality = items[i].quality + BACKSTAGE_NORMAL_INCREMENT;
                    }
                }
            }
        }
    }
}
