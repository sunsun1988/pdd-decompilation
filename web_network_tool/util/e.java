package com.xunmeng.pinduoduo.web_network_tool.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r7, long r8) {
        /*
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r7
            java.lang.String r3 = ""
            java.lang.String r4 = "\u0005\u000769j\u0005\u0007%s"
            java.lang.String r5 = "0"
            com.xunmeng.core.log.Logger.logI(r3, r4, r5, r1)
            boolean r1 = android.webkit.URLUtil.isNetworkUrl(r7)
            if (r1 != 0) goto L1f
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r7
            java.lang.String r7 = "\u0005\u000769P\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r3, r7, r5, r8)
            return r2
        L1f:
            r1 = 0
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            java.lang.String r6 = "com.xunmeng.pinduoduo.web_network_tool.util.d_5"
            java.net.URLConnection r4 = com.xunmeng.pinduoduo.net_aop.NetAopImpl.openConnection(r4, r6)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            boolean r6 = r4 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            if (r6 != 0) goto L38
            java.lang.String r7 = "\u0005\u000769V"
            com.xunmeng.core.log.Logger.logI(r3, r7, r5)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            com.aimi.android.common.util.g.d(r1)
            return r2
        L38:
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
            java.lang.String r3 = "Host"
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            java.lang.String r7 = r7.getHost()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            r4.setRequestProperty(r3, r7)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            int r7 = (int) r8     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            r4.setReadTimeout(r7)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            r4.connect()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            java.io.InputStream r7 = r4.getInputStream()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L72
            com.aimi.android.common.util.g.d(r7)
            if (r4 == 0) goto L5a
            r4.disconnect()
        L5a:
            return r0
        L5b:
            r7 = move-exception
            goto L62
        L5d:
            r7 = move-exception
            r4 = r1
            goto L73
        L60:
            r7 = move-exception
            r4 = r1
        L62:
            java.lang.String r8 = "WebNetTool.WebViewResourceNetUtils"
            java.lang.String r9 = "isNetSuccess: connect net failed"
            com.xunmeng.core.log.Logger.w(r8, r9, r7)     // Catch: java.lang.Throwable -> L72
            com.aimi.android.common.util.g.d(r1)
            if (r4 == 0) goto L71
            r4.disconnect()
        L71:
            return r2
        L72:
            r7 = move-exception
        L73:
            com.aimi.android.common.util.g.d(r1)
            if (r4 == 0) goto L7b
            r4.disconnect()
        L7b:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web_network_tool.util.e.a(java.lang.String, long):boolean");
    }
}
