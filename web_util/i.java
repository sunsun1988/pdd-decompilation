package com.xunmeng.pinduoduo.web_util;

import android.app.Activity;
import android.os.Looper;
import android.text.TextUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i {
    private static List<String> g = new ArrayList();
    private static Set<String> h = new CopyOnWriteArraySet();

    static {
        a();
        com.xunmeng.pinduoduo.apollo.a.l().w("web.fastjs_interceptor_type", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.web_util.i.1
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                i.a();
            }
        });
    }

    public static void e(String str) {
        final Activity b;
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.y("web_container.tools_enable", false)) || TextUtils.isEmpty(str) || (b = com.xunmeng.pinduoduo.aa.a.a().b()) == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bg\u0005\u0007%s", "0", str);
        final String str2 = "[Uno.LoadCompFailed] " + str;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ActivityToastUtil.showActivityToast(b, str2);
        } else {
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Uno).post("showLoadCompFailedToast", new Runnable(b, str2) { // from class: com.xunmeng.pinduoduo.web_util.j

                /* renamed from: a  reason: collision with root package name */
                private final Activity f26175a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    ActivityToastUtil.showActivityToast(this.f26175a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26175a = b;
                    this.b = str2;
                }
            });
        }
    }

    public static void a() {
        String[] k;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.fastjs_interceptor_type", "jpg,jpeg,png,gif,webp,css,js");
        if (!TextUtils.isEmpty(y)) {
            for (String str : com.xunmeng.pinduoduo.aop_defensor.l.k(y, ",")) {
                if (!TextUtils.isEmpty(str)) {
                    g.add(str.toLowerCase());
                }
            }
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int o = com.xunmeng.pinduoduo.aop_defensor.l.o(str, "?");
        if (o != -1) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, o);
        }
        int o2 = com.xunmeng.pinduoduo.aop_defensor.l.o(str, ".");
        if (o2 == -1) {
            return false;
        }
        return g.contains(com.xunmeng.pinduoduo.aop_defensor.i.a(str.toLowerCase(), o2 + 1));
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h.add(str);
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !h.contains(str);
    }
}
