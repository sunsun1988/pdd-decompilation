package com.xunmeng.pinduoduo.arch.vita.memory_cache;

import android.support.v4.util.j$$ExternalSynthetic0;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private final String c;
    private final String d;
    private final String e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return j$$ExternalSynthetic0.m0(this.c, bVar.c) && j$$ExternalSynthetic0.m0(this.d, bVar.d) && j$$ExternalSynthetic0.m0(this.e, bVar.e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.d, this.e});
    }

    public String toString() {
        return "CacheMetaInfo{compId='" + this.c + "', compVersion='" + this.d + "', relativePath='" + this.e + "'}";
    }

    public b(String str, String str2, String str3) {
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }
}
