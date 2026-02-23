package com.xunmeng.pinduoduo.timeline.extension.badge.entity;

import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SmallUser {
    public String avatar;

    public int hashCode() {
        return q.c(this.avatar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q.a(this.avatar, ((SmallUser) obj).avatar);
        }
        return false;
    }

    public String toString() {
        return "SmallUser{avatar='" + this.avatar + "'}";
    }
}
