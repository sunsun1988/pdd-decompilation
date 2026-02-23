package com.xunmeng.pinduoduo.app_default_home.a.f;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.a.b.d;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.p;
import com.xunmeng.pinduoduo.app_default_home.entity.g;
import com.xunmeng.pinduoduo.app_default_home.util.i;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7113a;
    private final WeakReference<DefaultHomeFragmentDouble> d;
    private final WeakReference<d> e;

    @Override // com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.a
    public void b(final com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f7113a, false, 20453).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "DefaultHomeNewRecListener#onNotify", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.app_default_home.a.f.b

            /* renamed from: a  reason: collision with root package name */
            private final a f7114a;
            private final com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7114a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7114a = this;
                this.b = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.b bVar) {
        int i;
        DefaultHomeFragmentDouble defaultHomeFragmentDouble = this.d.get();
        d dVar = this.e.get();
        if (defaultHomeFragmentDouble == null || dVar == null || bVar.b == null || !defaultHomeFragmentDouble.isAdded() || !defaultHomeFragmentDouble.isResumed() || !defaultHomeFragmentDouble.hasBecomeVisible() || !TextUtils.equals(bVar.c(), e.f2170a)) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (bVar.f2169a != null) {
            i.g(hashMap, bVar.f2169a);
        }
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            if (entry != null) {
                l.I(hashMap, entry.getKey(), Uri.encode(entry.getValue()));
            }
        }
        if (!bVar.e()) {
            int d = bVar.d();
            int N = defaultHomeFragmentDouble.N();
            if (N < 0 || (i = N + d) < 0) {
                return;
            }
            int u = l.u(dVar.a());
            g g = g.g(d);
            if (i + 1 < u) {
                defaultHomeFragmentDouble.i((i - dVar.b(i)) + 1, g, hashMap, 2);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000721b", "0");
            }
        } else if (com.xunmeng.pinduoduo.app_default_home.g.b().k(true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000721c", "0");
        } else {
            int i2 = -1;
            if (bVar.b != null && bVar.b.has("top_Type")) {
                i2 = com.xunmeng.pinduoduo.basekit.util.l.q(bVar.b, "top_Type");
            }
            int q = com.xunmeng.pinduoduo.basekit.util.l.q(bVar.f2169a, "req_action_type");
            if (i2 < 0) {
                defaultHomeFragmentDouble.t(true, true, q, false, hashMap);
            } else if (i2 != 0) {
                boolean m = com.xunmeng.pinduoduo.basekit.util.l.m(bVar.b, "force_top_list");
                if (com.xunmeng.pinduoduo.basekit.util.l.m(bVar.b, "scroll_to_subsidy_and_refresh")) {
                    com.xunmeng.pinduoduo.app_default_home.g.b().D(9);
                    if (((p) dVar).Q("billion_subsidy_entrance_dy") >= 0) {
                        defaultHomeFragmentDouble.f();
                        com.xunmeng.pinduoduo.app_default_home.g.b().F(12);
                        defaultHomeFragmentDouble.e("billion_subsidy_entrance_dy", null, false);
                        defaultHomeFragmentDouble.s("billion_subsidy_entrance_dy", ScreenUtil.dip2px(8.0f));
                        return;
                    }
                    defaultHomeFragmentDouble.r(false, true, 9, false);
                } else if (i.e(defaultHomeFragmentDouble.M()) < dVar.d() && !m) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000721v", "0");
                    defaultHomeFragmentDouble.g(hashMap);
                } else {
                    defaultHomeFragmentDouble.t(false, true, q, false, hashMap);
                }
            } else {
                defaultHomeFragmentDouble.t(true, true, q, false, hashMap);
            }
        }
    }

    public a(DefaultHomeFragmentDouble defaultHomeFragmentDouble, d dVar) {
        this.d = new WeakReference<>(defaultHomeFragmentDouble);
        this.e = new WeakReference<>(dVar);
    }
}
