package com.xunmeng.pinduoduo.index.a.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.index.ui.s;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.almighty.eventbus.a.a {
    private WeakReference<com.xunmeng.pinduoduo.index.a.b.d> c;
    private com.xunmeng.pinduoduo.index.a.b.e d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        com.xunmeng.pinduoduo.index.a.b.d dVar = this.c.get();
        if (dVar == null) {
            return;
        }
        PLog.logI("PddHome.CommonRecRefreshPageListener", "onNotify(), entrance,  optName = " + this.d.d(), "0");
        com.xunmeng.pinduoduo.index.a.b.a.d(dVar, "Index, " + this.d.d() + ", Common Rec Refresh Page onNotify");
        if (dVar.isAdded() && !this.d.a() && almightyEvent != null) {
            HashMap<String, String> hashMap = null;
            try {
                hashMap = JSONFormatUtils.json2Map(new JSONObject(almightyEvent.b()).optJSONObject("params"));
            } catch (Exception e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073Lr", "0");
                s.a(204, "json parser error.", com.pushsdk.a.d + e);
            }
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            this.d.e(7);
            dVar.a(hashMap);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ls", "0");
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073KT", "0");
    }

    public c(com.xunmeng.pinduoduo.index.a.b.d dVar, com.xunmeng.pinduoduo.index.a.b.e eVar) {
        this.c = new WeakReference<>(dVar);
        this.d = eVar;
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "CommonRecRefreshPageListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.index.a.e.d

            /* renamed from: a  reason: collision with root package name */
            private final c f16660a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16660a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16660a = this;
                this.b = almightyEvent;
            }
        });
    }
}
