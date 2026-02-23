package com.xunmeng.pinduoduo.app_default_home.a.d.b.a;

import android.text.TextUtils;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.p;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.util.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.almighty.eventbus.a.a {
    public static com.android.efix.a b;
    private DefaultHomeFragmentDouble f;
    private p g;

    public void c() {
        if (d.c(new Object[0], this, b, false, 20450).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.a.d.a.a().c("common_back", this);
    }

    public void d() {
        if (d.c(new Object[0], this, b, false, 20460).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.a.d.a.a().d(this);
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(AlmightyEvent almightyEvent) {
        DefaultHomeFragmentDouble defaultHomeFragmentDouble;
        int optInt;
        if (!d.c(new Object[]{almightyEvent}, this, b, false, 20452).f1422a && (defaultHomeFragmentDouble = this.f) != null && this.g != null) {
            if (defaultHomeFragmentDouble.isAdded() && this.f.hasBecomeVisible() && this.f.isResumed()) {
                if (!com.aimi.android.common.auth.b.K()) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.app_default_home.util.b.e()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000721Y", "0");
                    return;
                }
                try {
                    PLog.logI("MaicaiEventExecutor", "%s", "0", almightyEvent.b());
                    final JSONObject optJSONObject = k.a(almightyEvent.b()).optJSONObject("maicai");
                    if (optJSONObject == null || !TextUtils.equals("10002", optJSONObject.optString("referPageSn"))) {
                        return;
                    }
                    if (!com.aimi.android.common.auth.b.S() && !TextUtils.equals("0", optJSONObject.optString("topListExp"))) {
                        g.b().ab(true);
                        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "CommonGoodsListClickBackListener#onNotify", new Runnable(this, optJSONObject) { // from class: com.xunmeng.pinduoduo.app_default_home.a.d.b.a.b

                            /* renamed from: a  reason: collision with root package name */
                            private final a f7109a;
                            private final JSONObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f7109a.e(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f7109a = this;
                                this.b = optJSONObject;
                            }
                        }, 500L);
                        return;
                    }
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("extraParams");
                    if (optJSONObject2 == null) {
                        return;
                    }
                    if (!this.g.P("recommend_fresh_info")) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007235\u0005\u0007%s", "0", "recommend_fresh_info");
                        return;
                    }
                    if (AbTest.isTrue("ab_home_fix_req_action_type_6900", true) && (optInt = optJSONObject2.optInt("req_action_type")) > 0) {
                        g.b().F(optInt);
                    }
                    this.f.e("recommend_fresh_info", i.n(optJSONObject2), false);
                    return;
                } catch (JSONException e) {
                    PLog.e("MaicaiEventExecutor", e);
                    return;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000721m", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(JSONObject jSONObject) {
        DefaultHomeFragmentDouble defaultHomeFragmentDouble = this.f;
        if (defaultHomeFragmentDouble != null && defaultHomeFragmentDouble.isAdded() && !this.f.J()) {
            String optString = jSONObject.optString("topListExp");
            if (TextUtils.equals(optString, "1")) {
                p pVar = this.g;
                if (pVar != null) {
                    this.f.p(pVar.H(), CommandConfig.VIDEO_DUMP, false, true);
                }
            } else if (TextUtils.equals(optString, "2")) {
                this.f.o(false, CommandConfig.VIDEO_DUMP, false, true);
            }
        }
        g.b().ab(false);
    }

    public a(com.xunmeng.pinduoduo.app_default_home.i iVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        if (iVar instanceof DefaultHomeFragmentDouble) {
            this.f = (DefaultHomeFragmentDouble) iVar;
        }
        if (dVar instanceof p) {
            this.g = (p) dVar;
        }
    }
}
