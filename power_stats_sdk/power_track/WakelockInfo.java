package com.xunmeng.pinduoduo.power_stats_sdk.power_track;

import com.xunmeng.pinduoduo.an.a.h;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class WakelockInfo {
    private final h mWakeLockRecord;

    public int getCount() {
        return this.mWakeLockRecord.i();
    }

    public String getName() {
        return this.mWakeLockRecord.h();
    }

    public long getTotal() {
        return this.mWakeLockRecord.j();
    }

    public String toString() {
        return this.mWakeLockRecord.toString();
    }

    public WakelockInfo(h hVar) {
        this.mWakeLockRecord = hVar;
    }
}
