package com.xunmeng.pinduoduo.face_anti_spoofing_ui.c;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a<T> extends g<T> {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:20:0x0056, B:24:0x0064, B:26:0x006a, B:30:0x0073, B:31:0x007e), top: B:35:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(java.lang.String r6, final int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "biz_content"
            java.lang.String r1 = "FaceAntiSpoofing.BizCallback"
            r2 = 0
            if (r6 != 0) goto L9
            r3 = r2
            goto Le
        L9:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L23
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L23
        Le:
            if (r3 == 0) goto L32
            boolean r6 = r3.has(r0)     // Catch: java.lang.Throwable -> L21
            if (r6 == 0) goto L32
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r3.optString(r0)     // Catch: java.lang.Throwable -> L21
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L21
            r3 = r6
            goto L32
        L21:
            r6 = move-exception
            goto L25
        L23:
            r6 = move-exception
            r3 = r2
        L25:
            com.xunmeng.core.log.Logger.e(r1, r6)
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.a$1 r6 = new com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.a$1
            r6.<init>()
            java.lang.String r0 = "FaceAntiSpoofing.BizCallback#onResponse0"
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a(r0, r6)
        L32:
            if (r3 == 0) goto L52
            com.xunmeng.pinduoduo.basekit.http.entity.HttpError r6 = new com.xunmeng.pinduoduo.basekit.http.entity.HttpError
            r6.<init>()
            java.lang.String r0 = "error_code"
            int r0 = r3.optInt(r0)
            r6.setError_code(r0)
            java.lang.String r0 = "error_msg"
            java.lang.String r0 = r3.optString(r0)
            r6.setError_msg(r0)
            java.lang.String r0 = "success"
            boolean r0 = r3.optBoolean(r0)
            goto L54
        L52:
            r0 = 0
            r6 = r2
        L54:
            if (r3 == 0) goto L63
            java.lang.String r4 = "result"
            java.lang.String r3 = r3.optString(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = r5.f(r3)     // Catch: java.lang.Throwable -> L61
            goto L64
        L61:
            r0 = move-exception
            goto L89
        L63:
            r3 = r2
        L64:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L61
            if (r4 != 0) goto L6e
            java.lang.Object r2 = r5.l(r3)     // Catch: java.lang.Throwable -> L61
        L6e:
            if (r2 == 0) goto L7e
            if (r0 != 0) goto L73
            goto L7e
        L73:
            java.lang.String r0 = "FaceAntiSpoofing.BizCallback#onResponse2"
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.c r3 = new com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.c     // Catch: java.lang.Throwable -> L61
            r3.<init>(r5, r7, r2)     // Catch: java.lang.Throwable -> L61
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a(r0, r3)     // Catch: java.lang.Throwable -> L61
            goto L96
        L7e:
            java.lang.String r0 = "FaceAntiSpoofing.BizCallback#onResponse1"
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.b r2 = new com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.b     // Catch: java.lang.Throwable -> L61
            r2.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L61
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a(r0, r2)     // Catch: java.lang.Throwable -> L61
            goto L96
        L89:
            com.xunmeng.core.log.Logger.e(r1, r0)
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.d r0 = new com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.d
            r0.<init>(r5, r7, r6)
            java.lang.String r6 = "FaceAntiSpoofing.BizCallback#onResponse3"
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a(r6, r0)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.a.h(java.lang.String, int):void");
    }

    public String f(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, HttpError httpError) {
        d(i, httpError);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void j(int i, Object obj) {
        g(i, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int i, HttpError httpError) {
        d(i, httpError);
    }
}
