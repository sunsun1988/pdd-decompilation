package com.xunmeng.pinduoduo.apm.common.utils;

import android.os.Build;
import android.os.Debug;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private String i;
        private String j;
        private String k;
        private String l;
        private String m;
        private String n;
        private String o;
        private String p;

        public String toString() {
            return "GcInfo :\nart.gc.gc-count : " + this.i + "\nart.gc.gc-time : " + this.j + "\nart.gc.bytes-allocated : " + this.k + "\nart.gc.bytes-freed : " + this.l + "\nart.gc.blocking-gc-count : " + this.m + "\nart.gc.blocking-gc-time : " + this.n + "\nart.gc.gc-Count-rate-histogram : " + this.o + "\nart.gc.blocking-gc-count-rate-histogram : " + this.p;
        }

        public void a(String str) {
            this.i = str;
        }

        public void b(String str) {
            this.j = str;
        }

        public void c(String str) {
            this.k = str;
        }

        public void d(String str) {
            this.l = str;
        }

        public void e(String str) {
            this.m = str;
        }

        public void f(String str) {
            this.n = str;
        }

        public void g(String str) {
            this.o = str;
        }

        public void h(String str) {
            this.p = str;
        }
    }

    public static a a() {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        Map<String, String> runtimeStats = Debug.getRuntimeStats();
        a aVar = new a();
        aVar.a((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.gc-count"));
        aVar.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.gc-time"));
        aVar.c((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.bytes-allocated"));
        aVar.d((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.bytes-freed"));
        aVar.e((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.blocking-gc-count"));
        aVar.f((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.blocking-gc-time"));
        aVar.g((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.gc-count-rate-histogram"));
        aVar.h((String) com.xunmeng.pinduoduo.aop_defensor.l.h(runtimeStats, "art.gc.blocking-gc-count-rate-histogram"));
        return aVar;
    }
}
