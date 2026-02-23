package com.xunmeng.pinduoduo.review.entity;

import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public String f19777a;
    public String b;
    public int c = 1;
    private final List<SkuEntity> h = new LinkedList();
    private final List<e> i = new LinkedList();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.f19777a;
        if (str == null ? eVar.f19777a != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, eVar.f19777a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = eVar.b;
        if (str2 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str3);
        }
        return str3 == null;
    }

    public void d(SkuEntity skuEntity) {
        if (skuEntity == null) {
            return;
        }
        this.h.add(skuEntity);
        this.c = 1;
    }

    public void e(e eVar) {
        if (eVar != null) {
            this.i.add(eVar);
        }
    }

    public int hashCode() {
        int i;
        String str = this.f19777a;
        int i2 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        }
        return i3 + i2;
    }

    public e(String str, String str2) {
        this.f19777a = str;
        this.b = str2;
    }

    public List<e> f() {
        return this.i;
    }

    public List<SkuEntity> g() {
        return this.h;
    }
}
