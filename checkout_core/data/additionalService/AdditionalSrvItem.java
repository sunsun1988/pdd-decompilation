package com.xunmeng.pinduoduo.checkout_core.data.additionalService;

import com.android.efix.a;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AdditionalSrvItem {
    public static a efixTag;
    @SerializedName("cell_display_item_list")
    private List<CellDisplayItem> cellDisplayItemList;
    @SerializedName("cell_float_title")
    private String cellFloatTitle;
    @SerializedName("cell_main_title")
    private String cellMainTitle;
    @SerializedName("type")
    private String type;

    public List<CellDisplayItem> getCellDisplayItemList() {
        return this.cellDisplayItemList;
    }

    public String getType() {
        return this.type;
    }
}
