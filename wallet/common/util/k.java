package com.xunmeng.pinduoduo.wallet.common.util;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private final com.xunmeng.pinduoduo.util.page_time.a l;
    private boolean m = false;
    private int n = 1;
    private final WeakReference<com.aimi.android.common.interfaces.c> o;

    void i() {
        this.m = true;
        HashMap hashMap = new HashMap(1);
        String j = j("page_name");
        if (j != null) {
            this.l.e("pageName", j);
        }
        String j2 = j("page_sn");
        if (j2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_page", j2);
        }
        this.l.h(hashMap);
    }

    public static k a(BaseFragment<?> baseFragment) {
        return new k(baseFragment);
    }

    public void b() {
        k("start_init_view");
    }

    public void c() {
        k("end_init_view");
    }

    public void d() {
        k("start_request");
    }

    public void e() {
        k("end_request");
    }

    public void f() {
        k("start_render");
    }

    public void g(boolean z) {
        k("end_render");
        int i = this.n >> 1;
        this.n = i;
        if (!this.m) {
            if (z || i == 4) {
                i();
            }
        }
    }

    public void h() {
        this.l.f(SystemClock.elapsedRealtime());
    }

    String j(String str) {
        com.aimi.android.common.interfaces.c cVar;
        Map<String, String> pageContext;
        WeakReference<com.aimi.android.common.interfaces.c> weakReference = this.o;
        if (weakReference != null && (cVar = weakReference.get()) != null && (pageContext = cVar.getPageContext()) != null) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, str);
        }
        return null;
    }

    void k(String str) {
        this.l.b(str);
    }

    k(BaseFragment<?> baseFragment) {
        this.l = com.xunmeng.pinduoduo.util.page_time.g.e(baseFragment).a(10003);
        this.o = new WeakReference<>(baseFragment);
    }
}
