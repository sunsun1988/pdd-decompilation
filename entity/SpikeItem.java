package com.xunmeng.pinduoduo.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SpikeItem implements Serializable {
    @SerializedName("goods_id")
    public String goodsId;
    @SerializedName("goods_name")
    public String goodsName;
    public String hd_thumb_url;
    public String hd_thumb_wm;
    public boolean isFirstSpace;
    public boolean isNotice;
    @SerializedName("is_onsale")
    public int isOnsale;
    public boolean isSoldOut;
    public boolean isSpace;
    public boolean isTime;
    public boolean isTimeAxis;
    @SerializedName("list_desc")
    public String listDesc;
    @SerializedName("market_price")
    public long market_price;
    public String notice;
    @SerializedName("price")
    public long price;
    @SerializedName("quantity")
    public long quantity;
    @SerializedName("sold_quantity")
    public long soldQuantity;
    @SerializedName("start_time")
    public long startTime;
    @SerializedName("thumb_url")
    public String thumbUrl;
    public String thumb_wm;
    public String time;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.goodsId;
        String str2 = ((SpikeItem) obj).goodsId;
        if (str != null) {
            return l.R(str, str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.goodsId;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public String toString() {
        return "SpikeItem{goodsId='" + this.goodsId + "', goodsName='" + this.goodsName + "'}";
    }
}
