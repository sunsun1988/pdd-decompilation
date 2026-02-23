package com.xunmeng.pinduoduo.location_api;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private int C;
    private boolean D;
    private boolean E;
    private long F;
    private double G;
    private boolean H;
    private boolean I;
    private long J;
    private boolean K;
    private long L;
    private long M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private boolean U;

    /* renamed from: a  reason: collision with root package name */
    private boolean f16988a;
    private int b;
    protected Map<String, Object> c = new HashMap();

    public c(boolean z, int i, int i2, boolean z2, boolean z3, long j, double d, boolean z4, boolean z5, long j2, boolean z6, long j3, long j4, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z7) {
        this.I = false;
        this.J = 0L;
        this.K = false;
        this.L = -1L;
        this.M = -1L;
        this.f16988a = z;
        this.b = i;
        this.C = i2;
        this.D = z2;
        this.E = z3;
        this.F = j;
        this.G = d;
        this.H = z4;
        this.I = z5;
        this.J = j2;
        this.K = z6;
        this.L = j3;
        this.M = j4;
        this.N = str;
        this.O = str2;
        this.P = str3;
        this.Q = str4;
        this.R = str5;
        this.S = str6;
        this.T = str7;
        this.U = z7;
    }

    public Map<String, String> B() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "perDenyIntercept", String.valueOf(i()));
        l.I(linkedHashMap, "perForbidMode", String.valueOf(k()));
        l.I(linkedHashMap, "serDenyMode", String.valueOf(h()));
        l.I(linkedHashMap, "locationRequired", String.valueOf(j()));
        l.I(linkedHashMap, "autoRequestAuth", String.valueOf(l()));
        l.I(linkedHashMap, "locationTimeout", String.valueOf(m()));
        l.I(linkedHashMap, "accuracy", String.valueOf(n()));
        l.I(linkedHashMap, "isNative", String.valueOf(g()));
        l.I(linkedHashMap, "isForceRequestSystem", String.valueOf(o()));
        l.I(linkedHashMap, "validityPeriod", String.valueOf(p()));
        l.I(linkedHashMap, "isForbidUseFallback", String.valueOf(q()));
        l.I(linkedHashMap, "netLocationDelay", String.valueOf(r()));
        l.I(linkedHashMap, "apiTimeout", String.valueOf(s()));
        return linkedHashMap;
    }

    public Object d(String str) {
        return l.h(this.c, str);
    }

    public c e(Map<String, Object> map) {
        this.c = map;
        return this;
    }

    public boolean A() {
        return this.U;
    }

    public Map<String, Object> f() {
        return this.c;
    }

    public boolean g() {
        return this.H;
    }

    public int h() {
        return this.C;
    }

    public boolean i() {
        return this.f16988a;
    }

    public boolean j() {
        return this.D;
    }

    public int k() {
        return this.b;
    }

    public boolean l() {
        return this.E;
    }

    public long m() {
        return this.F;
    }

    public double n() {
        return this.G;
    }

    public boolean o() {
        return this.I;
    }

    public long p() {
        return this.J;
    }

    public boolean q() {
        return this.K;
    }

    public long r() {
        return this.L;
    }

    public long s() {
        return this.M;
    }

    public String t() {
        return this.N;
    }

    public String u() {
        return this.O;
    }

    public String v() {
        return this.P;
    }

    public String w() {
        return this.Q;
    }

    public String x() {
        return this.R;
    }

    public String y() {
        return this.S;
    }

    public String z() {
        return this.T;
    }
}
