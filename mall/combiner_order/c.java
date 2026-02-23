package com.xunmeng.pinduoduo.mall.combiner_order;

import android.support.v4.util.j$$ExternalSynthetic0;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f17474a;
    public String b;
    public long c;
    public String d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (j$$ExternalSynthetic0.m0(this.f17474a, cVar.f17474a) && j$$ExternalSynthetic0.m0(this.d, cVar.d) && j$$ExternalSynthetic0.m0(this.b, cVar.b) && this.c == cVar.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17474a, this.d, this.b, Long.valueOf(this.c)});
    }

    public c(String str, String str2, long j, String str3) {
        this.f17474a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public c() {
    }

    public String e() {
        return this.f17474a;
    }

    public String f() {
        return this.b;
    }

    public long g() {
        return this.c;
    }

    public String h() {
        return this.d;
    }
}
