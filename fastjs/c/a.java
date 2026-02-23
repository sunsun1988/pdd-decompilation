package com.xunmeng.pinduoduo.fastjs.c;

import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends b {
    private final com.xunmeng.pinduoduo.mmkv.a g = MMKVCompat.o(MMKVModuleSource.Web, "AbCompRelease");

    private void h() {
        String optString;
        String optString2;
        try {
            String y = m.j().y("mc_meco_ab_exp", com.pushsdk.a.d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nt\u0005\u0007%s", "0", y);
            if (!TextUtils.isEmpty(y)) {
                this.f14904a = false;
                JSONObject jSONObject = new JSONObject(y);
                if (!jSONObject.has("comp_id")) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("comp_id"));
                if (n.j()) {
                    optString = jSONObject2.optString("arm64");
                } else {
                    optString = jSONObject2.optString("arm32");
                }
                b(optString);
                if (!jSONObject.has("vita_name")) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString("vita_name"));
                if (n.j()) {
                    optString2 = jSONObject3.optString("arm64");
                } else {
                    optString2 = jSONObject3.optString("arm32");
                }
                c(optString2);
                if (!jSONObject.has("valid_time")) {
                    return;
                }
                long optLong = jSONObject.optLong("valid_time") * 24 * 60 * 60 * 1000;
                com.xunmeng.pinduoduo.mmkv.a aVar = this.g;
                long j = aVar.getLong("ab_comp_first_exp_time_" + m.j().D("mc_meco_ab_exp"), 0L);
                if (j == 0) {
                    i();
                    com.xunmeng.pinduoduo.mmkv.a aVar2 = this.g;
                    aVar2.putLong("ab_comp_first_exp_time_" + m.j().D("mc_meco_ab_exp"), System.currentTimeMillis());
                } else if (System.currentTimeMillis() - j >= optLong) {
                    return;
                }
                this.g.putString("delete_comp_id", d());
                this.f14904a = true;
            }
        } catch (Exception e) {
            Logger.e("Uno.AbCompRelease", "initAbExp: ", e);
        }
    }

    private void i() {
        final String string = this.g.getString("delete_comp_id", com.pushsdk.a.d);
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("AbCompRelease#initAbExp", new Runnable() { // from class: com.xunmeng.pinduoduo.fastjs.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(string)) {
                    try {
                        k.a().A(string);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073o6\u0005\u0007%s", "0", string);
                    } catch (Exception e) {
                        Logger.e("Uno.AbCompRelease", "run: remove comp failed, ", e);
                        com.xunmeng.pinduoduo.apm.crash.core.a.l().x(new Throwable("AbCompRelease#deleteCompAndClearMmkv"));
                    }
                }
            }
        });
        this.g.clear();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073o1\u0005\u0007%s", "0", "AbCompRelease");
    }

    public a() {
        h();
        if (!f()) {
            i();
        }
    }
}
