const AGED_BRIE = 'Aged Brie';
const BACKSTAGE_PASSES = 'Backstage passes to a TAFKAL80ETC concert';
const SULFURAS = 'Sulfuras, Hand of Ragnaros';

const MIN_QUALITY = 0;
const MAX_QUALITY = 50;
const SELL_IN_STEP = 1;
const EXPIRED_SELL_IN = 0; // périmé quand sellIn < 0

const NORMAL_DAILY_CHANGE = -1;
const AGED_BRIE_DAILY_CHANGE = 1;
const BACKSTAGE_BASE_CHANGE = 1;
const BACKSTAGE_CLOSE_CHANGE = 2;
const BACKSTAGE_VERY_CLOSE_CHANGE = 3;
const BACKSTAGE_CLOSE_DAYS = 10;
const BACKSTAGE_VERY_CLOSE_DAYS = 5;
const EXPIRED_RATE_MULTIPLIER = 2;

export class Item {
  name: string;
  sellIn: number;
  quality: number;

  constructor(name, sellIn, quality) {
    this.name = name;
    this.sellIn = sellIn;
    this.quality = quality;
  }
}

export class GildedRose {
  items: Array<Item>;

  constructor(items = [] as Array<Item>) {
    this.items = items;
  }

  updateQuality() {
    this.items.forEach((item) => this.updateItem(item));
    return this.items;
  }

  private updateItem(item: Item) {
    if (item.name === SULFURAS) {
      return;
    }

    const change = this.dailyQualityChange(item);
    item.sellIn -= SELL_IN_STEP;

    if (item.sellIn >= EXPIRED_SELL_IN) {
      this.applyQualityChange(item, change);
    } else if (item.name === BACKSTAGE_PASSES) {
      item.quality = MIN_QUALITY;
    } else {
      this.applyQualityChange(item, change * EXPIRED_RATE_MULTIPLIER);
    }
  }

  private dailyQualityChange(item: Item): number {
    switch (item.name) {
      case AGED_BRIE:
        return AGED_BRIE_DAILY_CHANGE;
      case BACKSTAGE_PASSES:
        if (item.sellIn <= BACKSTAGE_VERY_CLOSE_DAYS) return BACKSTAGE_VERY_CLOSE_CHANGE;
        if (item.sellIn <= BACKSTAGE_CLOSE_DAYS) return BACKSTAGE_CLOSE_CHANGE;
        return BACKSTAGE_BASE_CHANGE;
      default:
        return NORMAL_DAILY_CHANGE;
    }
  }

  private applyQualityChange(item: Item, change: number) {
    if (change > 0 && item.quality < MAX_QUALITY) {
      item.quality = Math.min(MAX_QUALITY, item.quality + change);
    }
    if (change < 0 && item.quality > MIN_QUALITY) {
      item.quality = Math.max(MIN_QUALITY, item.quality + change);
    }
  }
}
