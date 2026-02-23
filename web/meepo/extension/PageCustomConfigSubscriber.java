package com.xunmeng.pinduoduo.web.meepo.extension;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.modules.AMUIControl;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PageCustomConfigSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnPageStartedEvent, OnResumeEvent, OnViewCreatedEvent {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$onPageStarted$0$PageCustomConfigSubscriber(int i, JSONObject jSONObject) {
        String jSONObject2;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i);
        if (jSONObject == null) {
            jSONObject2 = com.pushsdk.a.d;
        } else {
            jSONObject2 = jSONObject.toString();
        }
        objArr[1] = jSONObject2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ws\u0005\u0007%d\u0005\u0007%s", "0", objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onViewCreated$1$PageCustomConfigSubscriber() {
        if (this.page.l() != null && this.page.l().isAdded()) {
            this.page.u().r().l();
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.page.u().u();
        if (u != null) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "LoadingFlag");
            if (h instanceof Runnable) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075VI", "0");
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) h);
            }
            Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "NavBarFlag");
            if (h2 instanceof Runnable) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075VJ", "0");
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) h2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent
    public void onPageStarted(String str, Bitmap bitmap) {
        if (!com.xunmeng.pinduoduo.web.j.e.h()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075Ut", "0");
        } else if (!com.xunmeng.pinduoduo.web_util.q.b(this.page)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075V2", "0");
        } else {
            Object g = this.page.t().i().g("JSUIControl");
            if (!(g instanceof AMUIControl)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075V3", "0");
                return;
            }
            com.xunmeng.pinduoduo.meepo.core.base.b u = this.page.u().u();
            if (u == null) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075V4", "0");
                return;
            }
            JSONObject j = u.j();
            if (j == null) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075Vb", "0");
                return;
            }
            ((AMUIControl) g).setRollingAlpha(j, j.f26023a);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vc\u0005\u0007%s", "0", this.page.o());
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent
    public void onResume() {
        int c;
        if (!com.xunmeng.pinduoduo.web.j.e.h()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075Ut", "0");
            return;
        }
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.page.u().u();
        if (u == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075Wm", "0");
        } else if (!TextUtils.isEmpty(u.n()) && (c = com.xunmeng.pinduoduo.x.a.c(u.n(), Integer.MAX_VALUE)) != Integer.MAX_VALUE) {
            this.page.u().h(c);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent
    public void onViewCreated(View view, Bundle bundle) {
        if (!com.xunmeng.pinduoduo.web.j.e.h()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075Ut", "0");
        } else if (!com.xunmeng.pinduoduo.web_util.q.b(this.page)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075V2", "0");
        } else {
            com.xunmeng.pinduoduo.meepo.core.base.b u = this.page.u().u();
            if (u != null && u.m() > 0) {
                this.page.u().r().k();
                Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.k

                    /* renamed from: a  reason: collision with root package name */
                    private final PageCustomConfigSubscriber f26024a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f26024a.lambda$onViewCreated$1$PageCustomConfigSubscriber();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26024a = this;
                    }
                };
                com.xunmeng.pinduoduo.aop_defensor.l.I(u.r(), "NavBarFlag", runnable);
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("PageCustomConfigSubscriber#onViewCreated", runnable, u.m());
                return;
            }
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075Wm", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
