package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentPostcard {
    @SerializedName("brand_logo")
    private String brandIconUrl;
    @SerializedName("brand_id")
    private String brandId;
    @SerializedName("brand_name")
    private String brandName;
    @SerializedName("brand_route_url")
    private String brandRouteUrl;
    private String categoryName;
    @SerializedName("coupon_price")
    private long couponPrice;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("goods_link_url")
    private String goodsLinkUrl;
    @SerializedName("goods_name")
    private String goodsName;
    @SerializedName("goods_reservation")
    private String goodsReservation;
    @SerializedName("goods_status")
    private int goodsStatus;
    @SerializedName("is_brand")
    private boolean isBrand;
    private boolean isCateFirst;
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
    private int scene;
    @SerializedName("sold_quantity")
    private int soldQuantity;
    @SerializedName("tag_map")
    private Moment.TagFactory tagFactory;
    @SerializedName("tag_list")
    private List<TextTag> tagList;
    @SerializedName("hd_thumb_url")
    private String thumbUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentPostcard commentPostcard = (CommentPostcard) obj;
        return q.a(this.goodsId, commentPostcard.goodsId) && q.a(this.mallId, commentPostcard.mallId) && q.a(this.brandId, commentPostcard.brandId) && this.scene == commentPostcard.scene;
    }

    public List<TextTag> getTagList() {
        if (this.tagList == null) {
            this.tagList = new ArrayList(0);
        }
        return this.tagList;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.goodsId;
        int i3 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.mallId;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.brandId;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        }
        return i5 + i3;
    }

    public String toString() {
        return "CommentGoods{goodsId='" + this.goodsId + "', goodsName='" + this.goodsName + "', soldQuantity=" + this.soldQuantity + ", minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", thumbUrl='" + this.thumbUrl + "', goodsStatus=" + this.goodsStatus + ", salesTip='" + this.salesTip + "', priceStyle=" + this.priceStyle + '}';
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class TextTag {
        private String text;

        public void setText(String str) {
            this.text = str;
        }

        public String getText() {
            return this.text;
        }
    }

    public void setBrand(boolean z) {
        this.isBrand = z;
    }

    public void setBrandIconUrl(String str) {
        this.brandIconUrl = str;
    }

    public void setBrandId(String str) {
        this.brandId = str;
    }

    public void setBrandName(String str) {
        this.brandName = str;
    }

    public void setBrandRouteUrl(String str) {
        this.brandRouteUrl = str;
    }

    public void setCateFirst(boolean z) {
        this.isCateFirst = z;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setCouponPrice(long j) {
        this.couponPrice = j;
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

    public void setGoodsReservation(String str) {
        this.goodsReservation = str;
    }

    public void setGoodsStatus(int i) {
        this.goodsStatus = i;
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

    public void setScene(int i) {
        this.scene = i;
    }

    public void setSoldQuantity(int i) {
        this.soldQuantity = i;
    }

    public void setTagFactory(Moment.TagFactory tagFactory) {
        this.tagFactory = tagFactory;
    }

    public void setTagList(List<TextTag> list) {
        this.tagList = list;
    }

    public void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public String getBrandIconUrl() {
        return this.brandIconUrl;
    }

    public String getBrandId() {
        return this.brandId;
    }

    public String getBrandName() {
        return this.brandName;
    }

    public String getBrandRouteUrl() {
        return this.brandRouteUrl;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public long getCouponPrice() {
        return this.couponPrice;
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

    public String getGoodsReservation() {
        return this.goodsReservation;
    }

    public int getGoodsStatus() {
        return this.goodsStatus;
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

    public int getScene() {
        return this.scene;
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

    public boolean isCateFirst() {
        return this.isCateFirst;
    }
}
