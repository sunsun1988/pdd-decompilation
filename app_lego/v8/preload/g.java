package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g implements com.xunmeng.pinduoduo.lego.service.c {
    public boolean A;

    /* renamed from: a  reason: collision with root package name */
    public final String f7561a;
    public final String b;
    public final String c;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public int j;
    public final int k;
    public final long l;
    public final long m;
    public final String n;
    public String o;
    public String p;
    public boolean q;
    public int r;
    public long s;
    public boolean t;
    public boolean u;
    public boolean v;
    public String w;
    public final String x;
    public bs y;
    public final String z;

    public g(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, String str9, boolean z, String str10, String str11, String str12, boolean z2, boolean z3, boolean z4, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        this.f7561a = str;
        this.b = str2;
        this.c = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = i;
        this.k = i2;
        this.n = str9;
        this.u = z;
        this.x = str10;
        this.z = str12;
        this.A = z2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.l = elapsedRealtime;
        B(str11, z3, z4, dVar);
        this.m = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    private void B(String str, boolean z, boolean z2, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.y = new bs(com.xunmeng.pinduoduo.m2.core.at.n(str), this.z, this.A, z, z2, dVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.c
    public String d() {
        return this.f;
    }
}
