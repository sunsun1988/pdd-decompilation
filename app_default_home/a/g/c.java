package com.xunmeng.pinduoduo.app_default_home.a.g;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        i iVar = this.c.get();
        if (iVar == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007218", "0");
        com.xunmeng.pinduoduo.app_default_home.a.b.a.a(iVar, "Home Rec refresh goodsList onNotify");
        if (iVar.isAdded() && !this.d.k(true) && almightyEvent != null) {
            try {
                Map<String, String> n = com.xunmeng.pinduoduo.app_default_home.util.i.n(new JSONObject(almightyEvent.b()).getJSONObject("param"));
                if (this.d.k(true)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000721y", "0");
                    return;
                }
                this.d.D(7);
                iVar.g(n);
                return;
            } catch (Exception e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000721x", "0");
                com.xunmeng.pinduoduo.app_default_home.util.d.c(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "json parser error.", com.pushsdk.a.d + e);
                return;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u0007219", "0");
    }

    public c(i iVar, g gVar) {
        this.c = new WeakReference<>(iVar);
        this.d = gVar;
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "RecRefreshGoodsListListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.g.d

            /* renamed from: a  reason: collision with root package name */
            private final c f7117a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7117a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7117a = this;
                this.b = almightyEvent;
            }
        });
    }
}
