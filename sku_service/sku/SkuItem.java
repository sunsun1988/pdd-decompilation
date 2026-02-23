package com.xunmeng.pinduoduo.sku_service.sku;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sku_service.entity.k;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuItem {
    public static final int ALL_DISABLE = 3;
    public static final int DISABLE = 2;
    public static final int HIGHLIGHTED = 1;
    public static final int NORMAL = 0;
    public long afterDiscountPrice;
    public String desc;
    public String displayDesc;
    public String groupUnitPrice;
    public boolean isAfterDisCountPriceShow;
    public String key;
    public String matchSkuText;
    public int realPos;
    public List<k> showContentList;
    public String singleUnitPrice;
    public int skuNum;
    public long skuPrice;
    public int status;
    public Map<String, JsonElement> trackExtraInfo;
    public JsonElement transData;
    public boolean isHotItem = false;
    public String suffixType = com.pushsdk.a.d;
    public String pageElSn = com.pushsdk.a.d;
    public int fontSize = 14;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuItem)) {
            return false;
        }
        SkuItem skuItem = (SkuItem) obj;
        String str = this.key;
        if (str == null ? skuItem.key != null : !l.R(str, skuItem.key)) {
            return false;
        }
        String str2 = this.desc;
        String str3 = skuItem.desc;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.key;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.desc;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public SkuItem() {
    }

    public SkuItem(String str) {
        this.desc = str;
    }

    public void setHotItem(boolean z) {
        this.isHotItem = z;
    }

    public boolean isHotItem() {
        return this.isHotItem;
    }
}
