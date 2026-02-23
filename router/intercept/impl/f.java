package com.xunmeng.pinduoduo.router.intercept.impl;

import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.router.RouteRequest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements com.xunmeng.pinduoduo.router.intercept.a {
    public ForwardProps a(RouteRequest routeRequest) {
        return com.xunmeng.pinduoduo.router.intercept.b.a(this, routeRequest);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
        if (com.xunmeng.pinduoduo.router.f.e().contains(r0) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    @Override // com.xunmeng.pinduoduo.router.intercept.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean intercept(android.content.Context r10, com.xunmeng.router.RouteRequest r11) {
        /*
            r9 = this;
            boolean r0 = com.aimi.android.common.auth.b.K()
            r1 = 0
            if (r0 != 0) goto L98
            com.aimi.android.common.entity.ForwardProps r11 = r9.a(r11)
            if (r11 == 0) goto L98
            java.lang.String r0 = r11.getType()
            java.lang.String r2 = r11.getUrl()
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r4[r1] = r0
            r5 = 1
            r4[r5] = r2
            java.lang.String r6 = ""
            java.lang.String r7 = "\u0005\u00074He\u0005\u0007%s\u0005\u0007%s"
            java.lang.String r8 = "0"
            com.xunmeng.core.log.Logger.logI(r6, r7, r8, r4)
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L31
            java.lang.String r2 = com.xunmeng.pinduoduo.router.utils.b.a(r2)
            goto L32
        L31:
            r2 = r6
        L32:
            android.net.Uri r2 = com.xunmeng.pinduoduo.aop_defensor.r.a(r2)
            boolean r4 = r2.isHierarchical()
            if (r4 == 0) goto L43
            java.lang.String r4 = "needs_login"
            java.lang.String r4 = com.xunmeng.pinduoduo.aop_defensor.q.a(r2, r4)
            goto L44
        L43:
            r4 = 0
        L44:
            java.util.List r7 = com.xunmeng.pinduoduo.router.f.d()
            boolean r7 = r7.contains(r0)
            if (r7 == 0) goto L50
        L4e:
            r0 = 1
            goto L80
        L50:
            java.lang.String r7 = "web"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r0)
            if (r0 == 0) goto L7f
            boolean r0 = r2.isHierarchical()
            if (r0 == 0) goto L7f
            java.lang.String r0 = r2.getPath()
            java.lang.String r2 = r2.getScheme()
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r1] = r0
            r7[r5] = r4
            r7[r3] = r2
            java.lang.String r2 = "\u0005\u00074Hp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r6, r2, r8, r7)
            java.util.List r2 = com.xunmeng.pinduoduo.router.f.e()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L7f
            goto L4e
        L7f:
            r0 = 0
        L80:
            if (r0 != 0) goto L85
            if (r4 == 0) goto L85
            r0 = 1
        L85:
            if (r0 == 0) goto L98
            java.lang.String r0 = "\u0005\u00074Hq"
            com.xunmeng.core.log.Logger.logI(r6, r0, r8)
            com.xunmeng.pinduoduo.api_login.b.a r0 = com.xunmeng.pinduoduo.api_login.b.a.a()
            com.xunmeng.pinduoduo.api_login.interfaces.c r0 = r0.b()
            r0.i(r10, r11)
            return r5
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.router.intercept.impl.f.intercept(android.content.Context, com.xunmeng.router.RouteRequest):boolean");
    }
}
