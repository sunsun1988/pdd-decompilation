package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchDynamicViewEntity extends DynamicViewEntity {
    public static String DOMINO_MALL_TOP_LIST_LEGO = "pdd.search.scene.mall.top.list";
    public static String DOMINO_VEGETABLES_LEGO = "pdd.search.double_col.buy_vegetable";
    public static int LOC_GOODS_AREA = 1;
    public static int LOC_HEADER_AREA = 2;
    public static int LOC_INPUT_KB_AREA = 3;
    @SerializedName("dy_template_faas_api")
    private String dyTemplateFaasApi;
    @SerializedName("dy_template_sn")
    private String dyTemplateSn;
    private transient boolean isDominoLego;
    @SerializedName("item_span")
    private int itemSpan;
    private boolean legoFunExprException;

    public String getPackageName() {
        if (this.dyTemplateSn == null && this.isDominoLego) {
            String templateSn = getTemplateSn();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(DOMINO_VEGETABLES_LEGO, templateSn)) {
                this.dyTemplateSn = "pdd_search_double_col_buy_vegetable";
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(DOMINO_MALL_TOP_LIST_LEGO, templateSn)) {
                this.dyTemplateSn = "pdd_search_scene_mall_top_list";
            }
        }
        return this.dyTemplateSn;
    }

    public boolean isNeedTransfer2Fass() {
        if (!this.isDominoLego) {
            return false;
        }
        String packageName = getPackageName();
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("pdd_search_double_col_buy_vegetable", packageName) && !com.xunmeng.pinduoduo.aop_defensor.l.R("pdd_search_scene_mall_top_list", packageName)) {
            return false;
        }
        return true;
    }

    private JsonObject getDataJsonObject() {
        JsonElement data = getData();
        if (data != null && data.isJsonObject()) {
            return data.getAsJsonObject();
        }
        return null;
    }

    public void addBaseExtraData2Data(int i, String str, JsonElement jsonElement) {
        JsonObject dataJsonObject = getDataJsonObject();
        if (dataJsonObject == null) {
            return;
        }
        dataJsonObject.addProperty("card_display_location", Integer.valueOf(i));
        if (str != null) {
            dataJsonObject.addProperty("rn", str);
        }
        if (jsonElement != null) {
            dataJsonObject.add("p_search", jsonElement);
        }
        setData(dataJsonObject);
    }

    public void addGoodsAreaExtraData2Data(int i, String str, JsonElement jsonElement, int i2, boolean z) {
        addBaseExtraData2Data(i, str, jsonElement);
        JsonObject dataJsonObject = getDataJsonObject();
        if (dataJsonObject == null) {
            return;
        }
        dataJsonObject.addProperty("list_style", Integer.valueOf(i2));
        dataJsonObject.addProperty("need_shrink_double_column_height", Boolean.valueOf(com.xunmeng.pinduoduo.search.s.u.N()));
        setData(dataJsonObject);
    }

    public void setDominoLego(boolean z) {
        this.isDominoLego = z;
    }

    public void setLegoFunExprException(boolean z) {
        this.legoFunExprException = z;
    }

    public String getDyTemplateFaasApi() {
        return this.dyTemplateFaasApi;
    }

    public int getItemSpan() {
        return this.itemSpan;
    }

    public boolean isLegoFunExprException() {
        return this.legoFunExprException;
    }
}
