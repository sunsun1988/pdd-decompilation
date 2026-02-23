package com.xunmeng.pinduoduo.web;

import android.os.Bundle;
import android.os.SystemClock;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.RouteRequest;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class y {
    /* JADX WARN: Can't wrap try/catch for region: R(11:2|3|4|(5:(2:6|(12:10|(3:14|(2:16|(1:18))|19)|20|22|23|24|25|26|27|28|29|30))|27|28|29|30)|43|20|22|23|24|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dd, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00df, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e2, code lost:
        r4 = r6;
        r6 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.Object r17, com.xunmeng.router.RouteRequest r18) {
        /*
            java.lang.String r0 = "highlayer_url"
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = -1
            android.os.Bundle r1 = r18.getExtras()     // Catch: java.lang.Throwable -> Le6
            r8 = 0
            java.lang.String r6 = "0"
            java.lang.String r7 = ""
            if (r1 == 0) goto La2
            com.xunmeng.pinduoduo.web.x.a(r17, r18)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r9 = "props"
            java.io.Serializable r9 = r1.getSerializable(r9)     // Catch: java.lang.Throwable -> Le6
            com.aimi.android.common.entity.ForwardProps r9 = (com.aimi.android.common.entity.ForwardProps) r9     // Catch: java.lang.Throwable -> Le6
            if (r9 == 0) goto La2
            java.lang.String r10 = "web"
            java.lang.String r11 = r9.getType()     // Catch: java.lang.Throwable -> Le6
            boolean r10 = com.xunmeng.pinduoduo.aop_defensor.l.R(r10, r11)     // Catch: java.lang.Throwable -> Le6
            if (r10 == 0) goto La2
            com.xunmeng.pinduoduo.web_url_handler.a r10 = com.xunmeng.pinduoduo.web_url_handler.a.a()     // Catch: java.lang.Throwable -> Le6
            r10.d(r9)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r10 = r9.getUrl()     // Catch: java.lang.Throwable -> Le6
            java.lang.String r11 = "Uno_Web_Interceptor_start"
            com.xunmeng.pinduoduo.web.recordreport.b.i(r10, r11)     // Catch: java.lang.Throwable -> Le6
            boolean r11 = com.xunmeng.pinduoduo.embedded.f.f()     // Catch: java.lang.Throwable -> Le6
            if (r11 == 0) goto La3
            boolean r11 = com.xunmeng.pinduoduo.embedded.f.d(r10)     // Catch: java.lang.Throwable -> Le6
            if (r11 == 0) goto La3
            android.net.Uri r11 = com.xunmeng.pinduoduo.aop_defensor.r.a(r10)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r11 = com.xunmeng.pinduoduo.aop_defensor.q.a(r11, r0)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r12 = com.xunmeng.pinduoduo.embedded.f.a(r10)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r13 = "lego.ILegoPreloadService"
            com.xunmeng.router.IRouter r13 = com.xunmeng.router.Router.build(r13)     // Catch: java.lang.Throwable -> Le6
            java.lang.Class<com.xunmeng.pinduoduo.lego.service.ILegoPreloadService> r14 = com.xunmeng.pinduoduo.lego.service.ILegoPreloadService.class
            java.lang.Object r13 = r13.getModuleService(r14)     // Catch: java.lang.Throwable -> Le6
            com.xunmeng.pinduoduo.lego.service.ILegoPreloadService r13 = (com.xunmeng.pinduoduo.lego.service.ILegoPreloadService) r13     // Catch: java.lang.Throwable -> Le6
            if (r13 == 0) goto L86
            java.lang.String r1 = r13.preloadLDSForRouter(r12, r1)     // Catch: java.lang.Throwable -> Le6
            boolean r12 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Le6
            if (r12 != 0) goto L86
            java.lang.String r12 = "\u0005\u00075Tf\u0005\u0007%s"
            r13 = 1
            java.lang.Object[] r13 = new java.lang.Object[r13]     // Catch: java.lang.Throwable -> Le6
            r13[r8] = r1     // Catch: java.lang.Throwable -> Le6
            com.tencent.mars.xlog.PLog.logI(r7, r12, r6, r13)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r12 = "lego_preload_key"
            java.lang.String r1 = com.xunmeng.pinduoduo.embedded.f.b(r11, r12, r1)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = com.xunmeng.pinduoduo.embedded.f.b(r10, r0, r1)     // Catch: java.lang.Throwable -> Le6
            com.xunmeng.pinduoduo.embedded.f.c(r0, r9)     // Catch: java.lang.Throwable -> Le6
            r10 = r0
        L86:
            java.lang.String r0 = "pdd_web_embedded"
            r9.setType(r0)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = "UnoWebInterceptorUtil"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le6
            r1.<init>()     // Catch: java.lang.Throwable -> Le6
            java.lang.String r9 = "switched to pdd_web_embedded, url "
            r1.append(r9)     // Catch: java.lang.Throwable -> Le6
            r1.append(r10)     // Catch: java.lang.Throwable -> Le6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Le6
            com.tencent.mars.xlog.PLog.logI(r0, r1, r6)     // Catch: java.lang.Throwable -> Le6
            goto La3
        La2:
            r10 = r7
        La3:
            java.lang.String r0 = "\u0005\u00075Ty"
            com.tencent.mars.xlog.PLog.logI(r7, r0, r6)     // Catch: java.lang.Throwable -> Le6
            com.xunmeng.pinduoduo.web.resourceprefetch.g r0 = com.xunmeng.pinduoduo.web.resourceprefetch.g.b()     // Catch: java.lang.Throwable -> Le6
            r0.e()     // Catch: java.lang.Throwable -> Le6
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Le6
            com.xunmeng.pinduoduo.web.prerender.t r0 = com.xunmeng.pinduoduo.web.prerender.t.a()     // Catch: java.lang.Throwable -> Ldf
            r1 = r17
            r9 = r18
            r0.b(r1, r9)     // Catch: java.lang.Throwable -> Ldd
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ldd
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ld9
            com.xunmeng.pinduoduo.web.ab.b(r17, r18)     // Catch: java.lang.Throwable -> Ld9
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ld9
            long r0 = r0 - r4
            com.xunmeng.pinduoduo.web.j.v.c(r0, r10)     // Catch: java.lang.Throwable -> Ld9
            r1 = r18
            r4 = r6
            r6 = r11
            b(r1, r2, r4, r6)
            return r8
        Ld9:
            r0 = move-exception
            r4 = r6
            r6 = r11
            goto Lea
        Ldd:
            r0 = move-exception
            goto Le2
        Ldf:
            r0 = move-exception
            r9 = r18
        Le2:
            r15 = r4
            r4 = r6
            r6 = r15
            goto Lea
        Le6:
            r0 = move-exception
            r9 = r18
            r6 = r4
        Lea:
            r1 = r18
            b(r1, r2, r4, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.y.a(java.lang.Object, com.xunmeng.router.RouteRequest):boolean");
    }

    private static void b(RouteRequest routeRequest, long j, long j2, long j3) {
        ForwardProps forwardProps;
        JSONObject jSONObject;
        Bundle extras = routeRequest.getExtras();
        if (extras != null && (forwardProps = (ForwardProps) extras.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            try {
                if (forwardProps.getProps() != null) {
                    jSONObject = new JSONObject(forwardProps.getProps());
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("is_direct_reach_in_cold_start", com.xunmeng.pinduoduo.meepo.core.g.d.a());
                jSONObject.put("route_intercept_start_time_stamp", j);
                jSONObject.put("pre_render_route_intercept_start_time_stamp", j2);
                jSONObject.put("pre_render_route_intercept_end_time_stamp", j3);
                jSONObject.put("route_intercept_end_time_stamp", SystemClock.elapsedRealtime());
                forwardProps.setProps(jSONObject.toString());
            } catch (Throwable th) {
                PLog.logE("UnoWebInterceptorUtil", "storageTimePoint: error is" + th, "0");
            }
        }
    }
}
