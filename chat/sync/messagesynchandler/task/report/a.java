package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.SyncDataItem;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.SyncTask;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.OneLoopRecord;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void l(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i == 7) {
                                t.b(90465, 77);
                                return;
                            }
                            return;
                        }
                        t.b(90465, 76);
                        return;
                    }
                    t.b(90465, 75);
                    return;
                }
                t.b(90465, 74);
                return;
            }
            t.b(90465, 73);
            return;
        }
        t.b(90465, 72);
    }

    private static boolean m(SyncTask syncTask) {
        return (syncTask == null || syncTask.getTsRecord() == null) ? false : true;
    }

    public static int j(String str) {
        if (!com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.d(100)) {
            return 7;
        }
        return k(str);
    }

    public static void a(SyncTask syncTask) {
        if (!m(syncTask)) {
            return;
        }
        syncTask.getTsRecord().setStartSync(i());
    }

    public static void b(SyncTask syncTask) {
        if (!m(syncTask)) {
            return;
        }
        syncTask.getTsRecord().setSyncEnd(i());
    }

    public static void c(SyncTask syncTask) {
        if (!m(syncTask)) {
            return;
        }
        syncTask.getTsRecord().setEmpty(false);
    }

    public static void d(SyncTask syncTask) {
        long j;
        if (!m(syncTask)) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, BaseFragment.EXTRA_KEY_SCENE, syncTask.getTsRecord().getScene());
        HashMap hashMap2 = new HashMap(16);
        for (Map.Entry<Integer, Integer> entry : syncTask.getTsRecord().getSeqTypeBatchesMap().entrySet()) {
            l.I(hashMap2, "batchCount_seqType_" + entry.getKey(), Long.valueOf(p.b(entry.getValue())));
        }
        l.I(hashMap2, "launchCostTime", Long.valueOf(syncTask.getTsRecord().getTriggleToSyncTime()));
        l.I(hashMap2, "retryCount", Long.valueOf(syncTask.getTsRecord().getRetryCount()));
        l.I(hashMap2, "syncCostTime", Long.valueOf(syncTask.getTsRecord().getTotalTime()));
        long j2 = 0;
        if (syncTask.getTsRecord().isEmpty()) {
            j = 0;
        } else {
            j = 1;
        }
        l.I(hashMap2, "isEmpty", Long.valueOf(j));
        if (com.aimi.android.common.build.a.p) {
            j2 = 1;
        }
        l.I(hashMap2, "is_patch_apk", Long.valueOf(j2));
        com.aimi.android.common.cmt.a.a().E(10282L, hashMap, new HashMap(1), hashMap2);
    }

    public static void e(List<Integer> list, SyncTask syncTask) {
        if (!m(syncTask)) {
            return;
        }
        OneLoopRecord oneLoopRecord = new OneLoopRecord();
        oneLoopRecord.setRemoteRequestStart(i());
        syncTask.getTsRecord().setOneLoop(oneLoopRecord);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            Map<Integer, Integer> seqTypeBatchesMap = syncTask.getTsRecord().getSeqTypeBatchesMap();
            if (seqTypeBatchesMap.containsKey(num)) {
                l.I(seqTypeBatchesMap, num, Integer.valueOf(p.b((Integer) l.h(seqTypeBatchesMap, num)) + 1));
            } else {
                l.I(seqTypeBatchesMap, num, 1);
            }
        }
    }

    public static void f(SyncTask syncTask) {
        OneLoopRecord oneLoop;
        if (!m(syncTask) || (oneLoop = syncTask.getTsRecord().getOneLoop()) == null) {
            return;
        }
        oneLoop.setRemoteRequestEnd(i());
    }

    public static void g(SyncDataItem syncDataItem, long j, SyncTask syncTask) {
        int i;
        if (!m(syncTask)) {
            return;
        }
        OneLoopRecord oneLoop = syncTask.getTsRecord().getOneLoop();
        OneLoopRecord.OneSeqTypeCost oneSeqTypeCost = new OneLoopRecord.OneSeqTypeCost();
        oneSeqTypeCost.setSeqType(syncDataItem.seq_type);
        oneSeqTypeCost.setTimeCost(j);
        if (syncDataItem.data != null) {
            i = syncDataItem.data.f();
        } else {
            i = 0;
        }
        oneSeqTypeCost.setMessageNum(i);
        oneLoop.getList().add(oneSeqTypeCost);
    }

    public static void h(SyncTask syncTask) {
        long j;
        if (!m(syncTask)) {
            return;
        }
        HashMap hashMap = new HashMap(16);
        Iterator V = l.V(syncTask.getTsRecord().getOneLoop().getList());
        while (V.hasNext()) {
            OneLoopRecord.OneSeqTypeCost oneSeqTypeCost = (OneLoopRecord.OneSeqTypeCost) V.next();
            l.I(hashMap, "processTime_seqType_" + oneSeqTypeCost.getSeqType(), Long.valueOf(oneSeqTypeCost.getTimeCost()));
            l.I(hashMap, "messageCount_seqType_" + oneSeqTypeCost.getSeqType(), Long.valueOf(oneSeqTypeCost.getMessageNum()));
        }
        l.I(hashMap, "networkCostTime", Long.valueOf(syncTask.getTsRecord().getOneLoop().getRemoteRequestTime()));
        if (com.aimi.android.common.build.a.p) {
            j = 1;
        } else {
            j = 0;
        }
        l.I(hashMap, "is_patch_apk", Long.valueOf(j));
        com.aimi.android.common.cmt.a.a().E(10283L, new HashMap(1), new HashMap(1), hashMap);
    }

    public static long i() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int k(String str) {
        char c;
        switch (l.i(str)) {
            case -1267057143:
                if (l.R(str, "scene_refresh_convlist")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -796508309:
                if (l.R(str, "scene_msg_push")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -557135654:
                if (l.R(str, "scene_cold_start")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -260387888:
                if (l.R(str, "scene_shangjia")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1322628667:
                if (l.R(str, "scene_switch_foreground")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 1;
        }
        if (c == 1) {
            return 3;
        }
        if (c == 2) {
            return 4;
        }
        if (c != 4) {
            return 5;
        }
        return 6;
    }
}
