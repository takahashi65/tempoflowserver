package org.example.tempoflowserver;

import java.util.ArrayList;
import java.util.List;


public class Brand {

    String brandName;

    // ロース・リブ
    int loinDeliveryToday;
    int loinStockBeforeCleaning;
    int loinStockAfterCleaning;

    // フィレ
    int filletDeliveryToday;
    int filletStockBeforeCleaning;
    int filletStockAfterCleaning;

    List<Cut> cuts = new ArrayList<>();

    double loinUsed;
    double filetUsed;

    public Brand(String brandName) {
        this.brandName = brandName;

    }
}