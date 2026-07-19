package org.example.tempoflowserver;

import java.util.List;

public class LineReport {

    public static String create(
            List<Brand> brands,
            List<Inventory> inventories,
            String breadcrumbsReport,
            int todayGoogle,
            int yesterdayGoogle,
            int campaignCount,
            int iceStock
    ) {

        StringBuilder sb = new StringBuilder();

        // ===== 本日納品 =====

        sb.append("【本日納品】\n");

        for (Brand brand : brands) {

            String shortName = "";

            if (brand.brandName.equals("和豚もちぶた")) {
                shortName = "和";
            } else if (brand.brandName.equals("JapanX")) {
                shortName = "JX";
            } else {
                shortName = "林";
            }

            sb.append(shortName)
                    .append("ロース      ")
                    .append(brand.loinDeliveryToday)
                    .append("本\n");

            if (brand.brandName.equals("和豚もちぶた")) {
                sb.append(shortName)
                        .append("フィレ      ")
                        .append(brand.filletDeliveryToday)
                        .append("本\n");
            }

            sb.append("\n");
        }

// ===== 営業終了時点在庫 =====

        sb.append("【営業終了時点在庫】\n");

        for (Brand brand : brands) {

            String shortName = "";

            if (brand.brandName.equals("和豚もちぶた")) {
                shortName = "和";
            } else if (brand.brandName.equals("JapanX")) {
                shortName = "JX";
            } else {
                shortName = "林";
            }

            sb.append(shortName)
                    .append("ロース(掃除前)   ")
                    .append(brand.loinStockBeforeCleaning)
                    .append("本\n");

            sb.append(shortName)
                    .append("ロース(掃除後)   ")
                    .append(brand.loinStockAfterCleaning)
                    .append("本\n");

            if (brand.brandName.equals("和豚もちぶた")) {

                sb.append(shortName)
                        .append("フィレ(掃除前)   ")
                        .append(brand.filletStockBeforeCleaning)
                        .append("本\n");

                sb.append(shortName)
                        .append("フィレ(掃除後)   ")
                        .append(brand.filletStockAfterCleaning)
                        .append("本\n");
            }

            sb.append("\n");
        }

// ===== 営業終了時点切り出し数 =====

        sb.append("【営業終了時点切り出し数】\n\n");

        for (Brand brand : brands) {

            String shortName = "";

            if (brand.brandName.equals("和豚もちぶた")) {
                shortName = "和";
            } else if (brand.brandName.equals("JapanX")) {
                shortName = "JX";
            } else {
                shortName = "林";
            }

            // ロース・リブ
            for (Cut cut : brand.cuts) {

                if (cut.name.equals("フィレ")) {
                    continue;
                }

                sb.append(shortName)
                        .append(cut.name)
                        .append("(")
                        .append(cut.gram)
                        .append("g)    ")
                        .append(cut.displayCount)
                        .append("枚\n");
            }

            sb.append("合計")
                    .append(shortName)
                    .append("ロース   ")
                    .append(String.format("%.1f", brand.loinUsed))
                    .append("本分相当\n");

            // フィレ（和豚だけ）
            if (brand.brandName.equals("和豚もちぶた")) {

                for (Cut cut : brand.cuts) {

                    if (!cut.name.equals("フィレ")) {
                        continue;
                    }

                    sb.append(shortName)
                            .append("フィレ(")
                            .append(cut.gram)
                            .append("g)   ")
                            .append(cut.displayCount)
                            .append("個\n");
                }

                sb.append("合計")
                        .append(shortName)
                        .append("フィレ   ")
                        .append(String.format("%.1f", brand.filetUsed))
                        .append("本分相当\n");
            }

            sb.append("\n");
        }
        // ===== 薬味 =====

        sb.append("【薬味等営業終了後在庫】\n");

        for (Inventory inventory : inventories) {

            sb.append(inventory.name)
                    .append("　　 ")
                    .append(inventory.stock)
                    .append(inventory.unit)
                    .append("（前日")
                    .append(inventory.yesterdayStock)
                    .append(inventory.unit)
                    .append("）\n");
        }

        sb.append("\n");

// ===== パン粉 =====

        sb.append("【パン粉状況報告】\n\n");
        sb.append(breadcrumbsReport);
        sb.append("\n\n");

// ===== Google =====

        sb.append("【Google件数】\n\n");

        sb.append("Google：総口コミ数")
                .append(todayGoogle)
                .append("件（前日")
                .append(yesterdayGoogle)
                .append("件）\n");

        sb.append("前日から")
                .append(todayGoogle - yesterdayGoogle)
                .append("件増加\n\n");

// ===== キャンペーン =====

        sb.append("キャンペーン提供数：")
                .append(campaignCount)
                .append("個\n");

        sb.append("店舗在庫数：")
                .append(iceStock)
                .append("個");

        return sb.toString();

    }
}