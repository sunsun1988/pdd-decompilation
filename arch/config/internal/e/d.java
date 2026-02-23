package com.xunmeng.pinduoduo.arch.config.internal.e;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8212a;

    public static void b(boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, null, f8212a, true, 4154).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "perceive_version").b("perceiveType", str).c();
        Logger.logI("PinRC.ReportUpdate", "reportPerceive map: " + c + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, null, null);
    }

    public static void c(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f8212a, true, 4158).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "save_start").c();
        Logger.logI("PinRC.ReportUpdate", "reportSaveStart tagMap: " + c + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, null, null);
    }

    public static void e(boolean z, String str, long j, boolean z2, String str2, String str3, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Long(j), new Byte(z2 ? (byte) 1 : (byte) 0), str2, str3, new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8212a, true, 20943).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "request_start").b("perceiveType", str).b("is_retry", String.valueOf(z2)).b("frozen_time", str3).b("use_system_call", String.valueOf(z3)).c();
        if (!TextUtils.isEmpty(str2)) {
            l.I(c, "retry_reason", str2);
        }
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("startTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ReportUpdate", "reportUpdateStart map: " + c + " longMap:" + c2 + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, null, c2);
    }

    public static void f(boolean z, String str, long j, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Long(j), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8212a, true, 20947).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "request_succ").b("perceiveType", str).b("is_retry", String.valueOf(z2)).b("use_system_call", String.valueOf(z3)).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("requestTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ReportUpdate", "reportUpdateSuccess map: " + c + " longMap:" + c2 + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, null, c2);
    }

    public static void g(boolean z, String str, String str2, String str3, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, str2, str3, new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f8212a, true, 20956).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "update_fail").b("failReasonType", str3).b("perceiveType", str).b("use_system_call", String.valueOf(z2)).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("failReasonMsg", str2).c();
        Logger.logI("PinRC.ReportUpdate", "reportUpdateFail map: " + c + " strMap:" + c2 + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, c2, null);
    }

    private static long h(boolean z) {
        if (z) {
            return 10864L;
        }
        return 10867L;
    }

    public static void d(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z2, String str, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Long(j2), new Long(j3), new Long(j4), new Long(j5), new Long(j6), new Long(j7), new Byte(z2 ? (byte) 1 : (byte) 0), str, new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8212a, true, 4159).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "save_succ").b("isDiff", String.valueOf(z2)).b("perceiveType", str).b("is_retry", String.valueOf(z3)).c();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("saveTime", Long.valueOf(elapsedRealtime - j5)).b("startTime", Long.valueOf(j)).b("updateFinishTime", Long.valueOf(elapsedRealtime - j2)).b("perceiveUpdateFinishTime", Long.valueOf(elapsedRealtime - j3)).b("requestTime", Long.valueOf(j4)).b("oldVersion", Long.valueOf(j6)).b("newVersion", Long.valueOf(j7)).c();
        Logger.logI("PinRC.ReportUpdate", "reportSaveSuccess map: " + c + " longMap:" + c2 + " isAb: " + z, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(h(z), c, null, c2);
    }
}
