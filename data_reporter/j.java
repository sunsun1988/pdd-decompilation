package com.xunmeng.pinduoduo.data_reporter;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    private final a b;
    private final long c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class a {
        @SerializedName("time")

        /* renamed from: a  reason: collision with root package name */
        public long f13897a;
        @SerializedName("ver")
        public String b;

        public String toString() {
            return "{t=" + this.f13897a + ", v='" + this.b + "'}";
        }

        a() {
        }
    }

    public boolean a(String str, long j) {
        if (j < this.b.f13897a) {
            Logger.logI("DataReporter.Filter", "invalid time " + j + " < " + this.b.f13897a, "0");
            return false;
        } else if (this.c > 0) {
            long d = d(str);
            if (d < this.c) {
                Logger.logI("DataReporter.Filter", "invalid ver " + d + " < " + this.c + ", original " + str + " < " + this.b.b, "0");
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public j(a aVar) {
        this.b = aVar;
        long d = d(aVar.b);
        this.c = d;
        Logger.logI("DataReporter.Filter", "fc " + aVar + ", rvc " + d, "0");
    }

    private long d(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
        if (k.length < 3) {
            Logger.logI("DataReporter.Filter", "version " + str + " is wrong format", "0");
            return 0L;
        }
        for (int i = 0; i < k.length && i < 4; i++) {
            j += com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[i]) * ((long) Math.pow(10.0d, (3 - i) * 2));
        }
        return j;
    }
}
