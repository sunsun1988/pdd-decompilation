package com.xunmeng.pinduoduo.app_bubble;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TitanOldBubbleData implements l {
    public String img;
    public String post_text;
    public String pre_text;
    public TitanBubbleRichText rich_text;
    public String type;
    public String url;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class TitanBubbleRichText {
        public String color;
        public String text;
        public String url;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TitanBubbleRichText titanBubbleRichText = (TitanBubbleRichText) obj;
            String str = this.text;
            if (str == null ? titanBubbleRichText.text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, titanBubbleRichText.text)) {
                return false;
            }
            String str2 = this.url;
            if (str2 == null ? titanBubbleRichText.url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, titanBubbleRichText.url)) {
                return false;
            }
            String str3 = this.color;
            String str4 = titanBubbleRichText.color;
            if (str3 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str4);
            }
            return str4 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            String str = this.text;
            int i3 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i4 = i * 31;
            String str2 = this.url;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i2 = 0;
            }
            int i5 = (i4 + i2) * 31;
            String str3 = this.color;
            if (str3 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            }
            return i5 + i3;
        }

        public String toString() {
            return "TitanBubbleRichText{text='" + this.text + "', url='" + this.url + "', color='" + this.color + "'}";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TitanOldBubbleData titanOldBubbleData = (TitanOldBubbleData) obj;
        String str = this.type;
        if (str == null ? titanOldBubbleData.type != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, titanOldBubbleData.type)) {
            return false;
        }
        String str2 = this.pre_text;
        if (str2 == null ? titanOldBubbleData.pre_text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, titanOldBubbleData.pre_text)) {
            return false;
        }
        String str3 = this.img;
        if (str3 == null ? titanOldBubbleData.img != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, titanOldBubbleData.img)) {
            return false;
        }
        TitanBubbleRichText titanBubbleRichText = this.rich_text;
        if (titanBubbleRichText == null ? titanOldBubbleData.rich_text != null : !titanBubbleRichText.equals(titanOldBubbleData.rich_text)) {
            return false;
        }
        String str4 = this.post_text;
        if (str4 == null ? titanOldBubbleData.post_text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, titanOldBubbleData.post_text)) {
            return false;
        }
        String str5 = this.url;
        String str6 = titanOldBubbleData.url;
        if (str5 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str5, str6);
        }
        return str6 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.type;
        int i6 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i7 = i * 31;
        String str2 = this.pre_text;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.img;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i9 = (i8 + i3) * 31;
        TitanBubbleRichText titanBubbleRichText = this.rich_text;
        if (titanBubbleRichText != null) {
            i4 = titanBubbleRichText.hashCode();
        } else {
            i4 = 0;
        }
        int i10 = (i9 + i4) * 31;
        String str4 = this.post_text;
        if (str4 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        String str5 = this.url;
        if (str5 != null) {
            i6 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        }
        return i11 + i6;
    }

    public String toString() {
        return "TitanOldBubbleData{type='" + this.type + "', pre_text='" + this.pre_text + "', img='" + this.img + "', rich_text=" + this.rich_text + ", post_text='" + this.post_text + "', url='" + this.url + "'}";
    }
}
