package com.xunmeng.pinduoduo.timeline.redenvelope.c;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {
    public static void a(Context context, JSONObject jSONObject, boolean z, int i, JSONObject jSONObject2) {
        b(context, jSONObject, z, null, null, 0, i, jSONObject2);
    }

    public static Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_dark_mode", false);
        bundle.putBoolean("support_slide", true);
        bundle.putBoolean("support_anim", true);
        return bundle;
    }

    public static void c(Context context, String str, int i) {
        Activity d = x.d(context);
        if (!com.xunmeng.pinduoduo.util.a.d(d)) {
            String configuration = Configuration.getInstance().getConfiguration("timeline.preserve_active_red_popup_url", "pxq_red_packet_mask.html?lego_type=v8&lego_ssr_api=/api/pxq_lego_popup/get_config/pxq_red_packet_mask&lego_minversion=6.47.0&minversion=6.47.0&pageName=pxq_red_packet_mask&_pdd_fs=1&_pdd_tc=ffffff&_pdd_nc=ffffff");
            bj.g(d, configuration + "&additional_type=" + i, "Pdd.RedForwardUtil", str, false, true, "pxq_preserved_active_red_popup", 500, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(android.content.Context r8, org.json.JSONObject r9, org.json.JSONObject r10) {
        /*
            boolean r0 = com.xunmeng.pinduoduo.util.x.a(r8)
            if (r0 == 0) goto L9b
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.util.HashSet r1 = com.xunmeng.pinduoduo.timeline.redenvelope.c.a.a()
            r2 = 1
            r3 = 0
            if (r10 == 0) goto L3a
            java.lang.String r4 = "mask_type"
            int r4 = r10.optInt(r4)     // Catch: org.json.JSONException -> L37
            java.util.Iterator r5 = r10.keys()     // Catch: org.json.JSONException -> L4e
        L1d:
            boolean r6 = r5.hasNext()     // Catch: org.json.JSONException -> L4e
            if (r6 == 0) goto L3b
            java.lang.Object r6 = r5.next()     // Catch: org.json.JSONException -> L4e
            java.lang.String r6 = (java.lang.String) r6     // Catch: org.json.JSONException -> L4e
            boolean r7 = r1.contains(r6)     // Catch: org.json.JSONException -> L4e
            if (r7 != 0) goto L1d
            java.lang.Object r7 = r10.opt(r6)     // Catch: org.json.JSONException -> L4e
            r0.putOpt(r6, r7)     // Catch: org.json.JSONException -> L4e
            goto L1d
        L37:
            r10 = move-exception
            r4 = 0
            goto L4f
        L3a:
            r4 = 0
        L3b:
            if (r4 != r2) goto L43
            java.lang.String r10 = "mask_info"
            r0.put(r10, r9)     // Catch: org.json.JSONException -> L4e
            goto L48
        L43:
            java.lang.String r10 = "info"
            r0.put(r10, r9)     // Catch: org.json.JSONException -> L4e
        L48:
            java.lang.String r10 = "activity_style_"
            r0.put(r10, r2)     // Catch: org.json.JSONException -> L4e
            goto L52
        L4e:
            r10 = move-exception
        L4f:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r10)
        L52:
            if (r4 != r2) goto L56
        L54:
            r9 = 0
            goto L66
        L56:
            if (r9 == 0) goto L60
            java.lang.String r10 = "receive_result"
            int r9 = r9.optInt(r10)
            if (r9 == r2) goto L54
        L60:
            r3 = 2130772064(0x7f010060, float:1.7147236E38)
            r9 = 2130772065(0x7f010061, float:1.7147238E38)
        L66:
            java.lang.String r10 = "pxq_red_envelope_container.html"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "routerUrl = "
            r1.append(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "RedEnvelopeJumpFragment"
            java.lang.String r4 = "0"
            com.tencent.mars.xlog.PLog.logI(r2, r1, r4)
            com.xunmeng.pinduoduo.api_router.interfaces.RouterService r1 = com.xunmeng.pinduoduo.api_router.interfaces.RouterService.getInstance()
            com.xunmeng.pinduoduo.api_router.interfaces.d r8 = r1.builder(r8, r10)
            com.xunmeng.pinduoduo.api_router.interfaces.d r8 = r8.C(r3, r9)
            android.os.Bundle r9 = e()
            com.xunmeng.pinduoduo.api_router.interfaces.d r8 = r8.A(r9)
            com.xunmeng.pinduoduo.api_router.interfaces.d r8 = r8.s(r0)
            r8.r()
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.redenvelope.c.j.d(android.content.Context, org.json.JSONObject, org.json.JSONObject):void");
    }

    public static void b(Context context, JSONObject jSONObject, boolean z, String str, String str2, int i, int i2, JSONObject jSONObject2) {
        d(context, jSONObject, jSONObject2);
    }
}
