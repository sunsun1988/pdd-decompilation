package com.xunmeng.pinduoduo.timeline.g;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.g.k;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends k {
    private void t(JSONObject jSONObject, final k.a aVar, String str, String str2, final int i) {
        if (this.j != null && s()) {
            if (aVar != null) {
                aVar.a(j.d(i));
            }
            bj.f(this.j, str2, "TIMELINE_NEW_CHECKER.PullWindowProcessorNew", jSONObject.toString(), false, true, str, new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.timeline.g.g.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i2, String str3) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075cG\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), str3);
                    g.this.r(aVar, i);
                }
            }, new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.g.i
                private final g b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject2) {
                    this.b.e(jSONObject2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cf", "0");
    }

    private boolean u(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("next_action_after_pull_window", -1);
        boolean z = true;
        if (1 != optInt) {
            z = false;
        }
        PLog.logI("TIMELINE_NEW_CHECKER.PullWindowProcessorNew", "needRequestPopupAfterPullWindow nextActionAfterPullWindow = " + optInt, "0");
        return z;
    }

    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void b(final k.a aVar, final int i) {
        l.b(this.l, this.g, this.h, new ModuleServiceCallback(this, aVar, i) { // from class: com.xunmeng.pinduoduo.timeline.g.h

            /* renamed from: a  reason: collision with root package name */
            private final g f23241a;
            private final k.a b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23241a.f(this.b, this.c, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23241a = this;
                this.b = aVar;
                this.c = i;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
            }
        });
    }

    public void c(JSONObject jSONObject, k.a aVar, int i) {
        String optString = jSONObject.optString("window_type");
        String optString2 = jSONObject.optString("window_url");
        PLog.logI("TIMELINE_NEW_CHECKER.PullWindowProcessorNew", "showPullHighLayer remote window_type is " + optString + ", windowUrl is " + optString2, "0");
        if (TextUtils.isEmpty(optString2)) {
            optString2 = d(optString);
        }
        String str = optString2;
        if (TextUtils.isEmpty(str)) {
            r(aVar, i);
            return;
        }
        PLog.logI("TIMELINE_NEW_CHECKER.PullWindowProcessorNew", "showPullHighLayer final windowUrl: " + str + ", windowType is " + optString, "0");
        t(jSONObject, aVar, optString, str, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString("highlayer_url");
            String optString2 = jSONObject.optString("highlayer_data");
            if (s() && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && s()) {
                com.xunmeng.pinduoduo.popup.j.w().b(optString).d(optString2).o(500).A(this.j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String d(java.lang.String r5) {
        /*
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            com.xunmeng.core.config.Configuration r0 = com.xunmeng.core.config.Configuration.getInstance()
            java.lang.String r2 = "timeline.window_url_map"
            java.lang.String r3 = "{\n\t\"active_re_reopen_window\" : \"pxq_reopen_red_packet_popup.html?lego_type=v8&lego_ssr_api=/api/social_lego_b/get_config/pxq_reopen_red_packet_popup&lego_minversion=5.83.0&minversion=6.15.0&_pdd_fs=1&_pdd_tc=ffffff&_pdd_nc=ffffff\",\n\t\"default_reopen_window\" : \"pxq_reopen_default_popup.html?lego_type=v8&lego_ssr_api=/api/social_lego_b/get_config/pxq_reopen_default_popup&lego_minversion=5.83.0&minversion=6.15.0&_pdd_fs=1&_pdd_tc=ffffff&_pdd_nc=ffffff\",\n\t\"application_rec_reopen_window\" : \"pxq_reopen_friends_popup.html?lego_type=v8&lego_ssr_api=/api/moments_lego/get_config/pxq_reopen_friends_popup&lego_minversion=5.70.0&minversion=6.26.0&_pdd_fs=1&_pdd_tc=ffffff&_pdd_nc=ffffff\",\n\t\"lucky_wealth_red_envelope\": \"moments_pull_window_popup.html?lego_type=v8&lego_ssr_api=/api/moments_lego/get_config/pull_windows_popup&lego_minversion=5.70.0&minversion=5.70.0&_pdd_fs=1\",\n\t\"attract_new_application\":\"moments_pull_attract_windows_popup.html?lego_type=v8&lego_ssr_api=/api/social_lego_b/get_config/pull_attract_windows_popup&lego_minversion=5.83.0&minversion=5.83.0&_pdd_fs=1\"\n}"
            java.lang.String r0 = r0.getConfiguration(r2, r3)
            if (r0 == 0) goto L24
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L20
            r2.<init>(r0)     // Catch: java.lang.Exception -> L20
            java.util.HashMap r0 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.json2Map(r2)     // Catch: java.lang.Exception -> L20
            goto L25
        L20:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
        L24:
            r0 = r1
        L25:
            if (r0 != 0) goto L28
            return r1
        L28:
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.L(r0, r5)
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.g.g.d(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(k.a aVar, int i, JSONObject jSONObject) {
        if (!s()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cK", "0");
        } else if (jSONObject == null) {
            r(aVar, i);
        } else if (u(jSONObject)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cM", "0");
            if (this.g != null) {
                this.g.requestPopupAndShow(new HashMap(), null);
            }
            if (aVar != null) {
                aVar.a(j.e(this.m, i));
            }
        } else {
            c(jSONObject, aVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        super(pDDFragment, jSONObject, frameLayout, timelineInternalService);
    }

    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void a(k.a aVar) {
    }
}
