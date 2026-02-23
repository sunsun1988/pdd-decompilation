package com.xunmeng.pinduoduo.app_default_home.a.g;

import android.text.TextUtils;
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
public class e implements com.xunmeng.almighty.eventbus.a.a {
    private WeakReference<i> c;
    private WeakReference<com.xunmeng.pinduoduo.app_default_home.a.b.d> d;
    private g e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        boolean z;
        com.xunmeng.pinduoduo.app_default_home.entity.g g;
        i iVar = this.c.get();
        com.xunmeng.pinduoduo.app_default_home.a.b.d dVar = this.d.get();
        if (iVar != null && dVar != null) {
            PLog.logI("PddHome.RecUpdateUnImprListStrategy", "onNotify(), almighty listener entrance, before mOffset = " + iVar.L(), "0");
            com.xunmeng.pinduoduo.app_default_home.a.b.a.a(iVar, "Home Rec update unImpr onNotify");
            boolean isAdded = iVar.isAdded();
            String str = com.pushsdk.a.d;
            if (isAdded) {
                boolean z2 = false;
                if (!this.e.k(false)) {
                    try {
                        JSONObject jSONObject = new JSONObject(almightyEvent.b());
                        Map<String, String> n = com.xunmeng.pinduoduo.app_default_home.util.i.n(jSONObject.getJSONObject("param"));
                        int max = Math.max(jSONObject.optInt("buffer", 0), 2);
                        int i = -1;
                        JSONObject optJSONObject = jSONObject.optJSONObject("insert_param");
                        if (optJSONObject != null) {
                            str = optJSONObject.optString("trigger_feeds_id", com.pushsdk.a.d);
                            i = optJSONObject.optInt("idx", -1);
                            z = optJSONObject.optBoolean("unique", false);
                        } else {
                            z = false;
                        }
                        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, com.xunmeng.pinduoduo.app_default_home.a.b.a.b(i, dVar))) {
                            z2 = true;
                        }
                        if (z2) {
                            g = com.xunmeng.pinduoduo.app_default_home.entity.g.i(i + 1, z, max);
                        } else {
                            g = com.xunmeng.pinduoduo.app_default_home.entity.g.g(max);
                        }
                        int N = iVar.N();
                        int b = N - dVar.b(N);
                        if (N >= 0 && b >= 0) {
                            String c = dVar.c(N);
                            String c2 = dVar.c(N + max + 1);
                            com.xunmeng.pinduoduo.app_default_home.util.i.m(n, "max_feeds_id", c);
                            com.xunmeng.pinduoduo.app_default_home.util.i.m(n, "refresh_feeds_id", c2);
                            int i2 = b + max + 1;
                            PLog.logI("PddHome.RecUpdateUnImprListStrategy", "onNotify(), almighty listener end, after mOffset = " + i2, "0");
                            this.e.D(11);
                            iVar.i(i2, g, n, 2);
                            return;
                        }
                        PLog.logE("PddHome.RecUpdateUnImprListStrategy", "onNotify() maxImpOrVisiblePosition = " + N + ", maxImpOrVisibleGoodsPosition = " + b, "0");
                        return;
                    } catch (Exception e) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u0007217", "0");
                        com.xunmeng.pinduoduo.app_default_home.util.d.c(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "json parser error.", com.pushsdk.a.d + e);
                        return;
                    }
                }
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007216", "0");
        }
    }

    public e(i iVar, g gVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.c = new WeakReference<>(iVar);
        this.d = new WeakReference<>(dVar);
        this.e = gVar;
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "RecUpdateUnImprListListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.g.f

            /* renamed from: a  reason: collision with root package name */
            private final e f7118a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7118a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7118a = this;
                this.b = almightyEvent;
            }
        });
    }
}
