package com.xunmeng.pinduoduo.qrcode.embed.encode;

import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b {
    private final int c;
    private final int d;

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.c != bVar.c || this.d != bVar.d) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.c * 32713) + this.d;
    }

    public String toString() {
        return this.c + LivePlayUrlEntity.PLUS_SIGN + this.d;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }
}
