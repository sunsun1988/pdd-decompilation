package com.xunmeng.pinduoduo.mmkv;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private String f;
    private String g;
    private String h;
    private boolean i;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.i == hVar.i && q.a(this.f, hVar.f) && q.a(this.h, hVar.h);
    }

    public int hashCode() {
        return q.c(this.f, this.h, Boolean.valueOf(this.i));
    }

    public Map<String, String> e() {
        HashMap hashMap = new HashMap(4);
        if (!TextUtils.isEmpty(this.f)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "business_id", this.f);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "module_id", this.h);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_support_mutile", com.pushsdk.a.d + this.i);
        return hashMap;
    }

    public String toString() {
        return "MMKVModuleInfo{businessId='" + this.f + "', moduleName='" + this.h + "', isSupportMutile=" + this.i + '}';
    }

    public h(String str, String str2, String str3, boolean z) {
        this.g = null;
        this.f = str;
        this.g = str3;
        this.h = str2;
        this.i = z;
    }

    public h(String str, String str2, boolean z) {
        this.g = null;
        this.f = str;
        this.h = str2;
        this.i = z;
    }

    public h(String str, boolean z) {
        this.g = null;
        this.h = str;
        this.i = z;
    }

    public String a() {
        return this.f;
    }

    public String b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public boolean d() {
        return this.i;
    }
}
