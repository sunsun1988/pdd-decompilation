package com.xunmeng.pinduoduo.web.d.a;

import mecox.webkit.CookieManager;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends b {
    private CookieManager j;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static d f25953a = new d();
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public void b(boolean z) {
        this.j.setAcceptCookie(z);
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public void c(String str, String str2) {
        this.j.setCookie(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public String d(String str) {
        return this.j.getCookie(str);
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public void e() {
        this.j.flush();
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public void f() {
        this.j.removeAllCookie();
    }

    @Override // com.xunmeng.pinduoduo.web.d.a.b
    public void g() {
        this.j.removeSessionCookie();
    }

    private d() {
        this.j = CookieManager.getInstance();
    }

    public static d a() {
        return a.f25953a;
    }
}
