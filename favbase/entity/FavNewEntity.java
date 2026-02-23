package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavNewEntity {
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    private a data;
    @SerializedName("front_control")
    public Object frontControl;
    @SerializedName("goods_icons")
    private List<IconTag> goodsIcons;
    @SerializedName("goods_list")
    private List<FavGoodsNew> goodsList;
    @SerializedName("has_more")
    public boolean hasMore = true;
    @SerializedName("last_context")
    private String lastContext;
    @SerializedName("merge_pay_rule_vo")
    private b mergePayRule;
    @SerializedName("list_title")
    public String promptTitle;
    @SerializedName("list_end_message")
    public String sizeLimitText;
    @SerializedName("trigger_actions")
    private List<c> triggerActions;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("filter_sold_out_goods")

        /* renamed from: a  reason: collision with root package name */
        public boolean f15053a;
        @SerializedName("emptyDoc")
        public String b;
        @SerializedName("favGoodsHash")
        public String c;
        @SerializedName("store_select")
        public String d = "false";
        @SerializedName("show_category")
        private int f;

        public boolean e() {
            if (this.f == 1) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("max_merge_pay_goods_number")

        /* renamed from: a  reason: collision with root package name */
        public int f15054a;
        @SerializedName("sku_over_limit_warning")
        public String b;
        @SerializedName("merge_pay_limit_volist")
        private List<MergePayLimit> d;

        public List<MergePayLimit> c() {
            if (this.d == null) {
                this.d = Collections.emptyList();
            }
            return this.d;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("action_name")

        /* renamed from: a  reason: collision with root package name */
        public String f15055a;
        @SerializedName("action_type")
        public int b;
        @SerializedName("trigger_time")
        public String c;
    }

    public boolean canShowCashBackCoupon() {
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(this.triggerActions)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.triggerActions);
        while (V.hasNext()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("cashback_coupon", ((c) V.next()).f15055a)) {
                return true;
            }
        }
        return false;
    }

    public a getFavData() {
        a aVar = this.data;
        if (aVar == null) {
            return new a();
        }
        return aVar;
    }

    public List<FavGoodsNew> getList() {
        if (this.goodsList == null) {
            this.goodsList = Collections.emptyList();
        }
        return this.goodsList;
    }

    public String getLastContext() {
        return this.lastContext;
    }

    public String getListTitle() {
        return this.promptTitle;
    }

    public b getMergePayRule() {
        return this.mergePayRule;
    }
}
