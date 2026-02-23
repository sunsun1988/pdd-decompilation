package com.xunmeng.pinduoduo.dynamic_so;

import android.text.TextUtils;
import com.aimi.android.common.build.SoBuildInfo;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ak {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14349a;

    public static void b(int i, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2, str3, str4}, null, f14349a, true, 5978).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "so_move_comp_result");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        HashMap hashMap2 = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "component_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "comp_version", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "virtual_version", str4);
        k(hashMap, hashMap2, 91370L);
    }

    public static void c(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f14349a, true, 5979).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "so_ready_version_block");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        HashMap hashMap2 = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "component_id", str2);
        k(hashMap, hashMap2, 91370L);
    }

    public static void d(String str, SoBuildInfo soBuildInfo, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, soBuildInfo, str2, str3}, null, f14349a, true, 5980).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "so_advanced_fix");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "fix_status", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", soBuildInfo.soName);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "local_version", soBuildInfo.version);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "target_version", str2);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "component_id", soBuildInfo.uniqueName);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "virtual_version", soBuildInfo.virtualVersion);
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "result_version", str3);
        }
        k(hashMap, hashMap2, 91370L);
    }

    public static void e(String str, boolean z, boolean z2, long j, String str2) {
        String str3;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str2}, null, f14349a, true, 5982).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            str3 = "fetch";
        } else {
            str3 = "unzip";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "success", String.valueOf(z2));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "spend_time", Long.valueOf(j));
        HashMap hashMap3 = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "err_msg", str2);
        }
        l(hashMap, hashMap2, hashMap3, 91478L);
    }

    public static void f(String str, boolean z, boolean z2, long j, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str2}, null, f14349a, true, 5983).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "single_unzip");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "success", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "from_init", String.valueOf(z2));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "spend_time", Long.valueOf(j));
        HashMap hashMap3 = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "err_msg", str2);
        }
        l(hashMap, hashMap2, hashMap3, 91478L);
    }

    public static void g(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f14349a, true, 5986).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "mem_so_percentage");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "status", str);
        l(hashMap, null, null, 91478L);
    }

    public static void h(com.aimi.android.common.util.so.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, null, f14349a, true, 5988).f1422a || bVar.n() == 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", bVar.m());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result_type", String.valueOf(bVar.n()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "process_name", com.aimi.android.common.build.b.c);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "main_thread", String.valueOf(bVar.o()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rule", bVar.p());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_SCENE, String.valueOf(bVar.q()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "has_native_md5", String.valueOf(bVar.r()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "retry_result", String.valueOf(bVar.s()));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "spend_time", Long.valueOf(bVar.t()));
        HashMap hashMap3 = new HashMap();
        if (!TextUtils.isEmpty(bVar.u())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "load_err", bVar.u());
        }
        if (!TextUtils.isEmpty(bVar.v())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "fix_msg", bVar.v());
        }
        if (!TextUtils.isEmpty(bVar.w())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "retry_err", bVar.w());
        }
        l(hashMap, hashMap2, hashMap3, 91482L);
    }

    public static void i(String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4}, null, f14349a, true, 5989).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "mem_so_unpack");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "status", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "process_name", com.aimi.android.common.build.b.c);
        HashMap hashMap2 = new HashMap();
        if (!TextUtils.isEmpty(str4)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "err_msg", str4);
        }
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "unpack_err_msg", str3);
        }
        k(hashMap, hashMap2, 91471L);
    }

    public static void j(com.aimi.android.common.util.so.e eVar) {
        HashMap hashMap = null;
        if (com.android.efix.d.c(new Object[]{eVar}, null, f14349a, true, 5990).f1422a) {
            return;
        }
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "mem_so_load");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "so_name", eVar.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "status", eVar.b());
        if (eVar.c() > 0) {
            hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "spend_time", Long.valueOf(eVar.c()));
        }
        HashMap hashMap3 = new HashMap();
        if (!TextUtils.isEmpty(eVar.d())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "err_msg", eVar.d());
        }
        l(hashMap2, hashMap, hashMap3, 91471L);
    }

    private static void k(Map<String, String> map, Map<String, String> map2, long j) {
        if (com.android.efix.d.c(new Object[]{map, map2, new Long(j)}, null, f14349a, true, 5992).f1422a) {
            return;
        }
        l(map, null, map2, j);
    }

    private static void l(Map<String, String> map, Map<String, Long> map2, Map<String, String> map3, long j) {
        if (com.android.efix.d.c(new Object[]{map, map2, map3, new Long(j)}, null, f14349a, true, 5993).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "internal_version", com.aimi.android.common.build.a.n);
        ITracker.PMMReport().customReport(new c.a().q(j).l(map).o(map2).n(map3).v());
    }
}
