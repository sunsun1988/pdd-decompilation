package com.xunmeng.pinduoduo.lego.v8.utils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j implements d {
    private final String l;
    private final String m;
    private String n = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.dd(k(), str, j(str2));
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.dd(k(), str, j(str2), th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.dd(k(), str, j(str2), objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ee(k(), str, j(str2));
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ee(k(), str, j(str2), th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ee(k(), str, j(str2), objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ii(k(), str, j(str2));
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ii(k(), str, j(str2), th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ii(k(), str, j(str2), objArr);
    }

    public String j(String str) {
        return this.m + str;
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ww(k(), str, j(str2));
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ww(k(), str, j(str2), th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.d.f16751a.ww(k(), str, j(str2), objArr);
    }

    public j(String str) {
        this.l = str;
        this.m = "[" + str + "], ";
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public void g(String str) {
        this.n = str;
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void sendMessage(String str) {
        com.xunmeng.pinduoduo.lego.log.a.m(this, str);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public String h() {
        return this.l;
    }

    public String k() {
        return this.n;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public void b(String str, int i, String str2, Throwable th) {
        e.b(this, str, i, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void dd(String str, String str2, String str3, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.a.l(this, str, str2, str3, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void dd(String str, String str2, String str3, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.a.k(this, str, str2, str3, objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ee(String str, String str2, String str3, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.a.c(this, str, str2, str3, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ee(String str, String str2, String str3, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.a.b(this, str, str2, str3, objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public void f(String str, int i, String str2, Object... objArr) {
        e.d(this, str, i, str2, objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ii(String str, String str2, String str3, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.a.i(this, str, str2, str3, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ii(String str, String str2, String str3, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.a.h(this, str, str2, str3, objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ww(String str, String str2, String str3, Throwable th) {
        com.xunmeng.pinduoduo.lego.log.a.f(this, str, str2, str3, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ww(String str, String str2, String str3, Object... objArr) {
        com.xunmeng.pinduoduo.lego.log.a.e(this, str, str2, str3, objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public void a(String str, int i, String str2) {
        e.a(this, str, i, str2);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.d
    public void c(String str, int i, String str2) {
        e.c(this, str, i, str2);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void dd(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.j(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ee(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.a(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ii(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.g(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ww(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.d(this, str, str2, str3);
    }
}
