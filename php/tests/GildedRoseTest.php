<?php

declare(strict_types=1);

namespace Tests;

use GildedRose\GildedRose;
use GildedRose\Item;
use PHPUnit\Framework\TestCase;

class GildedRoseTest extends TestCase
{
    public function testFoo(): void
    {
        $items = [new Item('foo', 0, 0)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();
        $this->assertSame('fixme', $items[0]->name);
    }






    public function testNormalItemDecreasesQualityByOne(): void
    {
        $item = new Item('Normal Item', 10, 20);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(19, $item->quality);
        self::assertSame(9, $item->sellIn);
    }

    public function testNormalItemDecreasesQualityTwiceAfterExpiration(): void
    {
        $item = new Item('Normal Item', 0, 20);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(18, $item->quality);
        self::assertSame(-1, $item->sellIn);
    }

    public function testNormalItemQualityNeverBecomesNegative(): void
    {
        $item = new Item('Normal Item', 10, 0);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(0, $item->quality);
    }

    public function testAgedBrieIncreasesQuality(): void
    {
        $item = new Item('Aged Brie', 10, 20);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(21, $item->quality);
    }

    public function testAgedBrieIncreasesQualityTwiceAfterExpiration(): void
    {
        $item = new Item('Aged Brie', 0, 20);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(22, $item->quality);
    }

    public function testAgedBrieQualityNeverExceeds50(): void
    {
        $item = new Item('Aged Brie', 10, 50);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(50, $item->quality);
    }

    public function testSulfurasNeverChanges(): void
    {
        $item = new Item('Sulfuras, Hand of Ragnaros', 10, 80);
        $gildedRose = new GildedRose([$item]);

        $gildedRose->updateQuality();

        self::assertSame(80, $item->quality);
        self::assertSame(10, $item->sellIn);
    }

    public function testBackstagePassIncreasesQualityByOneWhenMoreThan10DaysRemain(): void
    {
        $item = new Item(
            'Backstage passes to a TAFKAL80ETC concert',
            15,
            20
        );

        $gildedRose = new GildedRose([$item]);
        $gildedRose->updateQuality();

        self::assertSame(21, $item->quality);
    }

    public function testBackstagePassIncreasesQualityByTwoWhen10DaysRemain(): void
    {
        $item = new Item(
            'Backstage passes to a TAFKAL80ETC concert',
            10,
            20
        );

        $gildedRose = new GildedRose([$item]);
        $gildedRose->updateQuality();

        self::assertSame(22, $item->quality);
    }

    public function testBackstagePassIncreasesQualityByThreeWhen5DaysRemain(): void
    {
        $item = new Item(
            'Backstage passes to a TAFKAL80ETC concert',
            5,
            20
        );

        $gildedRose = new GildedRose([$item]);
        $gildedRose->updateQuality();

        self::assertSame(23, $item->quality);
    }

    public function testBackstagePassQualityDropsToZeroAfterConcert(): void
    {
        $item = new Item(
            'Backstage passes to a TAFKAL80ETC concert',
            0,
            20
        );

        $gildedRose = new GildedRose([$item]);
        $gildedRose->updateQuality();

        self::assertSame(0, $item->quality);
    }


}
