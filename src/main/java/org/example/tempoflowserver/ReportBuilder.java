package org.example.tempoflowserver;

public class ReportBuilder {
    public static void printTitle(Brand brand) {

        System.out.println("====================");
        System.out.println("ブランド：" + brand.brandName);
    }

    public static void printLoinInfo(Brand brand) {

        System.out.println("【ロース・リブ】");
        System.out.println("納品：" + brand.loinDeliveryToday + "本");
        System.out.println("掃除前：" + brand.loinStockBeforeCleaning + "本");
        System.out.println("掃除後：" + brand.loinStockAfterCleaning + "本");
        System.out.println();

    }
    public static void printFiletInfo(Brand brand) {

        if (!brand.brandName.equals("和豚もちぶた")) {
            return;
        }

        System.out.println("【フィレ】");
        System.out.println("納品：" + brand.filletDeliveryToday + "本");
        System.out.println("掃除前：" + brand.filletStockBeforeCleaning + "本");
        System.out.println("掃除後：" + brand.filletStockAfterCleaning + "本");
        System.out.println();

    }

}
