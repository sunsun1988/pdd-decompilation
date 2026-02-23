package com.xunmeng.pinduoduo.search.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IAd;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchResultEntity extends Goods implements IAd, NearbyGroup.NearByGroupContainer {
    public static final int FEAT_NEW_NEAR_BY = 1;
    public static com.android.efix.a efixTag;
    @SerializedName("personalize_coupon_info")
    private com.xunmeng.pinduoduo.search.entity.c couponInfo;
    private transient boolean handledTagAboutInfo;
    @SerializedName("layout_style")
    private int layoutStyle;
    @SerializedName("list_type")
    private int listType;
    @SerializedName("phone_rank_list_info")
    private b mPhoneRankInfo;
    @SerializedName("similar_entrance")
    private d mSimilarTagInfo;
    @SerializedName("mall_name_tag")
    private a mallNameTag;
    private transient int onImageBottomViewType;
    @SerializedName("phone_color_tags")
    private List<String> phoneColorTags;
    @SerializedName("phone_memory_tags")
    private List<String> phoneMemoryTags;
    private transient String prefixText;
    private int priceSrc;
    @SerializedName("price_suffix_info")
    public String priceSuffix;
    @SerializedName("prop_tag_list")
    private List<c> propTagList;
    @SerializedName("repurchase_info")
    private u repurchaseInfo;
    @SerializedName("negative_feedback")
    private com.xunmeng.pinduoduo.search.e.b searchDisLikeFeedback;
    private transient Boolean showRepurchaseInfo;
    @SerializedName("sku_property")
    private m skuProp;
    private w tag_ext;
    private transient boolean browsed = false;
    private boolean similarEntryAnimationEnd = false;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface ListType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f20123a;
        @SerializedName("text_color")
        public String b;
        @SerializedName("background_color")
        public String c;
    }

    public void clearPhonePropInfo() {
        this.phoneMemoryTags = null;
        this.phoneColorTags = null;
    }

    public void clearPhoneRankInfo() {
        this.mPhoneRankInfo = null;
    }

    public void clearPropTags() {
        this.propTagList = null;
    }

    public void clearSkuFilterInfo() {
        this.skuProp = null;
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public boolean equals(Object obj) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 22708);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchResultEntity searchResultEntity = (SearchResultEntity) obj;
        return TextUtils.equals(this.goods_id, searchResultEntity.goods_id) && TextUtils.equals(this.goods_name, searchResultEntity.goods_name);
    }

    public boolean hasValidPhonePropInfo() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22731);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (hasValidSkuFilterInfo()) {
            return false;
        }
        List<String> phoneMemoryTags = getPhoneMemoryTags();
        List<String> phoneColorTags = getPhoneColorTags();
        return (phoneMemoryTags != null && com.xunmeng.pinduoduo.aop_defensor.l.u(phoneMemoryTags) > 0) || (phoneColorTags != null && com.xunmeng.pinduoduo.aop_defensor.l.u(phoneColorTags) > 0);
    }

    public boolean hasValidPhoneRankInfo() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22733);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        b phoneRankInfo = getPhoneRankInfo();
        return (phoneRankInfo == null || TextUtils.isEmpty(phoneRankInfo.f20124a)) ? false : true;
    }

    public boolean hasValidPropTags() {
        List<c> propTagList;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22741);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return (hasValidSkuFilterInfo() || (propTagList = getPropTagList()) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(propTagList) <= 0) ? false : true;
    }

    public boolean hasValidSkuFilterInfo() {
        m skuProp;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22729);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return (!com.xunmeng.pinduoduo.search.s.u.A() || (skuProp = getSkuProp()) == null || TextUtils.isEmpty(skuProp.c())) ? false : true;
    }

    public boolean hasValidTagList() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22727);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return !getTagList().isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public int hashCode() {
        int i;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22716);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        if (this.goods_id != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(this.goods_id);
        } else {
            i = 0;
        }
        return (i * 31) + (this.goods_name != null ? com.xunmeng.pinduoduo.aop_defensor.l.i(this.goods_name) : 0);
    }

    public boolean isShowRepurchaseInfo() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22725);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Boolean bool = this.showRepurchaseInfo;
        if (bool == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public void setShowRepurchaseInfo(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 22724).f1422a && this.showRepurchaseInfo == null) {
            this.showRepurchaseInfo = Boolean.valueOf(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods
    public String toString() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, efixTag, false, 22717);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return "SearchResultEntity{goods_id='" + this.goods_id + "', goods_name='" + this.goods_name + "', price=" + this.price + ", customer_num=" + this.customer_num + ", thumb_url='" + this.thumb_url + "', hd_thumb_url='" + this.hd_thumb_url + "', cnt=" + this.cnt + ", sales=" + this.sales + ", group=" + this.group + '}';
    }

    public String getGoods_name() {
        if (this.goods_name == null) {
            return com.pushsdk.a.d;
        }
        return this.goods_name;
    }

    public long getPrice() {
        if (this.group == null) {
            return this.price;
        }
        return this.group.price;
    }

    public boolean isRec() {
        int i = this.listType;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public void setBrowsed(boolean z) {
        this.browsed = z;
    }

    public void setCouponInfo(com.xunmeng.pinduoduo.search.entity.c cVar) {
        this.couponInfo = cVar;
    }

    public void setGoods_id(String str) {
        this.goods_id = str;
    }

    public void setHandledTagAboutInfo(boolean z) {
        this.handledTagAboutInfo = z;
    }

    public void setIcon(IconTag iconTag) {
        this.icon = iconTag;
    }

    public void setOnImageBottomViewType(int i) {
        this.onImageBottomViewType = i;
    }

    public void setPrefixText(String str) {
        this.prefixText = str;
    }

    public void setPrice(long j) {
        this.price = j;
    }

    public void setPriceSrc(int i) {
        this.priceSrc = i;
    }

    public void setSimilarEntryAnimationEnd(boolean z) {
        this.similarEntryAnimationEnd = z;
    }

    public void setTag(int i) {
        this.tag = i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("desc")

        /* renamed from: a  reason: collision with root package name */
        public String f20124a;
        @SerializedName("brand_id")
        private String e;
        @SerializedName("link_url")
        private String f;

        public String b() {
            return this.f;
        }

        public String c() {
            return this.f20124a;
        }

        public String d() {
            return this.e;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String d;
        @SerializedName("text_color")
        private String e;
        @SerializedName("text_bold")
        private boolean f;

        public String a() {
            return this.d;
        }

        public String b() {
            return this.e;
        }

        public boolean c() {
            return this.f;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("style")
        private int b;

        public int a() {
            return this.b;
        }
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods, com.xunmeng.pinduoduo.entity.IAd
    public JsonElement getAd() {
        return this.ad;
    }

    public com.xunmeng.pinduoduo.search.entity.c getCouponInfo() {
        return this.couponInfo;
    }

    @Override // com.xunmeng.pinduoduo.entity.Goods, com.xunmeng.pinduoduo.entity.NearbyGroup.NearByGroupContainer
    public String getGoodsId() {
        return this.goods_id;
    }

    public String getGoods_id() {
        return this.goods_id;
    }

    public String getHd_thumb_wm() {
        return this.hd_thumb_wm;
    }

    public String getHd_url() {
        return this.hd_url;
    }

    public IconTag getIcon() {
        return this.icon;
    }

    public int getLayoutStyle() {
        return this.layoutStyle;
    }

    public String getLink_url() {
        return this.link_url;
    }

    public int getListType() {
        return this.listType;
    }

    public String getLong_thumb_url() {
        return this.long_thumb_url;
    }

    public String getLong_thumb_wm() {
        return this.long_thumb_wm;
    }

    public a getMallNameTag() {
        return this.mallNameTag;
    }

    public String getMall_name() {
        return this.mall_name;
    }

    public int getOnImageBottomViewType() {
        return this.onImageBottomViewType;
    }

    public List<String> getPhoneColorTags() {
        return this.phoneColorTags;
    }

    public List<String> getPhoneMemoryTags() {
        return this.phoneMemoryTags;
    }

    public b getPhoneRankInfo() {
        return this.mPhoneRankInfo;
    }

    public String getPrefixText() {
        return this.prefixText;
    }

    public int getPriceSrc() {
        return this.priceSrc;
    }

    public List<c> getPropTagList() {
        return this.propTagList;
    }

    public u getRepurchaseInfo() {
        return this.repurchaseInfo;
    }

    public com.xunmeng.pinduoduo.search.e.b getSearchDisLikeFeedback() {
        return this.searchDisLikeFeedback;
    }

    public d getSimilarTagInfo() {
        return this.mSimilarTagInfo;
    }

    public m getSkuProp() {
        return this.skuProp;
    }

    public int getTag() {
        return this.tag;
    }

    public w getTagExt() {
        return this.tag_ext;
    }

    public String getThumb_url() {
        return this.thumb_url;
    }

    public String getThumb_wm() {
        return this.thumb_wm;
    }

    public boolean isBrowsed() {
        return this.browsed;
    }

    public boolean isHandledTagAboutInfo() {
        return this.handledTagAboutInfo;
    }

    public boolean isSimilarEntryAnimationEnd() {
        return this.similarEntryAnimationEnd;
    }
}
