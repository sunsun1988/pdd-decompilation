package com.xunmeng.pinduoduo.apm.leak;

import android.app.Activity;
import android.os.SystemClock;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class RefWatcher<T> {
    static long sGcTime;
    private boolean isActivity;
    private WeakReference<T> target;
    private String targetName;
    private boolean gcHappenedFlag = false;
    private boolean repairedFlag = false;
    private boolean leakFlag = false;
    private WeakReference<e> guard = new WeakReference<>(new e());
    private long destroyTime = SystemClock.uptimeMillis();

    public void setRepaired() {
        this.repairedFlag = true;
    }

    private boolean isGCHappened() {
        if (this.guard.get() == null) {
            return true;
        }
        return false;
    }

    public boolean isTargetReclaimed() {
        if (this.target.get() == null) {
            return true;
        }
        return false;
    }

    public void refreshGcTime() {
        if (!this.gcHappenedFlag && isGCHappened()) {
            this.gcHappenedFlag = true;
            sGcTime = SystemClock.uptimeMillis();
        }
    }

    public RefWatcher(T t) {
        this.isActivity = false;
        this.targetName = t.getClass().getName();
        this.target = new WeakReference<>(t);
        this.isActivity = t instanceof Activity;
    }

    public boolean isTargetLeak() {
        boolean z;
        long j = h.t().b;
        if (!isTargetReclaimed() && isGCHappened() && sGcTime - this.destroyTime >= j) {
            z = true;
        } else {
            z = false;
        }
        this.leakFlag = z;
        return z;
    }

    public WeakReference<T> getTarget() {
        return this.target;
    }

    public String getTargetName() {
        return this.targetName;
    }

    public boolean isActivity() {
        return this.isActivity;
    }

    public boolean leaked() {
        return this.leakFlag;
    }

    public boolean repaired() {
        return this.repairedFlag;
    }
}
