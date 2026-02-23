package com.xunmeng.pinduoduo.common.upload.c;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private int c;
    private int d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final j f13818a = new j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
        if ((r5 % r4.c) == r4.d) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(int r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r5 <= 0) goto L1f
            int r2 = r4.c     // Catch: java.lang.Exception -> Lc
            int r5 = r5 % r2
            int r2 = r4.d     // Catch: java.lang.Exception -> Lc
            if (r5 != r2) goto L1f
            goto L20
        Lc:
            r5 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r5 = r5.toString()
            r0[r1] = r5
            java.lang.String r5 = ""
            java.lang.String r2 = "\u0005\u00073ew\u0005\u0007%s"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logE(r5, r2, r3, r0)
            goto L21
        L1f:
            r0 = 0
        L20:
            r1 = r0
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.j.b(int):boolean");
    }

    private j() {
        a aVar;
        this.c = 2;
        this.d = 1;
        String x = com.xunmeng.pinduoduo.common.upload.a.a.o().x();
        if (!TextUtils.isEmpty(x) && (aVar = (a) JSONFormatUtils.fromJson(x, a.class)) != null) {
            this.c = aVar.f13817a;
            this.d = aVar.b;
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073eu\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.c), Integer.valueOf(this.d));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static final class a {
        @SerializedName("ipRetryGap")

        /* renamed from: a  reason: collision with root package name */
        int f13817a;
        @SerializedName("ipRetryOffset")
        int b;

        private a() {
        }
    }

    public static j a() {
        return b.f13818a;
    }
}
