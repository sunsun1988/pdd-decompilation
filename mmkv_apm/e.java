package com.xunmeng.pinduoduo.mmkv_apm;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    public static void a() {
        Logger.logI("MMKVMonitor", "init", "0");
        if (AbTest.instance().isFlowControl("ab_mmkv_stat_fd_62900", false) || com.xunmeng.pinduoduo.bridge.a.e()) {
            MMKVFdStat.a();
        }
        if (AbTest.instance().isFlowControl("ab_mmkv_stat_memory_62900", false) || com.xunmeng.pinduoduo.bridge.a.e()) {
            MMKVMemoryStat.a();
        }
        if (AbTest.instance().isFlowControl("ab_mmkv_conflict_monitor_63200", false) || com.xunmeng.pinduoduo.bridge.a.e()) {
            f.a();
        }
        j.b().c();
        g.e().f();
    }
}
