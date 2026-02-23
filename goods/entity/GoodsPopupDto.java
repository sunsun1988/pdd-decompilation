package com.xunmeng.pinduoduo.goods.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsPopupDto implements ISelfParser {
    @SerializedName("name")
    private String name;
    @SerializedName("payload")
    private JsonElement payload;
    private transient String payloadString;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsPopupDto)) {
            return false;
        }
        GoodsPopupDto goodsPopupDto = (GoodsPopupDto) obj;
        String str = this.name;
        if (str == null ? goodsPopupDto.name != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, goodsPopupDto.name)) {
            return false;
        }
        JsonElement jsonElement = this.payload;
        JsonElement jsonElement2 = goodsPopupDto.payload;
        if (jsonElement != null) {
            return jsonElement.equals(jsonElement2);
        }
        return jsonElement2 == null;
    }

    public String getPayloadString() {
        if (TextUtils.isEmpty(this.payloadString)) {
            onParse();
        }
        return this.payloadString;
    }

    public int hashCode() {
        int i;
        String str = this.name;
        int i2 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        JsonElement jsonElement = this.payload;
        if (jsonElement != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        }
        return i3 + i2;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.ISelfParser
    public void onParse() {
        JsonElement jsonElement = this.payload;
        if (jsonElement != null) {
            if (jsonElement instanceof com.google.gson.l) {
                this.payloadString = jsonElement.getAsString();
            } else {
                this.payloadString = jsonElement.toString();
            }
        }
    }

    public String toString() {
        return "GoodsPopupDto{name='" + this.name + "', payload=" + this.payload + '}';
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPayload(JsonElement jsonElement) {
        this.payload = jsonElement;
    }

    public String getName() {
        return this.name;
    }

    public JsonElement getPayload() {
        return this.payload;
    }
}
