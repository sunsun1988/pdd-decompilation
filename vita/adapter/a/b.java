package com.xunmeng.pinduoduo.vita.adapter.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements k.a {
    @Override // com.xunmeng.pinduoduo.arch.vita.k.a
    public void a(String str, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075wI\u0005\u0007%s", "0", str);
        if (TextUtils.equals("component_update_status", str)) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_report_event_to_data_operation_group_4800", false)) {
                b(91120L, map, map2, map3, map4);
            }
        } else if (TextUtils.equals("sub_component_update", str)) {
            b(91129L, map, map2, map3, map4);
        } else if (TextUtils.equals("backup_component_decompress", str)) {
            b(91144L, map, map2, map3, map4);
        } else if (TextUtils.equals("min_comp_version", str)) {
            b(91143L, map, map2, map3, map4);
        } else if (TextUtils.equals("component_downgrade_white_list", str)) {
            b(91147L, map, map2, map3, map4);
        } else if (TextUtils.equals("component_disk_size", str)) {
            b(91210L, map, map2, map3, map4);
        } else if (TextUtils.equals("comp_index", str)) {
            b(91150L, map, map2, map3, map4);
        } else if (TextUtils.equals("relativeAccessRate", str)) {
            b(91133L, map, map2, map3, map4);
        } else if (TextUtils.equals("deletableManualComponents", str)) {
            b(91136L, map, map2, map3, map4);
        } else if (TextUtils.equals("dailyUsageReport", str)) {
            b(91139L, map, map2, map3, map4);
        } else if (TextUtils.equals("autoClean", str)) {
            b(91124L, map, map2, map3, map4);
        } else if (TextUtils.equals("firstHit", str)) {
            b(91121L, map, map2, map3, map4);
        } else if (TextUtils.equals("manual_update", str)) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00075x2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", map, map2, map3, map4);
            b(91122L, map, map2, map3, map4);
        } else if (TextUtils.equals("invalidPath", str)) {
            b(91138L, map, map2, map3, map4);
        } else if (TextUtils.equals("compUsed", str)) {
            b(91141L, map, map2, map3, map4);
        } else if (TextUtils.equals("md5checker", str)) {
            b(91131L, map, map2, map3, map4);
        } else if (TextUtils.equals("mcm_group_size", str)) {
            b(91140L, map, map2, map3, map4);
        } else if (TextUtils.equals("compid_size", str)) {
            b(91142L, map, map2, map3, map4);
        } else if (TextUtils.equals("componentBackgroundUpdate", str)) {
            b(91137L, map, null, null, null);
        } else if (TextUtils.equals("file_sep_patch", str)) {
            b(91157L, map, map2, map3, map4);
        } else if (TextUtils.equals("common_exp", str)) {
            b(91160L, map, map2, map3, map4);
        } else if (TextUtils.equals("builtin_comp", str)) {
            b(91155L, map, map2, map3, map4);
        } else if (TextUtils.equals("cache", str)) {
            b(91392L, map, map2, map3, map4);
        } else if (TextUtils.equals("move_comp_patch", str)) {
            b(91360L, map, map2, map3, map4);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.a
    public void b(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        if (map == null) {
            map = new HashMap<>();
        }
        l.I(map, "internal_version", com.aimi.android.common.build.a.n);
        l.I(map, "vitaIsForeground", String.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.d().j().a()));
        l.I(map, "vitaStartupStage", String.valueOf(g.f8119a));
        ITracker.PMMReport().customReport(new c.a().q(j).l(map).n(map2).p(map3).o(map4).v());
    }
}
