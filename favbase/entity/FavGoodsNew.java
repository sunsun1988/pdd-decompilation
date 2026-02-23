package com.xunmeng.pinduoduo.favbase.entity;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.favbase.n.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavGoodsNew {
    public static com.android.efix.a efixTag;
    @SerializedName("ad")
    private JsonElement ad;
    @SerializedName("biz_type")
    private String bizType;
    @SerializedName("neck_bar_vo")
    private g brandInfo;
    @SerializedName("can_merge_pay")
    private boolean canMergePay;
    @SerializedName("can_open_sku")
    private boolean canOpenSku;
    @SerializedName("cant_merge_pay_doc")
    public String cantMergePayDoc;
    @SerializedName("goods_pic_bottom_cell")
    private com.xunmeng.pinduoduo.favbase.entity.a couponInfo;
    @SerializedName("base_goods_info")
    public a favBaseGoods;
    @SerializedName("goods_icons")
    private List<IconTag> goodsIcons;
    @SerializedName("goods_labels")
    private List<TagNew> goodsLabels;
    public transient boolean hasExpanded;
    private transient boolean isExpanded;
    private boolean isFirstGetPositiveReview = true;
    @SerializedName("mall_info")
    private MallInfo mallInfo;
    @SerializedName("morgan_type")
    private String morganType;
    @SerializedName("p_rec")
    private JsonElement pRec;
    @SerializedName("positive_review")
    private String positiveReview;
    @SerializedName("pre_render_data")
    private JsonElement preRenderData;
    @SerializedName("pxq_info")
    private m pxqEntity;
    @SerializedName("rec_similar_url")
    private String recSimilarUrl;
    private transient List<Goods> similarGoodsList;
    @SerializedName("discount_rich_text")
    private com.xunmeng.pinduoduo.favbase.entity.a singleDiscountPriceRichText;
    @SerializedName("selected_skus")
    private List<SkuInfo> skuInfos;
    @SerializedName("top_goods_banner")
    private List<f> topGoodsBanner;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends Goods {
        @SerializedName("is_on_sale")

        /* renamed from: a  reason: collision with root package name */
        public long f15052a;
        @SerializedName("start_time")
        public long b;
        @SerializedName("favorited_time")
        public long c;
        @SerializedName("has_bought")
        public boolean d;
        @SerializedName("has_pin_card")
        public boolean e;
        @SerializedName("is_prohibited")
        public boolean f;
        @SerializedName("group_id")
        public long g;
        @SerializedName("sold_quantity")
        public long h;
        @SerializedName("price_str")
        public String i;
        @SerializedName("promo_price")
        public long j;
        @SerializedName("promo_price_str")
        public String k;
        @SerializedName("discount_amount")
        public long l;
        @SerializedName("discount_rates")
        public int m;
        @SerializedName("show_discount_type")
        public String n;
        @SerializedName("goods_limit_number")
        public Long o;
        @SerializedName("sku_ids")
        public List<String> p;
        @SerializedName("mall_coupon_available")
        public int q;
        @SerializedName("reduced_price")
        public long r;
        @SerializedName("quantity")
        public long s;
        @SerializedName("channel")
        public int t;
        @SerializedName("oversea_type")
        public int u;
        @SerializedName("watermark_suffix")
        public String v;
        @SerializedName("activity_id")
        public String w;
        @SerializedName("subsidy_amount")
        public long x;
        @SerializedName("activity_price_prefix")
        public String y;
        @SerializedName("is_pre_sale")
        private int z;
    }

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 6491);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return com.xunmeng.pinduoduo.basekit.util.q.a(this.favBaseGoods, ((FavGoodsNew) obj).favBaseGoods);
    }

    public String getActivityId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6477);
        if (c.f1422a) {
            return (String) c.b;
        }
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return StringUtil.getNonNullString(aVar.w);
        }
        return com.pushsdk.a.d;
    }

    public String getBizType() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6453);
        if (c.f1422a) {
            return (String) c.b;
        }
        return StringUtil.getNonNullString(this.bizType);
    }

    public List<IconTag> getGoodsIcons() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6471);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.goodsIcons == null) {
            this.goodsIcons = new ArrayList();
        }
        return this.goodsIcons;
    }

    public String getGoodsId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6445);
        if (c.f1422a) {
            return (String) c.b;
        }
        a aVar = this.favBaseGoods;
        if (aVar == null) {
            return com.pushsdk.a.d;
        }
        return aVar.getGoodsId();
    }

    public MallInfo getMallInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6465);
        if (c.f1422a) {
            return (MallInfo) c.b;
        }
        if (this.mallInfo == null) {
            this.mallInfo = new MallInfo();
        }
        return this.mallInfo;
    }

    public String getPositiveReview() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6474);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.isFirstGetPositiveReview && AbTest.instance().isFlowControl("ab_goods_favorite_disable_positive_review_6340", false)) {
            this.positiveReview = com.pushsdk.a.d;
        }
        this.isFirstGetPositiveReview = false;
        if (this.positiveReview == null) {
            this.positiveReview = com.pushsdk.a.d;
        }
        return this.positiveReview;
    }

    public List<TagNew> getRedLabels() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6459);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.goodsLabels == null) {
            this.goodsLabels = Collections.emptyList();
        }
        return this.goodsLabels;
    }

    public List<SkuInfo> getSelectedSkus() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6461);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.skuInfos == null) {
            this.skuInfos = Collections.emptyList();
        }
        return this.skuInfos;
    }

    public com.xunmeng.pinduoduo.favbase.entity.a getSingleDiscountPriceRichText() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6481);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.favbase.entity.a) c.b;
        }
        com.xunmeng.pinduoduo.favbase.entity.a aVar = this.singleDiscountPriceRichText;
        if (aVar == null || aVar.a()) {
            return null;
        }
        return this.singleDiscountPriceRichText;
    }

    public List<f> getTopGoodsBanner() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6451);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<f> list = this.topGoodsBanner;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public int hashCode() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6488);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.basekit.util.q.c(Integer.valueOf(getMergePayType()), this.favBaseGoods, getPxqEntity(), getRecSimilarUrl(), this.goodsLabels, getGoodsIcons(), getMallInfo(), this.skuInfos, getPreRenderData(), Boolean.valueOf(this.canMergePay));
    }

    public boolean isGoodsOnSale() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 6469);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getOnSale() == 1 && getQuantity() > 0;
    }

    public void trackRedLabels(Context context, int i) {
        String str;
        if (!com.android.efix.d.c(new Object[]{context, new Integer(i)}, this, efixTag, false, 6483).f1422a && !getRedLabels().isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(getRedLabels());
            while (V.hasNext()) {
                EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(context).impr().pageElSn(422687).append("tagtype", ((n.c) V.next()).getTagType()).append("tabtype", i);
                a aVar = this.favBaseGoods;
                if (aVar != null) {
                    str = aVar.goods_id;
                } else {
                    str = com.pushsdk.a.d;
                }
                append.append("goodsid", str).track();
            }
        }
    }

    public String getBuyPrompt() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            if (aVar.r > 0) {
                return "reduced_price";
            }
            if (this.favBaseGoods.q == 1) {
                return "mall_coupon_available";
            }
            if (this.favBaseGoods.s < 200 && this.favBaseGoods.s > 0) {
                return "quantity";
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    public String getDetailUrl() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.link_url;
        }
        return com.pushsdk.a.d;
    }

    public long getDiscountAmount() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.l;
        }
        return 0L;
    }

    public int getDiscountRates() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.m;
        }
        return 0;
    }

    public String getEventType() {
        a aVar = this.favBaseGoods;
        if (aVar == null) {
            return com.pushsdk.a.d;
        }
        return aVar.event_type;
    }

    public long getFavoritedTime() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.c;
        }
        return 0L;
    }

    public Long getGoodsLimitNumber() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.o;
        }
        return null;
    }

    public String getGoodsName() {
        a aVar = this.favBaseGoods;
        if (aVar == null) {
            return com.pushsdk.a.d;
        }
        return aVar.goods_name;
    }

    public long getGroupId() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.g;
        }
        return 0L;
    }

    public String getHdUrl() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.hd_url;
        }
        return com.pushsdk.a.d;
    }

    public int getLikeFrom() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.t;
        }
        return 0;
    }

    public int getMallCouponAvailable() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.q;
        }
        return 0;
    }

    public int getMergePayType() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.u;
        }
        return 0;
    }

    public long getOnSale() {
        a aVar = this.favBaseGoods;
        if (aVar == null) {
            return 0L;
        }
        return aVar.f15052a;
    }

    public long getPrice() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.price;
        }
        return 0L;
    }

    public String getPricePrefix() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.y;
        }
        return com.pushsdk.a.d;
    }

    public String getPriceStr() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.i;
        }
        return com.pushsdk.a.d;
    }

    public long getPromoPrice() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.j;
        }
        return 0L;
    }

    public String getPromoPriceStr() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.k;
        }
        return null;
    }

    public long getQuantity() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.s;
        }
        return 0L;
    }

    public long getReducePrice() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.r;
        }
        return 0L;
    }

    public String getSalesTip() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.sales_tip;
        }
        return com.pushsdk.a.d;
    }

    public String getShortName() {
        a aVar = this.favBaseGoods;
        if (aVar == null) {
            return com.pushsdk.a.d;
        }
        return aVar.short_name;
    }

    public String getShowDiscountType() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.n;
        }
        return null;
    }

    public List<String> getSkuIds() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.p;
        }
        return null;
    }

    public long getSoldQuantity() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.h;
        }
        return 0L;
    }

    public long getStartTime() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.b;
        }
        return 0L;
    }

    public String getThumbUrl() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.thumb_url;
        }
        return com.pushsdk.a.d;
    }

    public String getWatermarkSuffix() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.v;
        }
        return com.pushsdk.a.d;
    }

    public boolean hasBought() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.d;
        }
        return false;
    }

    public boolean hasPinCard() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.e;
        }
        return false;
    }

    public boolean isProhibited() {
        a aVar = this.favBaseGoods;
        if (aVar != null) {
            return aVar.f;
        }
        return false;
    }

    public void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public void setSimilarGoodsList(List<Goods> list) {
        this.similarGoodsList = list;
    }

    public boolean canMergePay() {
        return this.canMergePay;
    }

    public boolean canOpenSku() {
        return this.canOpenSku;
    }

    public JsonElement getAd() {
        return this.ad;
    }

    public g getBranInfo() {
        return this.brandInfo;
    }

    public String getCantMergePayDoc() {
        return this.cantMergePayDoc;
    }

    public com.xunmeng.pinduoduo.favbase.entity.a getCouponInfo() {
        return this.couponInfo;
    }

    public String getMorganType() {
        return this.morganType;
    }

    public JsonElement getPRec() {
        return this.pRec;
    }

    public JsonElement getPreRenderData() {
        return this.preRenderData;
    }

    public m getPxqEntity() {
        return this.pxqEntity;
    }

    public String getRecSimilarUrl() {
        return this.recSimilarUrl;
    }

    public List<Goods> getSimilarGoodsList() {
        return this.similarGoodsList;
    }

    public boolean isExpanded() {
        return this.isExpanded;
    }
}
