package com.xunmeng.pinduoduo.market_ad_common.scheduler;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    private static volatile k h = null;
    private static String i = "MRS.ResourceScheduler";
    private String j = "template";
    private String k = "ctrl_fields";

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar) {
        c(iVar, null, false);
    }

    public static k a() {
        if (h == null) {
            synchronized (k.class) {
                if (h == null) {
                    h = new k();
                }
            }
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar) {
        Logger.logI(i, "\u0005\u00073XY", "0");
        com.xunmeng.pinduoduo.market_ad_common.scheduler.c.a.a().b(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void g(int i2) {
        if (i2 < 0) {
            return;
        }
        try {
            n(new com.xunmeng.pinduoduo.market_ad_common.tracker.i(i2));
        } catch (Exception e) {
            Logger.e(i, e);
        }
    }

    private void n(final com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar) {
        String str = i;
        Logger.logI(str, " impr and request  " + iVar, "0");
        m(iVar);
        long b = (long) com.xunmeng.pinduoduo.market_ad_common.util.b.b("ab_mrs_request_delay_6720", 0);
        if (b > 0) {
            String str2 = i;
            Logger.logI(str2, "dr " + b, "0");
            iVar.e = b;
            iVar.d = System.currentTimeMillis();
            ThreadPool.getInstance().delayTask(ThreadBiz.CS, "ResourceScheduler#imprAndRequest", new Runnable(this, iVar) { // from class: com.xunmeng.pinduoduo.market_ad_common.scheduler.m

                /* renamed from: a  reason: collision with root package name */
                private final k f18065a;
                private final com.xunmeng.pinduoduo.market_ad_common.tracker.i b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18065a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18065a = this;
                    this.b = iVar;
                }
            }, b);
        } else {
            c(iVar, null, false);
        }
        o(iVar);
    }

    private void o(com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar) {
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.d("ab_mrs_enable_blinken_api_6790", true)) {
            com.xunmeng.pinduoduo.market_ad_common.network.b.a(iVar.f18073a);
        }
    }

    private void p(JSONObject jSONObject, final com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar, boolean z) {
        if (jSONObject == null) {
            return;
        }
        boolean z2 = true;
        iVar.b = true;
        if (iVar.f18073a == 101) {
            Logger.logI(i, "\u0005\u00073XF", "0");
        } else if (z) {
            Logger.logI(i, "\u0005\u00073XG", "0");
        } else {
            z2 = false;
        }
        if (z2 && q(jSONObject)) {
            if (jSONObject.optJSONObject("a_resource") != null) {
                Logger.logI(i, "\u0005\u00073XX", "0");
                com.xunmeng.pinduoduo.market_ad_common.scheduler.c.a.a().b(iVar);
                return;
            }
            ThreadPool.getInstance().delayTask(ThreadBiz.CS, "ResourceScheduler#requestScene", new Runnable(iVar) { // from class: com.xunmeng.pinduoduo.market_ad_common.scheduler.n

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.market_ad_common.tracker.i f18066a;

                @Override // java.lang.Runnable
                public void run() {
                    k.e(this.f18066a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18066a = iVar;
                }
            }, com.xunmeng.pinduoduo.market_ad_common.util.b.e("ab_mrs_b_request_scene_delay_6830", 500L));
        }
    }

    private boolean q(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("a_resource");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("b_resource");
        if (optJSONObject == null && optJSONObject2 == null) {
            return false;
        }
        if (optJSONObject != null) {
            if (optJSONObject.optJSONObject(this.j) == null || optJSONObject.optJSONObject(this.k) == null) {
                return false;
            }
            return true;
        } else if (optJSONObject2 == null || optJSONObject2.optJSONObject(this.j) == null || optJSONObject2.optJSONObject(this.k) == null) {
            return false;
        } else {
            return true;
        }
    }

    public void b(String str) {
        String str2 = i;
        Logger.logI(str2, "oar" + str, "0");
        final int a2 = j.a(str);
        com.xunmeng.pinduoduo.market_ad_common.util.e.b(new Runnable(this, a2) { // from class: com.xunmeng.pinduoduo.market_ad_common.scheduler.l

            /* renamed from: a  reason: collision with root package name */
            private final k f18064a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                this.f18064a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18064a = this;
                this.b = a2;
            }
        }, "ResourceSchedule#onActionReceive");
    }

    public void c(com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar, JSONObject jSONObject, boolean z) {
        com.xunmeng.pinduoduo.market_ad_common.network.e eVar = new com.xunmeng.pinduoduo.market_ad_common.network.e(iVar, "/api/mccarthy/msg/query", jSONObject);
        if (!eVar.b()) {
            return;
        }
        d(eVar, iVar, z);
    }

    public void d(com.xunmeng.pinduoduo.market_ad_common.network.e eVar, com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar, boolean z) {
        Logger.logI(i, "drwo", "0");
        FutureTask futureTask = new FutureTask(eVar);
        com.xunmeng.pinduoduo.market_ad_common.util.e.b(futureTask, "ResourceSchedule#requestWhenOccasion");
        try {
            iVar.z();
            p((JSONObject) futureTask.get(5L, TimeUnit.SECONDS), iVar, z);
        } catch (Exception e) {
            Logger.e(i, e);
        }
    }

    private k() {
    }

    private void m(com.xunmeng.pinduoduo.market_ad_common.tracker.i iVar) {
        com.xunmeng.pinduoduo.market_ad_common.scheduler.c.a.a().b(iVar);
    }
}
