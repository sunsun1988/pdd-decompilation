package com.xunmeng.pinduoduo.social.common.entity;

import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UserTag implements Serializable {
    public String bg_color;
    public String color;
    public String text;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserTag userTag = (UserTag) obj;
        if (!q.a(this.text, userTag.text) || !q.a(this.color, userTag.color)) {
            return false;
        }
        return q.a(this.bg_color, userTag.bg_color);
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
        String str2 = this.color;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.bg_color;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        }
        return i5 + i3;
    }

    public String toString() {
        return "UserTag{text='" + this.text + "', color='" + this.color + "', bg_color='" + this.bg_color + "'}";
    }

    public UserTag(String str, String str2, String str3) {
        this.text = str;
        this.color = str2;
        this.bg_color = str3;
    }
}
