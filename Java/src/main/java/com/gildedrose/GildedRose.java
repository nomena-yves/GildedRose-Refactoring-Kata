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
    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals("Aged Brie")
                    && !items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (items[i].quality > 0) {
                    if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                        items[i].quality = items[i].quality - BACKSTAGE_NORMAL_INCREMENT;
                    }
                }
            } else {
                if (items[i].quality < MAX_QUALITY) {
                    items[i].quality = items[i].quality + BACKSTAGE_NORMAL_INCREMENT;

                    if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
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

            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                items[i].sellIn = items[i].sellIn - DAYS_PER_UPDATE;
            }

            if (items[i].sellIn < EXPIRED_SELL_IN_THRESHOLD) {
                if (!items[i].name.equals("Aged Brie")) {
                    if (!items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (items[i].quality > MIN_QUALITY) {
                            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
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
