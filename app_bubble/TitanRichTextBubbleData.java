package com.xunmeng.pinduoduo.app_bubble;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_bubble.TitanOldBubbleData;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TitanRichTextBubbleData implements u {
    private boolean click;
    private long end_time = Long.MAX_VALUE;
    private boolean expo;
    private String img_url;
    private String link_url;
    private JsonElement log;
    public String post_text;
    public String pre_text;
    public TitanOldBubbleData.TitanBubbleRichText rich_text;
    public int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TitanRichTextBubbleData titanRichTextBubbleData = (TitanRichTextBubbleData) obj;
        if (this.type != titanRichTextBubbleData.type || this.expo != titanRichTextBubbleData.expo || this.click != titanRichTextBubbleData.click) {
            return false;
        }
        String str = this.pre_text;
        if (str == null ? titanRichTextBubbleData.pre_text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, titanRichTextBubbleData.pre_text)) {
            return false;
        }
        String str2 = this.img_url;
        if (str2 == null ? titanRichTextBubbleData.img_url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, titanRichTextBubbleData.img_url)) {
            return false;
        }
        TitanOldBubbleData.TitanBubbleRichText titanBubbleRichText = this.rich_text;
        if (titanBubbleRichText == null ? titanRichTextBubbleData.rich_text != null : !titanBubbleRichText.equals(titanRichTextBubbleData.rich_text)) {
            return false;
        }
        String str3 = this.post_text;
        if (str3 == null ? titanRichTextBubbleData.post_text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, titanRichTextBubbleData.post_text)) {
            return false;
        }
        String str4 = this.link_url;
        if (str4 == null ? titanRichTextBubbleData.link_url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, titanRichTextBubbleData.link_url)) {
            return false;
        }
        JsonElement jsonElement = this.log;
        JsonElement jsonElement2 = titanRichTextBubbleData.log;
        if (jsonElement != null) {
            return jsonElement.equals(jsonElement2);
        }
        return jsonElement2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.type * 31;
        String str = this.pre_text;
        int i7 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i8 = (i6 + i) * 31;
        String str2 = this.img_url;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        TitanOldBubbleData.TitanBubbleRichText titanBubbleRichText = this.rich_text;
        if (titanBubbleRichText != null) {
            i3 = titanBubbleRichText.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str3 = this.post_text;
        if (str3 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str4 = this.link_url;
        if (str4 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i5 = 0;
        }
        int i12 = (((((i11 + i5) * 31) + (this.expo ? 1 : 0)) * 31) + (this.click ? 1 : 0)) * 31;
        JsonElement jsonElement = this.log;
        if (jsonElement != null) {
            i7 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        }
        return i12 + i7;
    }

    public String toString() {
        return "TitanRichTextBubbleData{type='" + this.type + "', pre_text='" + this.pre_text + "', img_url='" + this.img_url + "', rich_text=" + this.rich_text + ", post_text='" + this.post_text + "', link_url='" + this.link_url + "', expo=" + this.expo + ", click=" + this.click + '}';
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public String getGoodsId() {
        return v.a(this);
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public int getBubbleType() {
        return this.type;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public long getEndTime() {
        return this.end_time;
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
