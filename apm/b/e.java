package com.xunmeng.pinduoduo.apm.b;

import android.app.ApplicationExitInfo;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface e {
    Map<String, String> A(int i);

    void B(LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2);

    boolean C();

    com.xunmeng.pinduoduo.apm.crash.processexit.a D();

    void E(ApplicationExitInfo applicationExitInfo);

    com.xunmeng.pinduoduo.apm.common.b.f F();

    com.xunmeng.pinduoduo.apm.anr.cause.a G();

    com.xunmeng.pinduoduo.apm.anr.cause.a.b H();

    com.xunmeng.pinduoduo.apm.anr.cause.a.c I();

    com.xunmeng.pinduoduo.apm.anr.cause.a.d J();

    boolean K();

    void L(j.a aVar);

    boolean M();

    void N(boolean z, boolean z2);

    void O(Context context, Intent intent);

    void P(Service service);

    int a(int i);

    long b(int i);

    long c();

    long d();

    boolean e(ExceptionBean exceptionBean);

    boolean f();

    boolean g();

    boolean h();

    boolean i(String str);

    boolean j();

    boolean k();

    boolean l();

    boolean m();

    boolean n();

    boolean o();

    boolean p();

    boolean q();

    boolean r();

    void s();

    g t();

    void u(String str, boolean z);

    void v(int i, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2);

    String w();

    String x();

    String y();

    String z();
}
