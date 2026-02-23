package com.xunmeng.pinduoduo.app_bubble;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BubbleData implements l, Serializable {
    private static final long serialVersionUID = 5219196355486783795L;
    public String content;
    public String image_url;
    public String jump_link;
    public String msg_id;
    public String nickname;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BubbleData bubbleData = (BubbleData) obj;
        String str = this.content;
        if (str == null ? bubbleData.content != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, bubbleData.content)) {
            return false;
        }
        String str2 = this.image_url;
        if (str2 == null ? bubbleData.image_url != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, bubbleData.image_url)) {
            return false;
        }
        String str3 = this.jump_link;
        if (str3 == null ? bubbleData.jump_link != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, bubbleData.jump_link)) {
            return false;
        }
        String str4 = this.msg_id;
        if (str4 == null ? bubbleData.msg_id != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, bubbleData.msg_id)) {
            return false;
        }
        String str5 = this.nickname;
        String str6 = bubbleData.nickname;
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
        String str = this.content;
        int i5 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.image_url;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.jump_link;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.msg_id;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.nickname;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        }
        return i9 + i5;
    }

    public String toString() {
        return "BubbleData{content='" + this.content + "', image_url='" + this.image_url + "', jump_link='" + this.jump_link + "', msg_id='" + this.msg_id + "', nickname='" + this.nickname + "'}";
    }
}
