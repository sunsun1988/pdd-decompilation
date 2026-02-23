package com.xunmeng.pinduoduo.glide.e;

import android.content.Context;
import android.util.Pair;
import com.bumptech.glide.load.engine.executor.a;
import com.bumptech.glide.load.resource.c.m;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.glide.b.g;
import com.xunmeng.pinduoduo.glide.pdic.b;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements b, c {
    @Override // com.xunmeng.pinduoduo.glide.e.b
    public Map<String, String> g(Context context) {
        return new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean p(Context context, String str) {
        boolean z;
        try {
            aa.a(str);
            z = true;
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073y0\u0005\u0007%s\u0005\u0007%s", "0", str, th.toString());
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073yB\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
        return z;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public File v() {
        return new File("empty");
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean x(String str) {
        return g.a(str);
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean l(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public com.xunmeng.pinduoduo.glide.a.a m(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String s(String str) {
        return str;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String t(String str) {
        return str;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public m z(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public a.InterfaceC0103a A() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.c
    public b C() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public com.bumptech.glide.j.a d() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public com.xunmeng.pinduoduo.glide.d.a e() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean f() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public int h() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public int i() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String j() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String k() {
        return "dummy";
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    @Deprecated
    public Map<String, String> q() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String r() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public Pair<com.xunmeng.basiccomponent.cdn.f.a, String> w() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public void y() {
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public String B(String str, String str2) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean n(Context context, String str) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public void o(String str, b.a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.glide.e.b
    public boolean u(int i, String str, long j) {
        return false;
    }
}
