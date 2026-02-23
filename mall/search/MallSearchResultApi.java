package com.xunmeng.pinduoduo.mall.search;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallSearchResultApi {
    @SerializedName("correction_word")
    public String correctionWord;
    @SerializedName("filter_bars_info")
    private MallPageGoods.FilterBarsInfo filterBarsInfo;
    @SerializedName("goods_list")
    private List<MallGoods> goodsList;
    @SerializedName("has_unsupported_shipping_goods")
    public boolean hasUnsupportedShippingGoods;
    public List<MallGoods> items;
    @SerializedName("list_title")
    private String listTitle;
    @SerializedName("mall_coupon_info")
    private List<a> mallCouponInfo;
    @SerializedName("merge_pay_rule_vo")
    private com.xunmeng.pinduoduo.mall.combiner_order.u mergePayRuleVoBean;
    @SerializedName("recommend_index")
    public int recommendIndex = -1;
    @SerializedName("search_total")
    public int searchTotal = 0;
    public long server_time;
    public long total;

    public List<String> getMallCouponInfo() {
        if (this.mallCouponInfo != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mallCouponInfo);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (!TextUtils.isEmpty(aVar.a())) {
                    arrayList.add(aVar.a());
                }
            }
            return arrayList;
        }
        return null;
    }

    public void setGoodsList(List<MallGoods> list) {
        this.goodsList = list;
    }

    public void setListTitle(String str) {
        this.listTitle = str;
    }

    public void setMergePayRuleVoBean(com.xunmeng.pinduoduo.mall.combiner_order.u uVar) {
        this.mergePayRuleVoBean = uVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class a {
        @SerializedName("type")
        private int b;
        @SerializedName("desc")
        private String c;
        @SerializedName("background_color")
        private String d;
        @SerializedName("script_color")
        private String e;
        @SerializedName("transparent_degree")
        private float f;

        a() {
        }

        public String a() {
            return this.c;
        }
    }

    public MallPageGoods.FilterBarsInfo getFilterBarsInfo() {
        return this.filterBarsInfo;
    }

    public List<MallGoods> getGoodsList() {
        return this.goodsList;
    }

    public String getListTitle() {
        return this.listTitle;
    }

    public com.xunmeng.pinduoduo.mall.combiner_order.u getMergePayRuleVoBean() {
        return this.mergePayRuleVoBean;
    }
}
