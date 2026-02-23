package com.xunmeng.pinduoduo.basiccomponent.pquic.report;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(a aVar) {
        if (aVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.K(hashMap3, "av_app_pquic_init_cost", Long.valueOf(aVar.o - aVar.f8838a));
        l.K(hashMap3, "v_sdk_init_cost", Long.valueOf(aVar.o - aVar.b));
        l.K(hashMap3, "v_load_so_cost", Long.valueOf(aVar.d - aVar.c));
        l.K(hashMap3, "v_load_base_cost", Long.valueOf(aVar.f - aVar.e));
        l.K(hashMap3, "v_native_init_cost", Long.valueOf(aVar.h - aVar.g));
        l.K(hashMap3, "v_load_ab_config_cost", Long.valueOf(aVar.j - aVar.i));
        l.K(hashMap3, "v_load_session_cache_cost", Long.valueOf(aVar.l - aVar.k));
        l.K(hashMap3, "v_set_titan_path_cost", Long.valueOf(aVar.n - aVar.m));
        d.a(3, hashMap, hashMap2, hashMap3);
    }
}
