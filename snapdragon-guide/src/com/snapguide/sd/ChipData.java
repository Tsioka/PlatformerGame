package com.snapguide.sd;

import java.util.ArrayList;

public final class ChipData {

    private ChipData() {}

    public static ArrayList<Chip> all() {
        ArrayList<Chip> list = new ArrayList<Chip>();
        add8(list);
        add7(list);
        add6(list);
        return list;
    }

    private static void add8(ArrayList<Chip> list) {
        list.add(new Chip("Snapdragon 8 Elite Gen 5", 8, 2025, "TSMC 3nm (N3P)",
                "2x Oryon V3 Prime @ 4.6GHz + 6x Oryon V3 @ 3.6GHz", "Adreno 840",
                new String[]{"Xiaomi 17 Pro", "OnePlus 15", "iQOO 15", "Nubia RedMagic 11 Pro", "Realme GT8 Pro"}));

        list.add(new Chip("Snapdragon 8 Elite", 8, 2024, "TSMC 3nm (N3E)",
                "2x Oryon Prime @ 4.32GHz + 6x Oryon @ 3.53GHz", "Adreno 830",
                new String[]{"Samsung Galaxy S25 Ultra", "Xiaomi 15 Pro", "OnePlus 13", "iQOO 13", "Asus ROG Phone 9 Pro", "Nubia RedMagic 10 Pro", "Honor Magic7 Pro", "Realme GT7 Pro"}));

        list.add(new Chip("Snapdragon 8 Gen 3", 8, 2023, "TSMC 4nm",
                "1x Cortex-X4 @ 3.3GHz + 5x Cortex-A720 + 2x Cortex-A520", "Adreno 750",
                new String[]{"Samsung Galaxy S24 Ultra", "Xiaomi 14", "OnePlus 12", "iQOO 12", "Asus ROG Phone 8 Pro", "Nubia RedMagic 9 Pro", "Sony Xperia 1 VI", "Honor Magic6 Pro"}));

        list.add(new Chip("Snapdragon 8 Gen 2", 8, 2022, "TSMC 4nm",
                "1x Cortex-X3 @ 3.2GHz + 4x Cortex-A7xx + 3x Cortex-A510", "Adreno 740",
                new String[]{"Samsung Galaxy S23 Ultra", "Xiaomi 13 Pro", "OnePlus 11", "iQOO 11", "Sony Xperia 1 V", "Poco F5 Pro"}));

        list.add(new Chip("Snapdragon 8+ Gen 1", 8, 2022, "TSMC 4nm",
                "1x Cortex-X2 @ 3.2GHz + 3x Cortex-A710 + 4x Cortex-A510", "Adreno 730",
                new String[]{"Samsung Galaxy Z Flip 4 / Fold 4", "Xiaomi 12S Ultra", "OnePlus 10T", "iQOO 9T", "Asus ROG Phone 6 Pro", "Nothing Phone (2)"}));

        list.add(new Chip("Snapdragon 8 Gen 1", 8, 2021, "Samsung 4nm",
                "1x Cortex-X2 @ 3.0GHz + 3x Cortex-A710 + 4x Cortex-A510", "Adreno 730",
                new String[]{"Samsung Galaxy S22 Ultra", "Xiaomi 12 Pro", "OnePlus 10 Pro", "Realme GT2 Pro", "Honor Magic4 Pro"}));

        list.add(new Chip("Snapdragon 888+", 8, 2021, "Samsung 5nm",
                "1x Cortex-X1 @ 3.0GHz + 3x Cortex-A78 + 4x Cortex-A55", "Adreno 660",
                new String[]{"Xiaomi MIX 4", "Asus ROG Phone 5s Pro", "iQOO 8 Pro", "Motorola Edge S30"}));

        list.add(new Chip("Snapdragon 888", 8, 2020, "Samsung 5nm",
                "1x Cortex-X1 @ 2.84GHz + 3x Cortex-A78 + 4x Cortex-A55", "Adreno 660",
                new String[]{"Samsung Galaxy S21 Ultra", "Xiaomi Mi 11", "OnePlus 9 Pro", "Sony Xperia 1 III", "Realme GT"}));

        list.add(new Chip("Snapdragon 870", 8, 2020, "TSMC 7nm",
                "1x Cortex-A77 @ 3.2GHz + 3x Cortex-A77 + 4x Cortex-A55", "Adreno 650",
                new String[]{"Poco F3", "Xiaomi Pad 6", "iQOO Neo 6", "Motorola Edge S", "OnePlus 9R"}));

        list.add(new Chip("Snapdragon 865", 8, 2019, "TSMC 7nm (ext. 5G modem)",
                "1x Cortex-A77 @ 2.84GHz + 3x Cortex-A77 + 4x Cortex-A55", "Adreno 650",
                new String[]{"Samsung Galaxy S20 Ultra", "OnePlus 8 Pro", "Xiaomi Mi 10", "Sony Xperia 1 II", "Realme X50 Pro"}));

        list.add(new Chip("Snapdragon 855", 8, 2018, "TSMC 7nm",
                "1x Cortex-A76 @ 2.84GHz + 3x Cortex-A76 + 4x Cortex-A55", "Adreno 640",
                new String[]{"Samsung Galaxy S10", "OnePlus 7 Pro", "Xiaomi Mi 9", "Sony Xperia 1", "Google Pixel 4"}));
    }

    private static void add7(ArrayList<Chip> list) {
        list.add(new Chip("Snapdragon 7+ Gen 3", 7, 2024, "TSMC 4nm",
                "1x Cortex-X4 @ 2.8GHz + 4x Cortex-A720 + 3x Cortex-A520", "Adreno 732",
                new String[]{"OnePlus Ace 3V", "Poco F6", "Redmi Turbo 3", "Realme GT Neo6 SE"}));

        list.add(new Chip("Snapdragon 7s Gen 3", 7, 2024, "TSMC 4nm",
                "1x Cortex-A720 @ 2.5GHz + 3x Cortex-A720 + 4x Cortex-A520", "Adreno 810",
                new String[]{"Realme 14 Pro+ 5G", "Redmi Note 14 Pro+ 5G"}));

        list.add(new Chip("Snapdragon 7 Gen 3", 7, 2023, "TSMC 4nm",
                "1x Cortex-A715 @ 2.63GHz + 3x Cortex-A715 + 4x Cortex-A510", "Adreno 720",
                new String[]{"Honor 90", "iQOO Z9", "Redmi Note 13 Pro 5G (India)"}));

        list.add(new Chip("Snapdragon 7+ Gen 2", 7, 2023, "TSMC 4nm",
                "1x Cortex-X2 @ 2.91GHz + 3x Cortex-A710 + 4x Cortex-A510", "Adreno 725",
                new String[]{"Poco F5", "Redmi Note 12 Turbo", "Realme GT Neo5 SE"}));

        list.add(new Chip("Snapdragon 7s Gen 2", 7, 2023, "Samsung 4nm",
                "4x Cortex-A78 @ 2.4GHz + 4x Cortex-A55", "Adreno 710",
                new String[]{"Redmi Note 13 Pro 5G", "Poco X6", "Realme 12 Pro+ 5G"}));

        list.add(new Chip("Snapdragon 7 Gen 1", 7, 2022, "Samsung 4nm",
                "1x Cortex-A710 @ 2.4GHz + 3x Cortex-A710 + 4x Cortex-A510", "Adreno 644",
                new String[]{"Honor 70", "Xiaomi Civi 2", "Oppo Reno8 Pro"}));

        list.add(new Chip("Snapdragon 778G", 7, 2021, "TSMC 6nm",
                "1x Cortex-A78 @ 2.4GHz + 3x Cortex-A78 + 4x Cortex-A55", "Adreno 642L",
                new String[]{"Honor 50", "Xiaomi 11 Lite 5G NE", "Realme GT Master Edition", "Huawei Nova 9", "Samsung Galaxy A52s 5G"}));

        list.add(new Chip("Snapdragon 750G", 7, 2020, "Samsung 8nm",
                "2x Cortex-A77 @ 2.2GHz + 6x Cortex-A55", "Adreno 619",
                new String[]{"Xiaomi Mi 10i / Redmi Note 9 Pro 5G", "Samsung Galaxy M42 5G"}));

        list.add(new Chip("Snapdragon 732G", 7, 2020, "Samsung 8nm",
                "2x Kryo 470 @ 2.3GHz + 6x Kryo 470", "Adreno 618",
                new String[]{"Redmi Note 10 Pro", "Poco X3 NFC"}));

        list.add(new Chip("Snapdragon 730G", 7, 2019, "Samsung 8nm",
                "2x Cortex-A76 @ 2.2GHz + 6x Cortex-A55", "Adreno 618",
                new String[]{"Poco X2", "Realme X2", "Samsung Galaxy A71", "Redmi K30"}));

        list.add(new Chip("Snapdragon 765G", 7, 2019, "Samsung 7nm EUV",
                "1x Cortex-A76 @ 2.4GHz + 1x Cortex-A76 + 6x Cortex-A55", "Adreno 620",
                new String[]{"OnePlus Nord", "Google Pixel 5", "Google Pixel 4a 5G", "Oppo Reno3 Pro", "LG Velvet"}));
    }

    private static void add6(ArrayList<Chip> list) {
        list.add(new Chip("Snapdragon 6 Gen 3", 6, 2023, "TSMC 4nm",
                "4x Cortex-A78 @ 2.4GHz + 4x Cortex-A55", "Adreno 710",
                new String[]{"Samsung Galaxy A36 5G", "Motorola Moto G85"}));

        list.add(new Chip("Snapdragon 6s Gen 3", 6, 2024, "TSMC 6nm",
                "2x Cortex-A78 @ 2.3GHz + 6x Cortex-A55", "Adreno 619",
                new String[]{"Samsung Galaxy A16 5G"}));

        list.add(new Chip("Snapdragon 6 Gen 1", 6, 2022, "TSMC 4nm",
                "4x Cortex-A78 @ 2.2GHz + 4x Cortex-A55", "Adreno 710",
                new String[]{"Honor Magic5 Lite 5G", "Honor X9a", "Motorola Moto G Stylus 5G (2024)", "Vivo T3x 5G"}));

        list.add(new Chip("Snapdragon 695", 6, 2021, "TSMC 6nm",
                "2x Cortex-A78 @ 2.2GHz + 6x Cortex-A55", "Adreno 619",
                new String[]{"Redmi Note 11 Pro 5G", "Poco X4 Pro 5G", "OnePlus Nord N20 5G", "Samsung Galaxy A23 5G", "iQOO Z6 5G"}));

        list.add(new Chip("Snapdragon 690", 6, 2020, "Samsung 8nm",
                "2x Cortex-A77 @ 2.0GHz + 6x Cortex-A55", "Adreno 619L",
                new String[]{"OnePlus Nord N10 5G", "Motorola Moto G 5G", "HTC Desire 21 Pro 5G"}));

        list.add(new Chip("Snapdragon 685", 6, 2023, "TSMC 6nm",
                "4x Cortex-A73 @ 2.8GHz + 4x Cortex-A53", "Adreno 610",
                new String[]{"Redmi Note 12 4G"}));

        list.add(new Chip("Snapdragon 680", 6, 2021, "TSMC 6nm",
                "4x Cortex-A73 @ 2.4GHz + 4x Cortex-A53", "Adreno 610",
                new String[]{"Redmi 10", "Redmi Note 11 4G", "Honor X7"}));

        list.add(new Chip("Snapdragon 678", 6, 2020, "Samsung 11nm",
                "2x Kryo 460 @ 2.2GHz + 6x Kryo 460", "Adreno 612",
                new String[]{"Redmi Note 10 (4G)"}));

        list.add(new Chip("Snapdragon 662", 6, 2020, "Samsung 11nm",
                "4x Kryo 260 @ 2.0GHz + 4x Kryo 260", "Adreno 610",
                new String[]{"Poco M3", "Redmi 9T", "Motorola Moto G30"}));

        list.add(new Chip("Snapdragon 665", 6, 2019, "Samsung 11nm",
                "4x Kryo 260 @ 2.0GHz + 4x Kryo 260", "Adreno 610",
                new String[]{"Redmi Note 8", "Redmi 8", "Xiaomi Mi A3"}));

        list.add(new Chip("Snapdragon 660", 6, 2018, "Samsung 14nm",
                "4x Kryo 260 @ 2.2GHz + 4x Kryo 260", "Adreno 512",
                new String[]{"Redmi Note 7", "Nokia 7.2", "Motorola Moto G7 Plus"}));
    }
}
