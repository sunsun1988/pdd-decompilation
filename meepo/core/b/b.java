package com.xunmeng.pinduoduo.meepo.core.b;

import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.aimi.android.hybrid.g.a {
    private com.aimi.android.hybrid.g.a b;
    private Page c;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    @Override // com.aimi.android.hybrid.g.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MeepoJsApiFactory"
            r2 = 0
            r3 = 1
            r4 = 0
            java.lang.Class r5 = java.lang.Class.forName(r14)     // Catch: java.lang.Exception -> L55
            java.lang.reflect.Constructor[] r6 = r5.getConstructors()     // Catch: java.lang.Exception -> L55
            int r7 = r6.length     // Catch: java.lang.Exception -> L55
            r9 = r2
            r8 = 0
        L12:
            if (r8 >= r7) goto L5e
            r10 = r6[r8]     // Catch: java.lang.Exception -> L53
            java.lang.Class[] r10 = r10.getParameterTypes()     // Catch: java.lang.Exception -> L53
            int r11 = r10.length     // Catch: java.lang.Exception -> L53
            if (r11 != r3) goto L50
            r10 = r10[r4]     // Catch: java.lang.Exception -> L53
            java.lang.Class<com.xunmeng.pinduoduo.meepo.core.base.Page> r11 = com.xunmeng.pinduoduo.meepo.core.base.Page.class
            boolean r10 = r10.equals(r11)     // Catch: java.lang.Exception -> L53
            if (r10 == 0) goto L50
            java.lang.Class<com.aimi.android.hybrid.f.c> r10 = com.aimi.android.hybrid.f.c.class
            boolean r10 = r10.isAssignableFrom(r5)     // Catch: java.lang.Exception -> L53
            if (r10 == 0) goto L34
            java.lang.String r10 = "JsApiModule in jsapi_register_list.json can not have nonzero argument constructor"
            com.aimi.android.hybrid.k.b.a(r10)     // Catch: java.lang.Exception -> L53
        L34:
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L49
            java.lang.Class<com.xunmeng.pinduoduo.meepo.core.base.Page> r11 = com.xunmeng.pinduoduo.meepo.core.base.Page.class
            r10[r4] = r11     // Catch: java.lang.Throwable -> L49
            java.lang.reflect.Constructor r10 = r5.getConstructor(r10)     // Catch: java.lang.Throwable -> L49
            java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L49
            com.xunmeng.pinduoduo.meepo.core.base.Page r12 = r13.c     // Catch: java.lang.Throwable -> L49
            r11[r4] = r12     // Catch: java.lang.Throwable -> L49
            java.lang.Object r9 = r10.newInstance(r11)     // Catch: java.lang.Throwable -> L49
            goto L50
        L49:
            r5 = move-exception
            java.lang.String r6 = "getConstructor fail"
            com.xunmeng.core.log.Logger.e(r1, r6, r5)     // Catch: java.lang.Exception -> L53
            return r2
        L50:
            int r8 = r8 + 1
            goto L12
        L53:
            r2 = move-exception
            goto L58
        L55:
            r5 = move-exception
            r9 = r2
            r2 = r5
        L58:
            com.aimi.android.hybrid.k.b.b(r2)
            com.xunmeng.core.log.Logger.e(r1, r0, r2)
        L5e:
            if (r9 != 0) goto L67
            com.aimi.android.hybrid.g.a r0 = r13.b
            java.lang.Object r9 = r0.a(r14)
            goto L72
        L67:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r1[r4] = r14
            java.lang.String r14 = "\u0005\u00073ZD\u0005\u0007%s"
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logV(r0, r14, r2, r1)
        L72:
            boolean r14 = r9 instanceof com.xunmeng.pinduoduo.meepo.core.base.a
            if (r14 == 0) goto L7e
            r14 = r9
            com.xunmeng.pinduoduo.meepo.core.base.a r14 = (com.xunmeng.pinduoduo.meepo.core.base.a) r14
            com.xunmeng.pinduoduo.meepo.core.base.Page r0 = r13.c
            r14.setPage(r0)
        L7e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.meepo.core.b.b.a(java.lang.String):java.lang.Object");
    }

    public b(com.aimi.android.hybrid.g.a aVar, Page page) {
        this.b = aVar;
        this.c = page;
    }
}
