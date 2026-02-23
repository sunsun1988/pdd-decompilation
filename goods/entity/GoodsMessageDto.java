package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsMessageDto implements ISelfParser {
    @SerializedName("name")
    private String name;
    @SerializedName("payload")
    private JsonElement payload;
    private transient JSONObject payloadAsJson;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsMessageDto)) {
            return false;
        }
        GoodsMessageDto goodsMessageDto = (GoodsMessageDto) obj;
        String str = this.name;
        if (str == null ? goodsMessageDto.name != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, goodsMessageDto.name)) {
            return false;
        }
        JsonElement jsonElement = this.payload;
        JsonElement jsonElement2 = goodsMessageDto.payload;
        if (jsonElement != null) {
            return jsonElement.equals(jsonElement2);
        }
        return jsonElement2 == null;
    }

    public JSONObject getPayloadAsJson() {
        if (this.payloadAsJson == null) {
            onParse();
        }
        return this.payloadAsJson;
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
        if (this.payload != null) {
            try {
                this.payloadAsJson = new JSONObject(this.payload.toString());
            } catch (Exception e) {
                Logger.logE("GoodsMessageDto", "onParse(), e = " + e, "0");
            }
        }
    }

    public String toString() {
        return "GoodsMessageDto{name='" + this.name + "', payload=" + this.payload + '}';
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
