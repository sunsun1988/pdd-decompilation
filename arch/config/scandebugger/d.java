package com.xunmeng.pinduoduo.arch.config.scandebugger;

import android.app.PddActivityThread;
import android.text.TextUtils;
import android.widget.Toast;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static volatile d j;
    private String o = null;

    /* renamed from: a  reason: collision with root package name */
    public static c f8275a = new i();
    private static final List<e> k = new ArrayList();
    private static final e l = new f(m.j().v(), f8275a.b("ab_scan_debugger_switch"), "ab");
    private static final e m = new h(m.j().u(), f8275a.b("config_scan_debugger_switch"), "配置");
    private static final e n = new j(m.j().w(), f8275a.b("monika_scan_debugger_switch"), "实验");

    public static d b() {
        if (j == null) {
            synchronized (d.class) {
                if (j == null) {
                    j = new d();
                    e();
                }
            }
        }
        return j;
    }

    public static void e() {
        List<e> list = k;
        list.add(m);
        list.add(l);
        list.add(n);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ((e) V.next()).a();
        }
    }

    private void p() {
        Iterator V = l.V(k);
        while (V.hasNext()) {
            ((e) V.next()).c();
        }
    }

    public void f(String str) {
        if (str != null && !l.R(str, this.o)) {
            p();
            this.o = str;
        }
    }

    public void h() {
        b g = f8275a.g();
        if (g != null && com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072qn\u0005\u0007%s", "0", g.c);
            String str = g.c;
            char c = 65535;
            int i = l.i(str);
            if (i != -1423878093) {
                if (i != -804450151) {
                    if (i == -85337091 && l.R(str, "experiment")) {
                        c = 2;
                    }
                } else if (l.R(str, "config_v2")) {
                    c = 0;
                }
            } else if (l.R(str, "abtest")) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072qI\u0005\u0007%s", "0", g.c);
                        return;
                    } else {
                        n.e(g);
                        return;
                    }
                }
                l.e(g);
                return;
            }
            m.e(g);
        }
    }

    public static void d(final String str) {
        ThreadPool.getInstance().uiTask(ThreadBiz.BS, "ScanDebugger#showToast", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.scandebugger.d.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(PddActivityThread.getApplication(), str, 0).show();
            }
        });
    }

    public void g(String str) {
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v() || TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pT\u0005\u0007%s", "0", str);
        a f = f8275a.f(str);
        String str2 = f.f8272a;
        char c = 65535;
        int i = l.i(str2);
        if (i != -1423878093) {
            if (i != -804450151) {
                if (i == -85337091 && l.R(str2, "experiment")) {
                    c = 2;
                }
            } else if (l.R(str2, "config_v2")) {
                c = 0;
            }
        } else if (l.R(str2, "abtest")) {
            c = 1;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072q9\u0005\u0007%s", "0", f.f8272a);
                    return;
                } else {
                    n.d(f);
                    return;
                }
            }
            l.d(f);
            return;
        }
        m.d(f);
    }

    public void i(String str, boolean z) {
        char c;
        int i = l.i(str);
        if (i != -1423878093) {
            if (i != -804450151) {
                if (i == -85337091 && l.R(str, "experiment")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "config_v2")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "abtest")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072qW\u0005\u0007%s", "0", str);
                    return;
                } else {
                    n.b(z);
                    return;
                }
            }
            l.b(z);
            return;
        }
        m.b(z);
    }

    public static void c(c cVar) {
        f8275a = cVar;
    }
}
