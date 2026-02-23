package com.xunmeng.pinduoduo.lego.log;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILegoLog {
    void d(String str, String str2);

    void d(String str, String str2, Throwable th);

    void d(String str, String str2, Object... objArr);

    void dd(String str, String str2, String str3);

    void dd(String str, String str2, String str3, Throwable th);

    void dd(String str, String str2, String str3, Object... objArr);

    void e(String str, String str2);

    void e(String str, String str2, Throwable th);

    void e(String str, String str2, Object... objArr);

    void ee(String str, String str2, String str3);

    void ee(String str, String str2, String str3, Throwable th);

    void ee(String str, String str2, String str3, Object... objArr);

    void i(String str, String str2);

    void i(String str, String str2, Throwable th);

    void i(String str, String str2, Object... objArr);

    void ii(String str, String str2, String str3);

    void ii(String str, String str2, String str3, Throwable th);

    void ii(String str, String str2, String str3, Object... objArr);

    void sendMessage(String str);

    void w(String str, String str2);

    void w(String str, String str2, Throwable th);

    void w(String str, String str2, Object... objArr);

    void ww(String str, String str2, String str3);

    void ww(String str, String str2, String str3, Throwable th);

    void ww(String str, String str2, String str3, Object... objArr);
}
