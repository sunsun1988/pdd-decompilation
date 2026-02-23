package com.xunmeng.pinduoduo.arch.vita.j;

import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8566a;

    public static void b(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f8566a, true, 4501).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag", "onReadBegin");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "schema", str2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91152L, hashMap, null, null, null);
    }

    public static void c(String str, String str2, String str3, long j, long j2) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Long(j), new Long(j2)}, null, f8566a, true, 4505).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag", "onReadFinish");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "schema", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "comp_id", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str3));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cost_time", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "all_time", Long.valueOf(j2));
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91152L, hashMap, null, null, hashMap2);
    }

    public static void d(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, null, f8566a, true, 4508).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag", "onReadError");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "schema", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "comp_id", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str3));
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91151L, hashMap, null, null, null);
    }

    public static void e(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, null, f8566a, true, 4510).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag", "onInitFinish");
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cost_time", Long.valueOf(j));
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91152L, hashMap, null, null, hashMap2);
    }

    public static void f(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, null, f8566a, true, 4512).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag", "onDeleteHttpUri");
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "size", Long.valueOf(j));
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91152L, hashMap, null, null, hashMap2);
    }
}
