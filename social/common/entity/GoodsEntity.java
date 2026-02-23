package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class GoodsEntity {
    @SerializedName(alternate = {"description_text"}, value = "deduct_text")
    private String deductText;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("goods_link_url")
    private String goodsLinkUrl;
    @SerializedName("goods_name")
    private String goodsName;
    @SerializedName("goods_num")
    private String goodsNum;
    @SerializedName("goods_status")
    private int goodsStatus;
    @SerializedName("tag")
    private String goodsTag;
    @SerializedName("is_brand")
    private boolean isBrand;
    @SerializedName("labels")
    private List<String> labels;
    @SerializedName("mall_fav_info")
    private String mallFavInfo;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("mall_logo")
    private String mallLogo;
    @SerializedName("mall_name")
    private String mallName;
    @SerializedName("route_url")
    private String mallRouteUrl;
    @SerializedName("mall_sales")
    private String mallSales;
    @SerializedName("max_price")
    private long maxPrice;
    @SerializedName("min_price")
    private long minPrice;
    @SerializedName("price_style")
    private int priceStyle;
    @SerializedName("sales_tip")
    private String salesTip;
    @SerializedName("sold_quantity")
    private int soldQuantity;
    @SerializedName("tag_map")
    private Moment.TagFactory tagFactory;
    @SerializedName("hd_thumb_url")
    private String thumbUrl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ IconTag lambda$changeToMessageEntity$1$GoodsEntity(List list) {
        return (IconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.goodsId;
        String str2 = ((GoodsEntity) obj).goodsId;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    private String getMessageSalesTip() {
        int i = this.goodsStatus;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return com.pushsdk.a.d;
                    }
                    return ImString.getString((int) R.string.app_timeline_deleted);
                }
                return ImString.getString((int) R.string.app_timeline_sold_out);
            }
            return ImString.getString((int) R.string.app_timeline_not_on_sale);
        }
        String str = this.salesTip;
        if (str == null) {
            return SourceReFormat.formatGroupSales(this.soldQuantity);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject lambda$changeToMessageEntity$2$GoodsEntity(String str) {
        return (JsonObject) JSONFormatUtils.fromJson(str, JsonObject.class);
    }

    public GoodsMessageEntity changeToMessageEntity() {
        GoodsMessageEntity goodsMessageEntity = new GoodsMessageEntity();
        goodsMessageEntity.setGoodsID(this.goodsId);
        goodsMessageEntity.setGoodsName(this.goodsName);
        goodsMessageEntity.setGoodsThumbUrl(this.thumbUrl);
        goodsMessageEntity.setGoodsPrice(String.valueOf(this.minPrice));
        goodsMessageEntity.setSalesTip(getMessageSalesTip());
        goodsMessageEntity.setLinkUrl(getGoodsLinkUrl());
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.tagFactory).h(f.f21814a).g(g.f21815a).h(h.f21816a).h(i.f21817a).h(j.f21818a).f(k.b(goodsMessageEntity));
        return goodsMessageEntity;
    }

    public int hashCode() {
        String str = this.goodsId;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public String toString() {
        return "CommentGoods{goodsId='" + this.goodsId + "', goodsName='" + this.goodsName + "', soldQuantity=" + this.soldQuantity + ", minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", thumbUrl='" + this.thumbUrl + "', goodsStatus=" + this.goodsStatus + ", salesTip='" + this.salesTip + "', priceStyle=" + this.priceStyle + ", deductText='" + this.deductText + "', goodsTag='" + this.goodsTag + "'}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$changeToMessageEntity$0$GoodsEntity(List list) {
        return !list.isEmpty();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class GoodsMessageEntity {
        private String goodsID;
        private String goodsName;
        private String goodsPrice;
        private String goodsThumbUrl;
        private String linkUrl;
        private JsonObject logoPreview;
        private String salesTip;

        public void setGoodsID(String str) {
            this.goodsID = str;
        }

        public void setGoodsName(String str) {
            this.goodsName = str;
        }

        public void setGoodsPrice(String str) {
            this.goodsPrice = str;
        }

        public void setGoodsThumbUrl(String str) {
            this.goodsThumbUrl = str;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public void setLogoPreview(JsonObject jsonObject) {
            this.logoPreview = jsonObject;
        }

        public void setSalesTip(String str) {
            this.salesTip = str;
        }

        public String getGoodsID() {
            return this.goodsID;
        }

        public String getGoodsName() {
            return this.goodsName;
        }

        public String getGoodsPrice() {
            return this.goodsPrice;
        }

        public String getGoodsThumbUrl() {
            return this.goodsThumbUrl;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public JsonObject getLogoPreview() {
            return this.logoPreview;
        }

        public String getSalesTip() {
            return this.salesTip;
        }
    }

    public void setBrand(boolean z) {
        this.isBrand = z;
    }

    public void setDeductText(String str) {
        this.deductText = str;
    }

    public void setGoodsId(String str) {
        this.goodsId = str;
    }

    public void setGoodsLinkUrl(String str) {
        this.goodsLinkUrl = str;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public void setGoodsNum(String str) {
        this.goodsNum = str;
    }

    public void setGoodsStatus(int i) {
        this.goodsStatus = i;
    }

    public void setGoodsTag(String str) {
        this.goodsTag = str;
    }

    public void setMallFavInfo(String str) {
        this.mallFavInfo = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setMallLogo(String str) {
        this.mallLogo = str;
    }

    public void setMallName(String str) {
        this.mallName = str;
    }

    public void setMallRouteUrl(String str) {
        this.mallRouteUrl = str;
    }

    public void setMallSales(String str) {
        this.mallSales = str;
    }

    public void setMaxPrice(long j) {
        this.maxPrice = j;
    }

    public void setMinPrice(long j) {
        this.minPrice = j;
    }

    public void setPriceStyle(int i) {
        this.priceStyle = i;
    }

    public void setSalesTip(String str) {
        this.salesTip = str;
    }

    public void setSoldQuantity(int i) {
        this.soldQuantity = i;
    }

    public void setTagFactory(Moment.TagFactory tagFactory) {
        this.tagFactory = tagFactory;
    }

    public void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public String getDeductText() {
        return this.deductText;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public String getGoodsLinkUrl() {
        return this.goodsLinkUrl;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public String getGoodsNum() {
        return this.goodsNum;
    }

    public int getGoodsStatus() {
        return this.goodsStatus;
    }

    public String getGoodsTag() {
        return this.goodsTag;
    }

    public List<String> getLabels() {
        return this.labels;
    }

    public String getMallFavInfo() {
        return this.mallFavInfo;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getMallLogo() {
        return this.mallLogo;
    }

    public String getMallName() {
        return this.mallName;
    }

    public String getMallRouteUrl() {
        return this.mallRouteUrl;
    }

    public String getMallSales() {
        return this.mallSales;
    }

    public long getMaxPrice() {
        return this.maxPrice;
    }

    public long getMinPrice() {
        return this.minPrice;
    }

    public int getPriceStyle() {
        return this.priceStyle;
    }

    public String getSalesTip() {
        return this.salesTip;
    }

    public int getSoldQuantity() {
        return this.soldQuantity;
    }

    public Moment.TagFactory getTagFactory() {
        return this.tagFactory;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }

    public boolean isBrand() {
        return this.isBrand;
    }
}
