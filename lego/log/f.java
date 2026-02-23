package com.xunmeng.pinduoduo.lego.log;

import com.tencent.mars.xlog.PLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements ILegoLog {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final f f16752a = new f();
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2) {
        PLog.logD(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2, Object... objArr) {
        PLog.logD(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2) {
        PLog.logE(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2, Object... objArr) {
        PLog.logE(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2) {
        PLog.logI(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2, Object... objArr) {
        PLog.logI(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2) {
        PLog.logW(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2, Object... objArr) {
        PLog.logW(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void sendMessage(String str) {
        com.xunmeng.pinduoduo.lego.log.a.m(this, str);
    }

    private f() {
    }

    public static f a() {
        return a.f16752a;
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

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void d(String str, String str2, Throwable th) {
        PLog.d(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void dd(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.j(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void e(String str, String str2, Throwable th) {
        PLog.e(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ee(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.a(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void i(String str, String str2, Throwable th) {
        PLog.i(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ii(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.g(this, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void w(String str, String str2, Throwable th) {
        PLog.w(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.lego.log.ILegoLog
    public void ww(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.lego.log.a.d(this, str, str2, str3);
    }
}
