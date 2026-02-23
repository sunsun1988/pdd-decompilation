package com.xunmeng.pinduoduo.social.common.event;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a {
    public int d;

    public boolean equals(Object obj) {
        if (!(obj instanceof a) || this.d != ((a) obj).d) {
            return false;
        }
        return true;
    }

    public a(int i) {
        this.d = i;
    }

    public int hashCode() {
        return this.d;
    }
}
