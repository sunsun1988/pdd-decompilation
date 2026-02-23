package com.xunmeng.pinduoduo.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RankItem implements Serializable {
    private static final long serialVersionUID = 6230743375343619310L;
    @SerializedName("cnt")
    public long cnt;
    @SerializedName("customer_num")
    public int customerNum;
    @SerializedName("event_type")
    public String eventType;
    @SerializedName("goods_id")
    public String goodsId;
    @SerializedName("goods_name")
    public String goodsName;
    @SerializedName("group")
    public Group group;
    @SerializedName("hd_thumb_url")
    public String hdThumbUrl;
    @SerializedName("image_url")
    public String imageUrl;
    @SerializedName("is_app")
    public String isApp;
    @SerializedName("is_onsale")
    public int isOnSale;
    public String logo;
    @SerializedName("market_price")
    public long marketPrice;
    @SerializedName("normal_price")
    public long normalPrice;
    public long price;
    public long sales;
    @SerializedName("short_name")
    public String shortName;
    @SerializedName("thumb_url")
    public String thumbUrl;
    public long time;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Group implements Serializable {
        @SerializedName("customer_num")
        public long customerNum;
        @SerializedName("price")
        public long price;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Group group = (Group) obj;
            return this.customerNum == group.customerNum && this.price == group.price;
        }

        public int hashCode() {
            long j = this.customerNum;
            long j2 = this.price;
            return (((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }
    }

    public boolean equals(Object obj) {
        Group group;
        if (obj != null && (obj instanceof RankItem)) {
            RankItem rankItem = (RankItem) obj;
            return rankItem.cnt == this.cnt && eqs(rankItem.eventType, this.eventType) && eqs(rankItem.goodsId, this.goodsId) && eqs(rankItem.goodsName, this.goodsName) && eqs(rankItem.thumbUrl, this.thumbUrl) && eqs(rankItem.hdThumbUrl, this.hdThumbUrl) && eqs(rankItem.imageUrl, this.imageUrl) && eqs(rankItem.isApp, this.isApp) && rankItem.time == this.time && (group = rankItem.group) != null && group.equals(this.group) && rankItem.normalPrice == this.normalPrice && rankItem.marketPrice == this.marketPrice;
        }
        return false;
    }

    private boolean eqs(String str, String str2) {
        if ((str == null && str2 != null) || ((str2 == null && str != null) || (str != null && !l.R(str, str2)))) {
            return false;
        }
        return true;
    }

    public long getCustomerNum() {
        Group group = this.group;
        if (group == null) {
            return this.customerNum;
        }
        return group.customerNum;
    }

    public long getPrice() {
        Group group = this.group;
        if (group == null) {
            return this.price;
        }
        return group.price;
    }

    public long getSales() {
        long j = this.cnt;
        if (j == 0 && this.sales == 0) {
            return 0L;
        }
        if (j == 0) {
            return this.sales;
        }
        return j;
    }

    public String getShortName() {
        if (!TextUtils.isEmpty(this.shortName)) {
            return this.shortName;
        }
        return this.goodsName;
    }

    public String getThumbUrl() {
        if (!TextUtils.isEmpty(this.hdThumbUrl)) {
            return this.hdThumbUrl;
        }
        if (!TextUtils.isEmpty(this.thumbUrl)) {
            return this.thumbUrl;
        }
        return a.d;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.goodsId;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = l.i(str);
        }
        int i4 = i * 31;
        String str2 = this.goodsName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = l.i(str2);
        }
        int i5 = (i4 + i2) * 31;
        Group group = this.group;
        if (group != null) {
            i3 = group.hashCode();
        }
        return i5 + i3;
    }
}
