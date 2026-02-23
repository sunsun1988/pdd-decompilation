package com.xunmeng.pinduoduo.sku_service.helper;

import android.app.Activity;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.router.Router;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21754a;
    public Activity b;
    public String c;
    public String d;
    public boolean e;
    public String f;
    public Object g;
    Map<String, String> h;
    Map<String, String> i;
    Map<String, String> j;
    public String k;
    public String l;
    Map<String, String> m;
    public ISkuManager.b n;
    public ISkuManager.a o;
    List<String> p;
    public String q;
    public String r;
    public long t;
    public long s = 1;
    public String u = com.pushsdk.a.d;
    public boolean v = true;
    public boolean w = true;
    public boolean x = true;
    public boolean y = true;
    public boolean z = false;
    public boolean A = false;
    public boolean B = false;
    int C = 0;
    public boolean D = false;

    public INewSkuHelper ac() {
        e c = d.c(new Object[0], this, f21754a, false, 13524);
        if (c.f1422a) {
            return (INewSkuHelper) c.b;
        }
        return ((INewSkuHelper) Router.build("new_sku_helper").getModuleService(INewSkuHelper.class)).init(this);
    }

    public a R(List<String> list, String str) {
        this.p = list;
        this.q = str;
        return this;
    }

    public a(Activity activity, String str, String str2) {
        this.b = activity;
        this.c = str;
        this.d = str2;
    }

    public a J(String str) {
        this.f = str;
        return this;
    }

    public a K(Map<String, String> map) {
        this.h = map;
        return this;
    }

    public a L(Map<String, String> map) {
        this.i = map;
        return this;
    }

    public a M(Map<String, String> map) {
        this.j = map;
        return this;
    }

    public a N(String str) {
        this.k = str;
        return this;
    }

    public a O(String str) {
        this.l = str;
        return this;
    }

    public a P(ISkuManager.b bVar) {
        this.n = bVar;
        return this;
    }

    public a Q(ISkuManager.a aVar) {
        this.o = aVar;
        return this;
    }

    public a S(String str) {
        this.r = str;
        return this;
    }

    public a T(long j) {
        this.s = j;
        return this;
    }

    public a U(long j) {
        this.t = j;
        return this;
    }

    public a V(String str) {
        this.u = str;
        return this;
    }

    public a W(boolean z) {
        this.v = z;
        return this;
    }

    public a X(boolean z) {
        this.w = z;
        return this;
    }

    public a Y(boolean z) {
        this.y = z;
        return this;
    }

    public a Z(boolean z) {
        this.e = z;
        return this;
    }

    public a aa(boolean z) {
        this.B = z;
        return this;
    }

    public a ab(boolean z) {
        this.D = z;
        return this;
    }

    public Map<String, String> E() {
        return this.h;
    }

    public Map<String, String> F() {
        return this.i;
    }

    public Map<String, String> G() {
        return this.j;
    }

    public Map<String, String> H() {
        return this.m;
    }

    public List<String> I() {
        return this.p;
    }
}
