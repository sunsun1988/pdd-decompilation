package com.xunmeng.pinduoduo.personal_center.util;

import android.content.Context;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private static g n;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<Integer, View> f19206a;
    public com.xunmeng.pinduoduo.personal_center.entity.g b;
    public com.xunmeng.pinduoduo.personal_center.entity.j c;
    public int e;
    public android.support.v4.util.m<String, String> d = new android.support.v4.util.m<>();
    public final int[] f = {R.layout.pdd_res_0x7f0c03d3, R.layout.pdd_res_0x7f0c03d4, R.layout.pdd_res_0x7f0c03d5, R.layout.pdd_res_0x7f0c03d6, R.layout.pdd_res_0x7f0c03d7, R.layout.pdd_res_0x7f0c03d8, R.layout.pdd_res_0x7f0c03d9, R.layout.pdd_res_0x7f0c03da, R.layout.pdd_res_0x7f0c03db, R.layout.pdd_res_0x7f0c03dc};
    public boolean g = AbTest.isTrue("ab_personal_not_preload_xml_6920", false);

    public static g h() {
        if (n == null) {
            n = new g();
        }
        return n;
    }

    private static void p(View view, Context context) throws NoSuchFieldException, IllegalAccessException, NullPointerException {
        Field declaredField = View.class.getDeclaredField("mContext");
        declaredField.setAccessible(true);
        declaredField.set(view, context);
    }

    public void i() {
        ConcurrentHashMap<Integer, View> concurrentHashMap = this.f19206a;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            if (e.t()) {
                this.f19206a = null;
            }
        }
        this.d.clear();
    }

    public void j(final Context context) {
        this.f19206a = new ConcurrentHashMap<>();
        final LayoutInflater from = LayoutInflater.from(context);
        if (!this.g) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "LayoutInflaterProxy#asyncLoadView1", new j(new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.util.g.1
                @Override // java.lang.Runnable
                public void run() {
                    View inflate;
                    if (g.this.f19206a == null) {
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        inflate = from.inflate(R.layout.pdd_res_0x7f0c03c8, (ViewGroup) new FrameLayout(context), false);
                    } catch (Exception e) {
                        Logger.logI("Personal.AsyncLayoutInflater", "asyncLoadView2 exception: " + e, "0");
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "message", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        m.a(40001, "asyncLoadView1 error", hashMap);
                    }
                    if (g.this.f19206a == null) {
                        return;
                    }
                    g.this.f19206a.put(Integer.valueOf((int) R.layout.pdd_res_0x7f0c03c8), inflate);
                    ProductListView productListView = new ProductListView(context);
                    productListView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View inflate2 = from.inflate(R.layout.pdd_res_0x7f0c03eb, (ViewGroup) productListView, false);
                    if (g.this.f19206a == null) {
                        return;
                    }
                    g.this.f19206a.put(Integer.valueOf((int) R.layout.pdd_res_0x7f0c03eb), inflate2);
                    View inflate3 = from.inflate(R.layout.pdd_res_0x7f0c03e7, (ViewGroup) productListView, false);
                    if (g.this.f19206a == null) {
                        return;
                    }
                    g.this.f19206a.put(Integer.valueOf((int) R.layout.pdd_res_0x7f0c03e7), inflate3);
                    int[] iArr = g.this.f;
                    int length = iArr.length;
                    for (int i = 0; i < length; i++) {
                        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
                        View inflate4 = from.inflate(R.layout.pdd_res_0x7f0c03d2, (ViewGroup) productListView, false);
                        if (g.this.f19206a == null) {
                            return;
                        }
                        g.this.f19206a.put(Integer.valueOf(b), inflate4);
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    Logger.logI("Personal.AsyncLayoutInflater", "asyncLoadView cost: " + currentTimeMillis2, "0");
                }
            }));
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "LayoutInflaterProxy#asyncLoadView2", new j(new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.util.g.2
            @Override // java.lang.Runnable
            public void run() {
                ProductListView productListView;
                View inflate;
                if (g.this.f19206a == null) {
                    return;
                }
                if (!g.this.g) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        productListView = new ProductListView(context);
                        productListView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                        inflate = from.inflate(R.layout.pdd_res_0x7f0c03e2, (ViewGroup) productListView, false);
                    } catch (Exception e) {
                        Logger.logI("Personal.AsyncLayoutInflater", "asyncLoadView2 exception: " + e, "0");
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "message", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        m.a(40001, "asyncLoadView2 error", hashMap);
                    }
                    if (g.this.f19206a == null) {
                        return;
                    }
                    g.this.f19206a.put(Integer.valueOf((int) R.layout.pdd_res_0x7f0c03e2), inflate);
                    View inflate2 = from.inflate(R.layout.pdd_res_0x7f0c03ee, (ViewGroup) productListView, false);
                    if (g.this.f19206a == null) {
                        return;
                    }
                    g.this.f19206a.put(Integer.valueOf((int) R.layout.pdd_res_0x7f0c03ee), inflate2);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    Logger.logI("Personal.AsyncLayoutInflater", "asyncLoadView1 cost: " + currentTimeMillis2, "0");
                }
                if (g.this.b == null && com.xunmeng.pinduoduo.aop_defensor.p.g(a.l()) && com.aimi.android.common.auth.b.K() && !com.aimi.android.common.auth.b.S()) {
                    g.this.b = l.j();
                }
                if (g.this.c == null && a.p() && com.aimi.android.common.auth.b.K() && !com.aimi.android.common.auth.b.S()) {
                    g.this.c = l.m();
                }
            }
        }));
    }

    public com.xunmeng.pinduoduo.personal_center.entity.g k() {
        com.xunmeng.pinduoduo.personal_center.entity.g gVar = this.b;
        if (gVar != null) {
            gVar.f = true;
        }
        this.b = null;
        return gVar;
    }

    public com.xunmeng.pinduoduo.personal_center.entity.j l() {
        com.xunmeng.pinduoduo.personal_center.entity.j jVar = this.c;
        this.c = null;
        return jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m(int r9, android.view.ViewGroup r10, boolean r11) {
        /*
            r8 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.view.View> r0 = r8.f19206a
            if (r0 == 0) goto L2f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.g(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r1 = 2131493842(0x7f0c03d2, float:1.8611176E38)
            if (r9 != r1) goto L30
            r1 = 0
            r2 = r9
        L15:
            int[] r3 = r8.f
            int r4 = r3.length
            if (r1 >= r4) goto L31
            if (r0 != 0) goto L31
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.b(r3, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.view.View> r0 = r8.f19206a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.g(r0, r3)
            android.view.View r0 = (android.view.View) r0
            int r1 = r1 + 1
            goto L15
        L2f:
            r0 = 0
        L30:
            r2 = r9
        L31:
            java.lang.String r1 = ""
            if (r0 != 0) goto L64
            long r2 = java.lang.System.currentTimeMillis()
            android.content.Context r0 = r10.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = r0.inflate(r9, r10, r11)
            android.support.v4.util.m<java.lang.String, java.lang.String> r10 = r8.d
            java.lang.String r9 = r8.q(r9)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            r11.append(r4)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            r10.put(r9, r11)
            goto L108
        L64:
            int r3 = r8.e
            int r3 = r3 + 1
            r8.e = r3
            android.support.v4.util.m<java.lang.String, java.lang.String> r3 = r8.d
            java.lang.String r4 = r8.q(r9)
            java.lang.String r5 = "0"
            r3.put(r4, r5)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "inflate hit AsyncLayoutInflater cache: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "Personal.AsyncLayoutInflater"
            com.xunmeng.core.log.Logger.logI(r4, r3, r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.view.View> r3 = r8.f19206a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.remove(r2)
            java.lang.Boolean r2 = com.xunmeng.pinduoduo.personal_center.util.a.m()
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.p.g(r2)
            if (r2 == 0) goto L108
            android.content.Context r2 = r10.getContext()     // Catch: java.lang.Exception -> La6
            o(r0, r2)     // Catch: java.lang.Exception -> La6
            goto L108
        La6:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "adjustContainerContext exception "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.xunmeng.core.log.Logger.logW(r4, r2, r5)
            long r2 = java.lang.System.currentTimeMillis()
            android.content.Context r4 = r10.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            android.view.View r10 = r4.inflate(r9, r10, r11)
            android.support.v4.util.m<java.lang.String, java.lang.String> r11 = r8.d
            java.lang.String r4 = r8.q(r9)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r2
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r11.put(r4, r1)
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.l.s(r0)
            java.lang.String r1 = "message"
            com.xunmeng.pinduoduo.aop_defensor.l.K(r11, r1, r0)
            java.lang.String r9 = r8.q(r9)
            java.lang.String r0 = "name"
            com.xunmeng.pinduoduo.aop_defensor.l.K(r11, r0, r9)
            r9 = 40001(0x9c41, float:5.6053E-41)
            java.lang.String r0 = "adjustContainerContext error"
            com.xunmeng.pinduoduo.personal_center.util.m.a(r9, r0, r11)
            r0 = r10
        L108:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.personal_center.util.g.m(int, android.view.ViewGroup, boolean):android.view.View");
    }

    private g() {
    }

    private static void o(View view, Context context) throws NoSuchFieldException, IllegalAccessException, NullPointerException {
        p(view, context);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                o(viewGroup.getChildAt(i), context);
            }
        }
    }

    private String q(int i) {
        if (i == R.layout.pdd_res_0x7f0c03c8) {
            return "fragment_personal";
        }
        if (i == R.layout.pdd_res_0x7f0c03e2) {
            return "item_header_month_card";
        }
        if (i == R.layout.pdd_res_0x7f0c03eb) {
            return "item_personal_order_info";
        }
        if (i == R.layout.pdd_res_0x7f0c03ef) {
            return "item_personal_wallet_banner";
        }
        if (i == R.layout.pdd_res_0x7f0c03ee) {
            return "item_personal_user_info_v2";
        }
        if (i == R.layout.pdd_res_0x7f0c03e7) {
            return "item_icon_list";
        }
        if (i == R.layout.pdd_res_0x7f0c03d2) {
            return "item_order_static_item";
        }
        return com.pushsdk.a.d;
    }
}
