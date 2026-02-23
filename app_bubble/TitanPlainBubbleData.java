package com.xunmeng.pinduoduo.app_bubble;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TitanPlainBubbleData implements u {
    public String avatar_url;
    private boolean click;
    public String content;
    private long end_time = Long.MAX_VALUE;
    private boolean expo;
    @SerializedName("goods_id")
    private String goodsId;
    public String goods_tag;
    private String img_url;
    private String link_url;
    private JsonElement log;
    public String name;
    public String new_content;
    public int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TitanPlainBubbleData titanPlainBubbleData = (TitanPlainBubbleData) obj;
            if (this.type != titanPlainBubbleData.type || this.expo != titanPlainBubbleData.expo || this.click != titanPlainBubbleData.click) {
                return false;
            }
            String str = this.name;
            if (str == null ? titanPlainBubbleData.name != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, titanPlainBubbleData.name)) {
                return false;
            }
            String str2 = this.content;
            if (str2 == null ? titanPlainBubbleData.content != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, titanPlainBubbleData.content)) {
                return false;
            }
            String str3 = this.img_url;
            if (str3 == null ? titanPlainBubbleData.img_url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, titanPlainBubbleData.img_url)) {
                return false;
            }
            String str4 = this.link_url;
            if (str4 == null ? titanPlainBubbleData.link_url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, titanPlainBubbleData.link_url)) {
                return false;
            }
            String str5 = this.goodsId;
            if (str5 == null ? titanPlainBubbleData.goodsId != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str5, titanPlainBubbleData.goodsId)) {
                return false;
            }
            if (j$$ExternalSynthetic0.m0(this.new_content, titanPlainBubbleData.new_content) && j$$ExternalSynthetic0.m0(this.goods_tag, titanPlainBubbleData.goods_tag) && j$$ExternalSynthetic0.m0(this.avatar_url, titanPlainBubbleData.avatar_url)) {
                JsonElement jsonElement = this.log;
                JsonElement jsonElement2 = titanPlainBubbleData.log;
                if (jsonElement != null) {
                    return jsonElement.equals(jsonElement2);
                }
                return jsonElement2 == null;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.type * 31;
        String str = this.name;
        int i10 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i11 = (i9 + i) * 31;
        String str2 = this.content;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i12 = (i11 + i2) * 31;
        String str3 = this.img_url;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i13 = (i12 + i3) * 31;
        String str4 = this.link_url;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i14 = (((((i13 + i4) * 31) + (this.expo ? 1 : 0)) * 31) + (this.click ? 1 : 0)) * 31;
        String str5 = this.goodsId;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        } else {
            i5 = 0;
        }
        int i15 = (i14 + i5) * 31;
        JsonElement jsonElement = this.log;
        if (jsonElement != null) {
            i6 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        } else {
            i6 = 0;
        }
        int i16 = (i15 + i6) * 31;
        String str6 = this.new_content;
        if (str6 != null) {
            i7 = com.xunmeng.pinduoduo.aop_defensor.l.i(str6);
        } else {
            i7 = 0;
        }
        int i17 = (i16 + i7) * 31;
        String str7 = this.goods_tag;
        if (str7 != null) {
            i8 = com.xunmeng.pinduoduo.aop_defensor.l.i(str7);
        } else {
            i8 = 0;
        }
        int i18 = (i17 + i8) * 31;
        String str8 = this.avatar_url;
        if (str8 != null) {
            i10 = com.xunmeng.pinduoduo.aop_defensor.l.i(str8);
        }
        return i18 + i10;
    }

    public String toString() {
        return "TitanPlainBubbleData{type=" + this.type + ", name='" + this.name + "', goodsId='" + this.goodsId + "', content='" + this.content + "', img_url='" + this.img_url + "', link_url='" + this.link_url + "', expo=" + this.expo + ", click=" + this.click + ", new_content=" + this.new_content + ", goods_tag=" + this.goods_tag + ", avatar_url=" + this.avatar_url + '}';
    }

    public void setGoodsId(String str) {
        this.goodsId = str;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public int getBubbleType() {
        return this.type;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public long getEndTime() {
        return this.end_time;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public String getGoodsId() {
        return this.goodsId;
    }

    public String getImageUrl() {
        return this.img_url;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public String getLinkUrl() {
        return this.link_url;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public JsonElement getStatData() {
        return this.log;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public boolean shouldStatClick() {
        return this.click;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public boolean shouldStatExposure() {
        return this.expo;
    }
}
