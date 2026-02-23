package com.xunmeng.pinduoduo.power_stats_sdk.network;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.net_logger.Entity.NetStatus;
import com.xunmeng.pinduoduo.net_logger.Entity.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ProcNetInfo {
    private final b mProcessInfoEntity;

    public int getLongLinkConnectCount() {
        return this.mProcessInfoEntity.b;
    }

    public int getNetChangeCount() {
        return this.mProcessInfoEntity.c;
    }

    public Map<Integer, NetInfo> getNetInfoMap() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<NetStatus, com.xunmeng.pinduoduo.net_logger.Entity.a> entry : this.mProcessInfoEntity.d().entrySet()) {
            l.I(hashMap, Integer.valueOf(a.a(entry.getKey())), new NetInfo(entry.getValue()));
        }
        return hashMap;
    }

    public ProcNetInfo(b bVar) {
        this.mProcessInfoEntity = bVar;
    }
}
