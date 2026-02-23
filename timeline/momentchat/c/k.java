package com.xunmeng.pinduoduo.timeline.momentchat.c;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private long e;
    private long f;
    private Object g;
    private a h;
    private String i;
    private PddHandler j;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void d() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075i2", "0");
        this.f = p.c(TimeStamp.getRealLocalTime());
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "red_envelope_sn", this.i);
        HttpCall.get().method("post").params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).url(com.xunmeng.pinduoduo.timeline.constant.b.ab()).tag(this.g).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.k.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null && jSONObject.has("send_result")) {
                    int optInt = jSONObject.optInt("send_result");
                    k.this.c(optInt);
                    if (optInt != 1) {
                        k.this.b();
                        return;
                    }
                    return;
                }
                k.this.b();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                k.this.b();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                k.this.b();
            }
        }).build().execute();
    }

    public void c(int i) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public k(Object obj, String str, PddHandler pddHandler, a aVar) {
        this.g = obj;
        this.h = aVar;
        this.i = str;
        this.j = pddHandler;
    }

    public void a() {
        this.e = p.c(TimeStamp.getRealLocalTime());
        d();
    }

    public void b() {
        long c = p.c(TimeStamp.getRealLocalTime());
        long j = c - this.e;
        PLog.logI("Pdd.RedPackageSendResultPollingHelper", "continueRequest pollingTotalDuration: " + j, "0");
        if (j > 20000) {
            return;
        }
        long j2 = c - this.f;
        PLog.logI("Pdd.RedPackageSendResultPollingHelper", "continueRequest lastInterval: " + j2, "0");
        this.j.postDelayed("RedPackageSendResultPollingHelper#requestRedPackageResult", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.c.l

            /* renamed from: a  reason: collision with root package name */
            private final k f23788a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23788a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23788a = this;
            }
        }, 3000 - j2);
    }
}
