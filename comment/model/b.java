package com.xunmeng.pinduoduo.comment.model;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public long f13659a;
    public int b;
    public int c;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        if (r2 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
        if (r1.f13659a > 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
        r1.f13659a = 2000;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xunmeng.pinduoduo.comment.model.b d() {
        /*
            com.xunmeng.pinduoduo.apollo.a r0 = com.xunmeng.pinduoduo.apollo.a.l()
            java.lang.String r1 = "app_comment.camera_configure"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.y(r1, r2)
            com.xunmeng.pinduoduo.comment.model.b r1 = new com.xunmeng.pinduoduo.comment.model.b
            r1.<init>()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            r3 = 1920(0x780, float:2.69E-42)
            r4 = 2000(0x7d0, double:9.88E-321)
            r6 = 1080(0x438, float:1.513E-42)
            if (r2 != 0) goto L7f
            r7 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r0 = "camera_width"
            int r0 = r2.optInt(r0, r6)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r1.b = r0     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r0 = "camera_height"
            int r0 = r2.optInt(r0, r3)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r1.c = r0     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r0 = "tip_time"
            long r2 = r2.optLong(r0, r4)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r1.f13659a = r2     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            int r0 = r1.c
            if (r0 > 0) goto L42
            r1.c = r6
        L42:
            int r0 = r1.b
            if (r0 > 0) goto L48
            r1.b = r6
        L48:
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 > 0) goto L85
            goto L67
        L4d:
            r0 = move-exception
            goto L6a
        L4f:
            r0 = move-exception
            java.lang.String r2 = "CameraConfig"
            com.xunmeng.core.log.Logger.i(r2, r0)     // Catch: java.lang.Throwable -> L4d
            int r0 = r1.c
            if (r0 > 0) goto L5b
            r1.c = r6
        L5b:
            int r0 = r1.b
            if (r0 > 0) goto L61
            r1.b = r6
        L61:
            long r2 = r1.f13659a
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 > 0) goto L85
        L67:
            r1.f13659a = r4
            goto L85
        L6a:
            int r2 = r1.c
            if (r2 > 0) goto L70
            r1.c = r6
        L70:
            int r2 = r1.b
            if (r2 > 0) goto L76
            r1.b = r6
        L76:
            long r2 = r1.f13659a
            int r6 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r6 > 0) goto L7e
            r1.f13659a = r4
        L7e:
            throw r0
        L7f:
            r1.b = r6
            r1.c = r3
            r1.f13659a = r4
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.model.b.d():com.xunmeng.pinduoduo.comment.model.b");
    }
}
