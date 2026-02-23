package com.xunmeng.pinduoduo.network_bridge.a;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.c.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.network_bridge.AMNetwork;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements a.b {
    private ICommonCallBack<JSONObject> d;

    @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.b
    public void b(Exception exc) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074df\u0005\u0007%s", "0", l.s(exc));
        c(this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.aimi.android.common.callback.ICommonCallBack<org.json.JSONObject> r14) {
        /*
            java.lang.String r0 = "0"
            java.lang.String r1 = ""
            r2 = 1
            r3 = 0
            com.xunmeng.core.ab.api.IAbTest r4 = com.xunmeng.core.ab.AbTest.instance()     // Catch: java.lang.Exception -> Lb9
            java.lang.String r5 = "ab_enable_getDownStream_from_system"
            boolean r4 = r4.isFlowControl(r5, r3)     // Catch: java.lang.Exception -> Lb9
            r5 = 2
            java.lang.String r6 = "scene"
            java.lang.String r7 = "speed"
            if (r4 == 0) goto L6a
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb9
            r8 = 23
            if (r4 < r8) goto L6a
            android.content.Context r4 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()     // Catch: java.lang.Exception -> Lb9
            java.lang.String r8 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r8)     // Catch: java.lang.Exception -> Lb9
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4     // Catch: java.lang.Exception -> Lb9
            if (r4 == 0) goto L6a
            android.net.Network r8 = r4.getActiveNetwork()     // Catch: java.lang.Exception -> Lb9
            android.net.NetworkCapabilities r4 = r4.getNetworkCapabilities(r8)     // Catch: java.lang.Exception -> Lb9
            if (r4 == 0) goto L6a
            int r4 = r4.getLinkDownstreamBandwidthKbps()     // Catch: java.lang.Exception -> Lb9
            if (r14 == 0) goto L6a
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb9
            r8.<init>()     // Catch: java.lang.Exception -> Lb9
            double r9 = (double) r4     // Catch: java.lang.Exception -> Lb9
            double r11 = com.xunmeng.pinduoduo.network_bridge.AMNetwork.scaleArgs     // Catch: java.lang.Exception -> Lb9
            java.lang.Double.isNaN(r9)
            double r9 = r9 * r11
            r8.put(r7, r9)     // Catch: java.lang.Exception -> Lb9
            int r4 = com.xunmeng.pinduoduo.network_bridge.AMNetwork.SCENE_FROM_SYSTEM_2     // Catch: java.lang.Exception -> Lb9
            r8.put(r6, r4)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r4 = "\u0005\u00074dN\u0005\u0007%d\u0005\u0007%s"
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lb9
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb9
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lb9
            r9[r3] = r10     // Catch: java.lang.Exception -> Lb9
            java.lang.String r10 = r8.toString()     // Catch: java.lang.Exception -> Lb9
            r9[r2] = r10     // Catch: java.lang.Exception -> Lb9
            com.xunmeng.core.log.Logger.logI(r1, r4, r0, r9)     // Catch: java.lang.Exception -> Lb9
            r14.invoke(r3, r8)     // Catch: java.lang.Exception -> Lb1
            r4 = 1
            goto L6b
        L6a:
            r4 = 0
        L6b:
            if (r4 != 0) goto Ld3
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb4
            com.xunmeng.basiccomponent.a.b r8 = com.xunmeng.basiccomponent.a.b.j()     // Catch: java.lang.Exception -> Lb4
            double r8 = r8.l()     // Catch: java.lang.Exception -> Lb4
            java.lang.String r10 = "\u0005\u00074el\u0005\u0007%d"
            java.lang.Object[] r11 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lb4
            java.lang.Double r12 = java.lang.Double.valueOf(r8)     // Catch: java.lang.Exception -> Lb4
            r11[r3] = r12     // Catch: java.lang.Exception -> Lb4
            com.xunmeng.core.log.Logger.logI(r1, r10, r0, r11)     // Catch: java.lang.Exception -> Lb4
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb4
            r10.<init>()     // Catch: java.lang.Exception -> Lb4
            r11 = 4620693217682128896(0x4020000000000000, double:8.0)
            double r8 = r8 * r11
            r10.put(r7, r8)     // Catch: java.lang.Exception -> Lb4
            int r7 = com.xunmeng.pinduoduo.network_bridge.AMNetwork.SCENE_FROM_ESTIMATE_3     // Catch: java.lang.Exception -> Lb4
            r10.put(r6, r7)     // Catch: java.lang.Exception -> Lb4
            if (r14 == 0) goto Ld3
            java.lang.String r6 = "\u0005\u00074eR\u0005\u0007%d\u0005\u0007%s"
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lb4
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> Lb4
            r5[r3] = r7     // Catch: java.lang.Exception -> Lb4
            java.lang.String r7 = r10.toString()     // Catch: java.lang.Exception -> Lb4
            r5[r2] = r7     // Catch: java.lang.Exception -> Lb4
            com.xunmeng.core.log.Logger.logI(r1, r6, r0, r5)     // Catch: java.lang.Exception -> Lb4
            r14.invoke(r3, r10)     // Catch: java.lang.Exception -> Lb1
            goto Ld3
        Lb1:
            r4 = move-exception
            r5 = 1
            goto Lbb
        Lb4:
            r5 = move-exception
            r13 = r5
            r5 = r4
            r4 = r13
            goto Lbb
        Lb9:
            r4 = move-exception
            r5 = 0
        Lbb:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r4 = com.xunmeng.pinduoduo.aop_defensor.l.s(r4)
            r2[r3] = r4
            java.lang.String r3 = "\u0005\u00074fs\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logE(r1, r3, r0, r2)
            if (r14 == 0) goto Ld3
            if (r5 != 0) goto Ld3
            r0 = 60000(0xea60, float:8.4078E-41)
            r1 = 0
            r14.invoke(r0, r1)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.network_bridge.a.a.c(com.aimi.android.common.callback.ICommonCallBack):void");
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.b
    public void a(a.d dVar) {
        boolean z;
        if (dVar != null) {
            try {
                if (dVar.b != null) {
                    a.C0468a c0468a = dVar.b.get("video3.pddpic.com");
                    if (c0468a != null && c0468a.c != null) {
                        double d = 0.0d;
                        int i = 0;
                        for (String str : c0468a.c.keySet()) {
                            a.h hVar = (a.h) l.h(c0468a.c, str);
                            if (hVar != null && hVar.m == null && hVar.b > 0.0d) {
                                i++;
                                d += hVar.b * 8.0d;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074c9\u0005\u0007%s\u0005\u0007%s", "0", str, Double.valueOf(hVar.b));
                            }
                        }
                        if (i > 0) {
                            double d2 = i;
                            Double.isNaN(d2);
                            double d3 = d / d2;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("speed", d3);
                            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, AMNetwork.SCENE_REAL_1);
                            ICommonCallBack<JSONObject> iCommonCallBack = this.d;
                            if (iCommonCallBack != null) {
                                try {
                                    iCommonCallBack.invoke(0, jSONObject);
                                    return;
                                } catch (Exception e) {
                                    e = e;
                                    z = true;
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074de\u0005\u0007%s", "0", l.s(e));
                                    ICommonCallBack<JSONObject> iCommonCallBack2 = this.d;
                                    if (iCommonCallBack2 != null && !z) {
                                        iCommonCallBack2.invoke(60000, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        c(this.d);
                        return;
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074cH\u0005\u0007%s", "0", "video3.pddpic.com");
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            }
        }
    }

    public a(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.d = iCommonCallBack;
    }
}
