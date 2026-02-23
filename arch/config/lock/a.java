package com.xunmeng.pinduoduo.arch.config.lock;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static final Map<String, String> c = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public static final a f8251a = new a();
    private static final j d = m.d().s("proc_consistent", true).get();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.config.lock.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0456a {
        @SerializedName("key")

        /* renamed from: a  reason: collision with root package name */
        public String f8252a;
        @SerializedName("defVal")
        public String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0456a c0456a = (C0456a) obj;
            return j$$ExternalSynthetic0.m0(this.f8252a, c0456a.f8252a) && j$$ExternalSynthetic0.m0(this.b, c0456a.b);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f8252a, this.b});
        }
    }

    public synchronized String b(String str, String str2) {
        String f;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Map<String, String> map = c;
        String str3 = (String) l.h(map, str);
        if (str3 != null) {
            return str3;
        }
        String y = m.j().y(str, str2);
        if (AbTest.isTrue("ab_disable_process_consistent", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oW\u0005\u0007%s", "0", y);
            return y;
        }
        com.xunmeng.pinduoduo.arch.config.internal.util.j a2 = com.xunmeng.pinduoduo.arch.config.internal.util.j.a();
        if (!a2.e() && a2.b()) {
            e();
            f = d.f(str, y);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072po\u0005\u0007%s\u0005\u0007%s", "0", str, f);
            a2.f();
            if (!a2.c()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072pC", "0");
                i.d(ErrorCode.TryLockReadFailed.code, "try lock read failed", str);
            }
        } else {
            boolean d2 = a2.d();
            f = d.f(str, y);
            l.I(map, str, f);
            if (d2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072pD\u0005\u0007%s\u0005\u0007%s", "0", str, f);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072pX", "0");
                i.d(ErrorCode.TryLockReadFailed.code, "lock read failed", str);
            }
        }
        return f;
    }

    private void e() {
        Set<C0456a> set;
        String t = m.j().t("config.process_consistent_keys_with_def_value", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(t) && (set = (Set) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(t, new TypeToken<Set<C0456a>>() { // from class: com.xunmeng.pinduoduo.arch.config.lock.ProcessConsistency$1
        }.getType())) != null && !set.isEmpty()) {
            String[] w = d.w();
            if (w != null) {
                for (String str : w) {
                    if (!TextUtils.isEmpty(str)) {
                        d.u(str);
                    }
                }
            }
            for (C0456a c0456a : set) {
                if (c0456a != null && c0456a.f8252a != null && c0456a.b != null) {
                    String y = m.j().y(c0456a.f8252a, c0456a.b);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072q5\u0005\u0007%s\u0005\u0007%s", "0", c0456a.f8252a, y);
                    if (y != null) {
                        d.e(c0456a.f8252a, y);
                        l.I(c, c0456a.f8252a, y);
                    }
                }
            }
        }
    }

    private a() {
    }
}
