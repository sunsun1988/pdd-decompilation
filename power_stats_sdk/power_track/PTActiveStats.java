package com.xunmeng.pinduoduo.power_stats_sdk.power_track;

import com.xunmeng.pinduoduo.an.a.c;
import com.xunmeng.pinduoduo.an.a.f;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PTActiveStats {
    private final Map<String, PTActiveRecord> mSensorASs = new HashMap();
    private final Map<String, PTActiveRecord> mWakelockASs = new HashMap();

    public PTActiveStats() {
        for (Map.Entry<String, c> entry : f.a().i().entrySet()) {
            String key = entry.getKey();
            c value = entry.getValue();
            if (key.startsWith("SENSOR")) {
                l.I(this.mSensorASs, i.a(key, key.indexOf(64) + 1), new PTActiveRecord(value.e(), value.f(), value.g()));
            } else if (key.startsWith("WAKELOCK")) {
                l.I(this.mWakelockASs, i.a(key, key.indexOf(64) + 1), new PTActiveRecord(value.e(), value.f(), value.g()));
            }
        }
    }

    public Map<String, PTActiveRecord> getSensorActiveStats() {
        return this.mSensorASs;
    }

    public Map<String, PTActiveRecord> getWakelockActiveStats() {
        return this.mWakelockASs;
    }
}
