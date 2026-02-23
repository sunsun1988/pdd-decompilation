package com.xunmeng.pinduoduo.event.filter;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.event.h.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Filter {
    private final FilterConf b;
    private final long c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class FilterConf {
        @SerializedName("time")
        private long time;
        @SerializedName("ver")
        private String version;

        public String toString() {
            return "{t=" + this.time + ", v='" + this.version + "'}";
        }
    }

    public boolean a(String str, long j) {
        if (j > 0 && j < this.b.time) {
            a.a("Event.Filter", "invalid time " + j + " < " + this.b.time);
            return false;
        } else if (this.c > 0 && !TextUtils.isEmpty(str)) {
            long d = d(str);
            if (d < this.c) {
                a.a("Event.Filter", "invalid ver " + d + " < " + this.c + ", original " + str + " < " + this.b.version);
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public Filter(FilterConf filterConf) {
        this.b = filterConf;
        this.c = d(filterConf.version);
    }

    private long d(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        String[] k = l.k(str, "\\.");
        if (k.length < 3) {
            a.a("Event.Filter", "version " + str + " is wrong format");
            return 0L;
        }
        for (int i = 0; i < k.length && i < 4; i++) {
            j += b.a(k[i]) * ((long) Math.pow(10.0d, (3 - i) * 2));
        }
        return j;
    }
}
