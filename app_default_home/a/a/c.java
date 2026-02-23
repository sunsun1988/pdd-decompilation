package com.xunmeng.pinduoduo.app_default_home.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.i;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.almighty.eventbus.a.a {
    private WeakReference<i> c;
    private g d;
    private WeakReference<com.xunmeng.pinduoduo.app_default_home.a.b.d> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        i iVar = this.c.get();
        com.xunmeng.pinduoduo.app_default_home.a.b.d dVar = this.e.get();
        if (iVar != null && dVar != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000720z", "0");
            com.xunmeng.pinduoduo.app_default_home.a.b.a.a(iVar, "Home ARec refresh goodsList onNotify");
            if (!iVar.isAdded()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000720A", "0");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(almightyEvent.b());
                Map<String, String> n = com.xunmeng.pinduoduo.app_default_home.util.i.n(jSONObject.getJSONObject("param"));
                com.xunmeng.pinduoduo.app_default_home.entity.f J = this.d.J();
                PLog.logI("PddHome.ARecRefreshGoodsListListener", "refreshStrategy = " + J, "0");
                if (J != null && J.c()) {
                    boolean optBoolean = jSONObject.optBoolean("goodClick", false);
                    boolean optBoolean2 = jSONObject.optBoolean("optClick", false);
                    boolean optBoolean3 = jSONObject.optBoolean("mallClick", false);
                    if (optBoolean || ((optBoolean2 && J.b()) || (optBoolean3 && J.a()))) {
                        if (this.d.k(true)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000720R", "0");
                            return;
                        }
                        int N = iVar.N();
                        if (N < 0) {
                            PLog.logE("PddHome.ARecRefreshGoodsListListener", "onNotify(), maxImpOrVisiblePosition  = " + N + "mOffset = " + iVar.L(), "0");
                            return;
                        }
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(n, "last_listId", iVar.E());
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(n, "max_feeds_id", dVar.c(N));
                        this.d.D(7);
                        iVar.i(0, com.xunmeng.pinduoduo.app_default_home.entity.g.f(), n, 2);
                    }
                }
            } catch (Exception e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000720B", "0");
                com.xunmeng.pinduoduo.app_default_home.util.d.c(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "json parser error.", com.pushsdk.a.d + e);
            }
        }
    }

    public c(i iVar, g gVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.c = new WeakReference<>(iVar);
        this.d = gVar;
        this.e = new WeakReference<>(dVar);
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "ARecRefreshGoodsListListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f7096a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7096a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7096a = this;
                this.b = almightyEvent;
            }
        });
    }
}
