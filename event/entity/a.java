package com.xunmeng.pinduoduo.event.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public String f14646a;
    public String b;
    public int c;
    public String d;
    public long e;
    private int l;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (!TextUtils.isEmpty(this.f14646a) && !TextUtils.isEmpty(aVar.f14646a)) {
                return l.R(this.f14646a, aVar.f14646a);
            }
        }
        return false;
    }

    public int hashCode() {
        return l.i(this.f14646a);
    }

    public String toString() {
        return "EventReport{logId='" + this.f14646a + "', url='" + this.b + "', priority=" + this.c + ", eventString='" + this.d + "', time=" + this.e + ", importance=" + this.l + '}';
    }

    public a(String str, String str2, int i, String str3, long j, int i2) {
        this.f14646a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = j;
        this.l = i2;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public String f() {
        return this.f14646a;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public String g() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public int h() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public String i() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public long j() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.event.entity.c
    public int k() {
        return this.l;
    }
}
