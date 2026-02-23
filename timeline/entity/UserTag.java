package com.xunmeng.pinduoduo.timeline.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UserTag implements Serializable {
    private static final String TYPE_CATEGORY = "CATEGORY";
    private static final String TYPE_MEDAL = "MEDAL";
    public String bg_color;
    public boolean can_like;
    public String color;
    public boolean has_liked;
    public String label_id;
    public int liked_cnt;
    public String logo_url;
    public boolean show;
    public String text;
    private String type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserTag userTag = (UserTag) obj;
        if (this.show != userTag.show || this.liked_cnt != userTag.liked_cnt || this.has_liked != userTag.has_liked || this.can_like != userTag.can_like || !q.a(this.text, userTag.text) || !q.a(this.color, userTag.color) || !q.a(this.bg_color, userTag.bg_color) || !q.a(this.label_id, userTag.label_id)) {
            return false;
        }
        return q.a(this.logo_url, userTag.logo_url);
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.text;
        int i5 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.color;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.bg_color;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.label_id;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.logo_url;
        if (str5 != null) {
            i5 = l.i(str5);
        }
        return ((i9 + i5) * 31) + (this.show ? 1 : 0);
    }

    public boolean isCategory() {
        if (!TextUtils.isEmpty(this.text) && TextUtils.equals(this.type, TYPE_CATEGORY)) {
            return true;
        }
        return false;
    }

    public boolean isMedal() {
        if (!TextUtils.isEmpty(this.text) && TextUtils.equals(this.type, "MEDAL")) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "UserTag{text='" + this.text + "', color='" + this.color + "', bg_color='" + this.bg_color + "', label_id='" + this.label_id + "', logo_url='" + this.logo_url + "', show=" + this.show + '}';
    }
}
