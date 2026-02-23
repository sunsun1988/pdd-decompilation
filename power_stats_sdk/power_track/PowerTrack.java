package com.xunmeng.pinduoduo.power_stats_sdk.power_track;

import com.xunmeng.pinduoduo.an.a.e;
import com.xunmeng.pinduoduo.an.a.f;
import com.xunmeng.pinduoduo.an.a.g;
import com.xunmeng.pinduoduo.an.a.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PowerTrack {
    private long latestAlarmTime;
    private int totalAccuracyChangedCount;
    private int totalAlarmCancel;
    private int totalAlarmSetUp;
    private int totalHitCount;
    private int totalSensorChangedCount;
    private int totalWakeLockCount;
    private long totalWakeLockTime;

    public Map<String, SensorInfo> getAllSensor() {
        HashMap hashMap = new HashMap();
        Map<String, g> g = f.a().g();
        this.totalHitCount = 0;
        this.totalAccuracyChangedCount = 0;
        this.totalSensorChangedCount = 0;
        for (Map.Entry<String, g> entry : g.entrySet()) {
            if (entry.getValue() != null) {
                this.totalHitCount += entry.getValue().h();
                this.totalAccuracyChangedCount += entry.getValue().g();
                this.totalSensorChangedCount += entry.getValue().f();
                l.I(hashMap, entry.getKey(), new SensorInfo(entry.getValue()));
            }
        }
        return hashMap;
    }

    public Map<String, WakelockInfo> getAllWakeLock() {
        HashMap hashMap = new HashMap();
        Map<String, h> f = f.a().f();
        this.totalWakeLockTime = 0L;
        this.totalWakeLockCount = 0;
        for (Map.Entry<String, h> entry : f.entrySet()) {
            if (entry.getValue() != null) {
                this.totalWakeLockTime += entry.getValue().j();
                this.totalWakeLockCount += entry.getValue().i();
                l.I(hashMap, entry.getKey(), new WakelockInfo(entry.getValue()));
            }
        }
        return hashMap;
    }

    public Map<String, AlarmInfo> getAllAlarm() {
        Map<String, e> h = f.a().h();
        HashMap hashMap = new HashMap();
        this.totalAlarmSetUp = 0;
        this.totalAlarmCancel = 0;
        for (Map.Entry<String, e> entry : h.entrySet()) {
            if (entry.getValue() != null) {
                this.totalAlarmSetUp += entry.getValue().o();
                this.totalAlarmCancel += entry.getValue().n();
                long p = entry.getValue().p();
                if (p > this.latestAlarmTime) {
                    this.latestAlarmTime = p;
                }
                l.I(hashMap, entry.getKey(), new AlarmInfo(entry.getValue()));
            }
        }
        return hashMap;
    }

    public boolean isAlarmTraceEnable() {
        return f.a().d();
    }

    public boolean isSensorTraceEnable() {
        return f.a().c();
    }

    public boolean isWakeLockTraceEnable() {
        return f.a().b();
    }

    public long getLatestAlarmTime() {
        return this.latestAlarmTime;
    }

    public int getTotalAccuracyChangedCount() {
        return this.totalAccuracyChangedCount;
    }

    public int getTotalAlarmCancel() {
        return this.totalAlarmCancel;
    }

    public int getTotalAlarmSetUp() {
        return this.totalAlarmSetUp;
    }

    public int getTotalHitCount() {
        return this.totalHitCount;
    }

    public int getTotalSensorChangedCount() {
        return this.totalSensorChangedCount;
    }

    public int getTotalWakeLockCount() {
        return this.totalWakeLockCount;
    }

    public long getTotalWakeLockTime() {
        return this.totalWakeLockTime;
    }
}
