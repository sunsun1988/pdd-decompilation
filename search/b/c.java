package com.xunmeng.pinduoduo.search.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private int k;
    private int l;
    private String m;
    private String n;
    private long o;
    private String p;

    public void a() {
        this.k = 0;
        this.l = 0;
        this.m = com.pushsdk.a.d;
        this.n = com.pushsdk.a.d;
        this.p = com.pushsdk.a.d;
        this.o = 0L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.o == cVar.o && this.k == cVar.k && this.l == cVar.l && TextUtils.equals(this.m, cVar.m) && TextUtils.equals(this.n, cVar.n);
    }

    public int c() {
        if (this.o <= 0) {
            return 0;
        }
        int i = this.k;
        if (i == 1 && this.l == 0) {
            return 16;
        }
        if (i == 2) {
            return 32;
        }
        if (i != 0 || this.l != 1) {
            return 0;
        }
        return 1;
    }

    public String h() {
        return StringUtil.opt(this.m, com.pushsdk.a.d);
    }

    public int hashCode() {
        int i;
        int i2 = ((((((int) this.o) * 31) + this.k) * 31) + this.l) * 31;
        String str = this.m;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = l.i(str);
        }
        int i4 = (i2 + i) * 31;
        String str2 = this.n;
        if (str2 != null) {
            i3 = l.i(str2);
        }
        return i4 + i3;
    }

    public String i() {
        String str = this.p;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String j() {
        return StringUtil.opt(this.n, com.pushsdk.a.d);
    }

    public c() {
        a();
    }

    public void b(SearchResponse searchResponse, String str) {
        this.k = searchResponse.getQc_level();
        this.l = searchResponse.getQ_opt();
        this.m = searchResponse.getQc();
        this.n = str;
        this.o = searchResponse.getTotal();
        this.p = searchResponse.getQc2();
    }

    public int d() {
        int c = c();
        if (c == 16) {
            return 0;
        }
        if (c == 32) {
            return 1;
        }
        return 2;
    }

    public boolean e() {
        if (c() != 0) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.k;
    }

    public int g() {
        return this.l;
    }
}
