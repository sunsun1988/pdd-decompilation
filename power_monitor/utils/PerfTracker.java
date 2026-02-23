package com.xunmeng.pinduoduo.power_monitor.utils;

import android.app.PddActivityThread;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PerfTracker {
    private final IEventTrack.Builder mEventTrackerBuilder;

    public PerfTracker append(String str, int i) {
        this.mEventTrackerBuilder.append(str, i);
        return this;
    }

    public PerfTracker append(String str, Object obj) {
        this.mEventTrackerBuilder.appendSafely(str, obj);
        return this;
    }

    public PerfTracker append(String str, String str2) {
        this.mEventTrackerBuilder.appendSafely(str, str2);
        return this;
    }

    public PerfTracker append(String str, boolean z) {
        this.mEventTrackerBuilder.append(str, z);
        return this;
    }

    public Map<String, String> track() {
        return this.mEventTrackerBuilder.track();
    }

    public PerfTracker(String str) {
        this.mEventTrackerBuilder = ITracker.event().with(PddActivityThread.getApplication()).op(IEventTrack.Op.PERF).subOp(str);
    }
}
