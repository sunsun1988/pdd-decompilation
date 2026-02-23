package com.xunmeng.pinduoduo.order;

import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.router.preload.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AppOrderPreloadListener implements IPreloadListener {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void preload(android.os.Bundle r10) {
        /*
            r9 = this;
            java.lang.String r0 = "type"
            java.lang.String r1 = ""
            java.lang.String r2 = "\u0005\u00074fa"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logI(r1, r2, r3)
            if (r10 == 0) goto L98
            java.lang.String r2 = "props"
            java.io.Serializable r2 = r10.getSerializable(r2)
            com.aimi.android.common.entity.ForwardProps r2 = (com.aimi.android.common.entity.ForwardProps) r2
            if (r2 == 0) goto L98
            java.lang.String r4 = r2.getProps()
            if (r4 == 0) goto L98
            java.lang.String r2 = r2.getProps()
            if (r2 != 0) goto L25
            goto L98
        L25:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "params params: "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "AppOrderPreloadListener"
            com.xunmeng.core.log.Logger.logI(r5, r4, r3)
            r4 = 0
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6f
            r6.<init>(r2)     // Catch: java.lang.Exception -> L6f
            boolean r2 = r6.has(r0)     // Catch: java.lang.Exception -> L6f
            if (r2 == 0) goto L50
            int r0 = r6.optInt(r0)     // Catch: java.lang.Exception -> L6f
            int r0 = com.xunmeng.pinduoduo.order.utils.a.af(r0)     // Catch: java.lang.Exception -> L6f
            goto L56
        L50:
            java.lang.String r0 = "order_index"
            int r0 = r6.optInt(r0)     // Catch: java.lang.Exception -> L6f
        L56:
            java.lang.String r2 = "main_orders"
            int r2 = r6.optInt(r2)     // Catch: java.lang.Exception -> L69
            java.lang.String r7 = "page_from"
            int r4 = r6.optInt(r7)     // Catch: java.lang.Exception -> L63
            goto L77
        L63:
            r6 = move-exception
            r8 = r2
            r2 = r0
            r0 = r6
            r6 = r8
            goto L72
        L69:
            r2 = move-exception
            r6 = 0
            r8 = r2
            r2 = r0
            r0 = r8
            goto L72
        L6f:
            r0 = move-exception
            r2 = 0
            r6 = 0
        L72:
            com.xunmeng.core.log.Logger.e(r5, r0)
            r0 = r2
            r2 = r6
        L77:
            int r5 = com.xunmeng.pinduoduo.order.utils.a.ao()
            com.xunmeng.pinduoduo.order.g.c r6 = new com.xunmeng.pinduoduo.order.g.c
            r7 = 0
            r6.<init>(r7, r10)
            r6.H = r2
            int r10 = com.xunmeng.pinduoduo.order.utils.a.ae(r0)
            r6.J(r3, r5, r10, r4)
            java.lang.String r10 = "\u0005\u00074fN"
            com.xunmeng.core.log.Logger.logI(r1, r10, r3)
            boolean r10 = com.xunmeng.pinduoduo.order.utils.c.q()
            if (r10 == 0) goto L98
            r6.W()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.order.AppOrderPreloadListener.preload(android.os.Bundle):void");
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return a.c(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return a.a(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pdd_orders";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
